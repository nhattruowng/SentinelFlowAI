package handler

import (
	"net/http"
	"strings"

	"github.com/sentinelflow/gateway-service/internal/auth"
)

func ListTasks(deps Dependencies) http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		principal, ok := auth.PrincipalFromContext(r.Context())
		if !ok {
			WriteError(w, http.StatusUnauthorized, "unauthorized", "principal not found")
			return
		}

		items, err := deps.WorkflowClient.ListTasks(r.Context(), principal.TenantID)
		if err != nil {
			WriteError(w, http.StatusBadGateway, "workflow_unavailable", err.Error())
			return
		}

		WriteJSON(w, http.StatusOK, map[string]any{
			"items": items,
		})
	}
}

func ApproveTask(deps Dependencies) http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		principal, ok := auth.PrincipalFromContext(r.Context())
		if !ok {
			WriteError(w, http.StatusUnauthorized, "unauthorized", "principal not found")
			return
		}

		taskID := strings.TrimPrefix(r.URL.Path, "/api/v1/tasks/")
		taskID = strings.TrimSuffix(taskID, "/approve")
		taskID = strings.Trim(taskID, "/")
		if taskID == "" {
			WriteError(w, http.StatusBadRequest, "invalid_task_id", "task id is required")
			return
		}

		item, err := deps.WorkflowClient.ApproveTask(r.Context(), principal.TenantID, taskID)
		if err != nil {
			WriteError(w, http.StatusNotFound, "task_not_found", err.Error())
			return
		}

		WriteJSON(w, http.StatusOK, item)
	}
}
