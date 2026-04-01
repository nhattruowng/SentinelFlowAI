FROM mcr.microsoft.com/dotnet/sdk:8.0 AS builder

WORKDIR /src
COPY . .

RUN set -eux; \
    mkdir -p /out; \
    solution="$(find . -maxdepth 3 -type f \( -name '*.sln' -o -name '*.csproj' \) | head -n 1 || true)"; \
    if [ -n "$solution" ]; then \
        dotnet publish "$solution" -c Release -o /out/publish; \
    else \
        printf '#!/bin/sh\n' > /out/run.sh; \
        printf 'echo "agent-orchestrator-service source scaffold is not ready yet"\n' >> /out/run.sh; \
        chmod +x /out/run.sh; \
    fi

FROM mcr.microsoft.com/dotnet/aspnet:8.0

WORKDIR /app
COPY --from=builder /out /app

EXPOSE 8085 50055

CMD ["/bin/sh", "-c", "dll=$(find /app/publish -maxdepth 1 -type f -name '*.dll' | head -n 1); if [ -n \"$dll\" ]; then exec dotnet \"$dll\"; else exec /app/run.sh; fi"]
