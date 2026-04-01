package handler

import (
	"net/http"
	"strings"

	"github.com/sentinelflow/gateway-service/internal/auth"
)

func ListCases(deps Dependencies) http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		principal, ok := auth.PrincipalFromContext(r.Context())
		if !ok {
			WriteError(w, http.StatusUnauthorized, "unauthorized", "principal not found")
			return
		}

		items, err := deps.WorkflowClient.ListCases(r.Context(), principal.TenantID)
		if err != nil {
			WriteError(w, http.StatusBadGateway, "workflow_unavailable", err.Error())
			return
		}

		WriteJSON(w, http.StatusOK, map[string]any{
			"items": items,
		})
	}
}

func GetCase(deps Dependencies) http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		principal, ok := auth.PrincipalFromContext(r.Context())
		if !ok {
			WriteError(w, http.StatusUnauthorized, "unauthorized", "principal not found")
			return
		}

		caseID := strings.TrimPrefix(r.URL.Path, "/api/v1/cases/")
		if caseID == "" || caseID == r.URL.Path {
			WriteError(w, http.StatusBadRequest, "invalid_case_id", "case id is required")
			return
		}

		item, err := deps.WorkflowClient.GetCase(r.Context(), principal.TenantID, caseID)
		if err != nil {
			WriteError(w, http.StatusNotFound, "case_not_found", err.Error())
			return
		}

		WriteJSON(w, http.StatusOK, item)
	}
}
