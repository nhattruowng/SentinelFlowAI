package config

import (
	"fmt"
	"os"
	"strconv"
	"strings"
)

type Config struct {
	ServiceName        string
	Environment        string
	Port               int
	AllowedOrigins     []string
	AuthMode           string
	OIDCIssuerURL      string
	OIDCAudience       string
	IdentityGRPCAddr   string
	WorkflowGRPCAddr   string
	AuditGRPCAddr      string
	EventStreamBaseURL string
	RedisAddr          string
	LogLevel           string
}

func Load() Config {
	return Config{
		ServiceName:        getEnv("SERVICE_NAME", "gateway-service"),
		Environment:        getEnv("APP_ENV", "development"),
		Port:               getEnvAsInt("GATEWAY_HTTP_PORT", 8081),
		AllowedOrigins:     getEnvAsSlice("GATEWAY_ALLOWED_ORIGINS", []string{"*"}),
		AuthMode:           strings.ToLower(getEnv("AUTH_MODE", "disabled")),
		OIDCIssuerURL:      getEnv("OIDC_ISSUER_URL", ""),
		OIDCAudience:       getEnv("OIDC_AUDIENCE", ""),
		IdentityGRPCAddr:   getEnv("IDENTITY_GRPC_ADDR", "localhost:50051"),
		WorkflowGRPCAddr:   getEnv("WORKFLOW_GRPC_ADDR", "localhost:50061"),
		AuditGRPCAddr:      getEnv("AUDIT_GRPC_ADDR", "localhost:50071"),
		EventStreamBaseURL: getEnv("EVENT_STREAM_BASE_URL", "http://localhost:8082"),
		RedisAddr:          getEnv("REDIS_ADDR", "localhost:6379"),
		LogLevel:           strings.ToLower(getEnv("LOG_LEVEL", "info")),
	}
}

func (c Config) HTTPAddress() string {
	return fmt.Sprintf(":%d", c.Port)
}

func getEnv(key, fallback string) string {
	value := strings.TrimSpace(os.Getenv(key))
	if value == "" {
		return fallback
	}

	return value
}

func getEnvAsInt(key string, fallback int) int {
	value := strings.TrimSpace(os.Getenv(key))
	if value == "" {
		return fallback
	}

	parsed, err := strconv.Atoi(value)
	if err != nil {
		return fallback
	}

	return parsed
}

func getEnvAsSlice(key string, fallback []string) []string {
	value := strings.TrimSpace(os.Getenv(key))
	if value == "" {
		return fallback
	}

	parts := strings.Split(value, ",")
	result := make([]string, 0, len(parts))
	for _, part := range parts {
		trimmed := strings.TrimSpace(part)
		if trimmed != "" {
			result = append(result, trimmed)
		}
	}

	if len(result) == 0 {
		return fallback
	}

	return result
}
