package handler

import "net/http"

func Stream() http.HandlerFunc {
	return func(w http.ResponseWriter, _ *http.Request) {
		WriteJSON(w, http.StatusOK, map[string]any{
			"transport": "sse",
			"status":    "not_implemented",
			"message":   "realtime transport skeleton is ready for implementation",
		})
	}
}
