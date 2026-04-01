package handler

import (
	"net/http"

	"github.com/sentinelflow/gateway-service/internal/auth"
)

func ListAuditEvents(deps Dependencies) http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		principal, ok := auth.PrincipalFromContext(r.Context())
		if !ok {
			WriteError(w, http.StatusUnauthorized, "unauthorized", "principal not found")
			return
		}

		items, err := deps.AuditClient.ListEvents(r.Context(), principal.TenantID)
		if err != nil {
			WriteError(w, http.StatusBadGateway, "audit_unavailable", err.Error())
			return
		}

		WriteJSON(w, http.StatusOK, map[string]any{
			"items": items,
		})
	}
}
