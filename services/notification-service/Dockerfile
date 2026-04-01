FROM golang:1.26-alpine AS builder

WORKDIR /src
COPY . .

RUN set -eux; \
    mkdir -p /out; \
    if [ -f go.mod ] && [ -d cmd ] && [ -d internal ]; then \
        go mod download; \
        target="./cmd/server"; \
        if [ ! -d "$target" ]; then target="./"; fi; \
        CGO_ENABLED=0 go build -o /out/notification-service "$target"; \
    else \
        printf '#!/bin/sh\n' > /out/notification-service; \
        printf 'echo "notification-service source scaffold is not ready yet"\n' >> /out/notification-service; \
        chmod +x /out/notification-service; \
    fi

FROM alpine:3.21

WORKDIR /app
COPY --from=builder /out/notification-service /app/notification-service

EXPOSE 8088

CMD ["/app/notification-service"]
