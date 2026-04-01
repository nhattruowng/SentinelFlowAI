package handler

import (
	"net/http"

	"github.com/sentinelflow/gateway-service/internal/auth"
)

func DashboardSummary(deps Dependencies) http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		principal, ok := auth.PrincipalFromContext(r.Context())
		if !ok {
			WriteError(w, http.StatusUnauthorized, "unauthorized", "principal not found")
			return
		}

		summary, err := deps.WorkflowClient.GetDashboardSummary(r.Context(), principal.TenantID)
		if err != nil {
			WriteError(w, http.StatusBadGateway, "workflow_unavailable", err.Error())
			return
		}

		WriteJSON(w, http.StatusOK, summary)
	}
}
