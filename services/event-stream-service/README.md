# event-stream-service

Go execution-plane service de ingest ticket event va publish CloudEvents len NATS JetStream.

- Vai tro: webhook ingest, normalization, dedupe, outbox relay, DLQ handoff
- Khong chua workflow business logic
- So huu `ingest_db`
