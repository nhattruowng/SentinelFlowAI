package auth

import (
	"context"
	"errors"
	"net/http"
	"strings"

	"github.com/sentinelflow/gateway-service/internal/config"
)

var ErrUnauthorized = errors.New("unauthorized")

type Verifier interface {
	Verify(ctx context.Context, r *http.Request) (Principal, error)
}

type verifier struct {
	mode string
}

func NewVerifier(cfg config.Config) Verifier {
	return verifier{mode: cfg.AuthMode}
}

func (v verifier) Verify(_ context.Context, r *http.Request) (Principal, error) {
	if v.mode == "disabled" {
		return Principal{
			Subject:     headerOrDefault(r, "X-User-Id", "dev-user"),
			Email:       headerOrDefault(r, "X-User-Email", "operator@sentinelflow.local"),
			DisplayName: headerOrDefault(r, "X-User-Name", "Sentinel Operator"),
			TenantID:    headerOrDefault(r, "X-Tenant-Id", "tenant-demo"),
			Roles:       splitRoles(headerOrDefault(r, "X-User-Roles", "sf-admin,sf-operator")),
		}, nil
	}

	header := strings.TrimSpace(r.Header.Get("Authorization"))
	if !strings.HasPrefix(header, "Bearer ") {
		return Principal{}, ErrUnauthorized
	}

	token := strings.TrimSpace(strings.TrimPrefix(header, "Bearer "))
	if token == "" {
		return Principal{}, ErrUnauthorized
	}

	return Principal{
		Subject:     headerOrDefault(r, "X-User-Id", "oidc-user"),
		Email:       headerOrDefault(r, "X-User-Email", "user@sentinelflow.local"),
		DisplayName: headerOrDefault(r, "X-User-Name", "OIDC User"),
		TenantID:    headerOrDefault(r, "X-Tenant-Id", "tenant-demo"),
		Roles:       splitRoles(headerOrDefault(r, "X-User-Roles", "sf-operator")),
	}, nil
}

func headerOrDefault(r *http.Request, key, fallback string) string {
	value := strings.TrimSpace(r.Header.Get(key))
	if value == "" {
		return fallback
	}

	return value
}

func splitRoles(raw string) []string {
	parts := strings.Split(raw, ",")
	roles := make([]string, 0, len(parts))
	for _, part := range parts {
		trimmed := strings.TrimSpace(part)
		if trimmed != "" {
			roles = append(roles, trimmed)
		}
	}

	if len(roles) == 0 {
		return []string{"sf-operator"}
	}

	return roles
}
