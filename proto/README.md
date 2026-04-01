# Proto Organization

Proto contracts duoc to chuc theo domain va version:

- `proto/common/v1`: common messages, pagination, health, metadata
- `proto/eventing/v1`: event envelope helpers, idempotency, ack contracts
- `proto/identity/v1`: authz/authn checks, user/role lookup
- `proto/policy/v1`: SLA evaluation, policy decision, action gate
- `proto/audit/v1`: audit write/query contracts
- `proto/ai/v1`: ticket summarize, classify, risk estimate
- `proto/orchestrator/v1`: agent run commands, orchestration callbacks
- `proto/workflow/v1`: case/task/approval commands
- `proto/notification/v1`: dispatch notification, template preview

Quy uoc:

- package proto: `sentinelflow.<domain>.v1`
- java package: `com.sentinelflow.<domain>.v1`
- csharp namespace: `SentinelFlow.<Domain>.V1`
- python package: `sentinelflow.<domain>.v1`

Generate code:

- PowerShell: `./scripts/generate-proto.ps1`
- Shell: `./scripts/generate-proto.sh`
- Clean + generate: `./scripts/generate-proto.ps1 -Clean` hoac `./scripts/generate-proto.sh --clean`

Output targets:

- `gen/go`
- `gen/java`
- `gen/csharp`
- `gen/python`
