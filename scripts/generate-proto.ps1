param(
    [switch]$Clean
)

$ErrorActionPreference = "Stop"

$RepoRoot = Split-Path -Parent $PSScriptRoot
$GenRoot = Join-Path $RepoRoot "gen"

if ($Clean -and (Test-Path $GenRoot)) {
    Remove-Item -Recurse -Force $GenRoot
}

@("go", "java", "csharp", "python") | ForEach-Object {
    New-Item -ItemType Directory -Force -Path (Join-Path $GenRoot $_) | Out-Null
}

$bufCmd = Get-Command buf -ErrorAction SilentlyContinue
if (-not $bufCmd) {
    try {
        $goBinBuf = Join-Path ((go env GOPATH).Trim()) "bin\\buf.exe"
        if (Test-Path $goBinBuf) {
            $bufCmd = @{ Source = $goBinBuf }
        }
    }
    catch {
    }
}

if ($bufCmd) {
    Write-Host "Using local buf CLI..."
    Push-Location $RepoRoot
    try {
        & $bufCmd.Source generate
    }
    finally {
        Pop-Location
    }
    exit 0
}

$dockerCmd = Get-Command docker -ErrorAction SilentlyContinue
if (-not $dockerCmd) {
    throw "Neither 'buf' nor 'docker' was found. Install buf locally or Docker Desktop."
}

Write-Host "Using Dockerized buf CLI..."
& $dockerCmd.Source run --rm `
    -v "${RepoRoot}:/workspace" `
    -w /workspace `
    bufbuild/buf:1.50.0 `
    generate
