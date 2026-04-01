package handler

import (
	"encoding/json"
	"net/http"

	"github.com/sentinelflow/gateway-service/internal/clients"
)

func IngestTicket(deps Dependencies) http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		var request clients.IngestTicketRequest
		if err := json.NewDecoder(r.Body).Decode(&request); err != nil {
			WriteError(w, http.StatusBadRequest, "invalid_json", "request body must be valid JSON")
			return
		}

		if request.TenantID == "" || request.TicketID == "" || request.Title == "" {
			WriteError(w, http.StatusBadRequest, "validation_failed", "tenant_id, ticket_id, and title are required")
			return
		}

		result, err := deps.EventStreamClient.IngestTicket(r.Context(), request)
		if err != nil {
			WriteError(w, http.StatusBadGateway, "event_stream_unavailable", err.Error())
			return
		}

		WriteJSON(w, http.StatusAccepted, result)
	}
}
