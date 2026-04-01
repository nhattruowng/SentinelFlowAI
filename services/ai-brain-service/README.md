# ai-brain-service

## Overview

`ai-brain-service` la Python service cung cap AI capabilities cho triage, summarize, classify va risk hint. Service nay chi tra ve structured outputs, khong duoc phep tu tao side effects business.

## Responsibilities

- route model va prompt template theo use case
- summarize ticket
- classify category, urgency, sentiment
- estimate risk score va confidence
- tra ve suggested actions trong whitelist schema
- ghi inference metadata vao `ai_db`

## Non-Responsibilities

- khong publish workflow event truc tiep
- khong goi notification
- khong thay doi case/task state
- khong tu evaluate policy thresholds

## Dependencies

- PostgreSQL `ai_db`
- LLM provider SDK
- optional vector store adapter
- gRPC server stack
- FastAPI cho admin/test surface neu can

## Data Ownership

### Main Tables

- `model_providers`
- `model_configs`
- `prompt_templates`
- `ticket_inferences`

## Contracts

### gRPC

- `SummarizeTicket`
- `ClassifyTicket`
- `EstimateRisk`
- `GenerateSuggestedActions`

### Optional REST

- `GET /internal/models`
- `POST /internal/prompts/validate`
- `POST /internal/test/triage`

### Optional Events

- publish `sf.ai.inference.logged.v1`

## Boundary Rules

- output phai la structured JSON/proto message, khong de free-form text tro thanh command
- suggested actions phai nam trong whitelist
- policy approval khong nam o service nay
- prompt templates va model params la ownership cua service nay

## Folder Layout

```text
services/ai-brain-service/
  app/api/
  app/core/
  app/domain/
  app/services/
  app/adapters/llm/
  app/adapters/vectorstore/
  app/adapters/repository/
  app/telemetry/
  tests/
  deployments/docker/
  pyproject.toml
  Dockerfile
  README.md
```

## Local Setup

1. Tao `pyproject.toml`.
2. Add gRPC server scaffolding.
3. Tao one mock model adapter.
4. Add prompt registry.
5. Tao Pydantic domain models cho inference results.
6. Ket noi `ai_db` de log inference metadata.

## Environment Variables

- `AI_BRAIN_GRPC_PORT`
- `AI_BRAIN_HTTP_PORT`
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `DEFAULT_MODEL_PROVIDER`
- `DEFAULT_MODEL_NAME`
- `LLM_API_KEY`
- `OTEL_EXPORTER_OTLP_ENDPOINT`

## Observability

- khong log full prompt neu co sensitive content
- metrics:
  - inference latency
  - token usage
  - confidence distribution
  - provider failure count

## MVP TODO

- deterministic mock classifier
- risk score contract
- prompt template versioning
- one real provider adapter sau mock

## Risks To Avoid

- de model output schema khong on dinh
- de service nay tu quyet business actions
- khong redact PII trong logs
