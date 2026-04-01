FROM golang:1.26-alpine AS builder

WORKDIR /src
COPY go.mod ./
COPY cmd ./cmd
COPY internal ./internal

RUN go build -o /bin/gateway-service ./cmd/server

FROM alpine:3.21

WORKDIR /app
COPY --from=builder /bin/gateway-service /app/gateway-service
COPY api/openapi /app/api/openapi

EXPOSE 8081

CMD ["/app/gateway-service"]
