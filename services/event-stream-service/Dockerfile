FROM golang:1.26-alpine AS builder

WORKDIR /src
COPY . .

RUN set -eux; \
    mkdir -p /out; \
    if [ -f go.mod ] && [ -d cmd ] && [ -d internal ]; then \
        go mod download; \
        target="./cmd/server"; \
        if [ ! -d "$target" ]; then target="./"; fi; \
        CGO_ENABLED=0 go build -o /out/event-stream-service "$target"; \
    else \
        printf '#!/bin/sh\n' > /out/event-stream-service; \
        printf 'echo "event-stream-service source scaffold is not ready yet"\n' >> /out/event-stream-service; \
        chmod +x /out/event-stream-service; \
    fi

FROM alpine:3.21

WORKDIR /app
COPY --from=builder /out/event-stream-service /app/event-stream-service

EXPOSE 8083

CMD ["/app/event-stream-service"]
