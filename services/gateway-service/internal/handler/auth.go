package handler

import (
	"net/http"

	"github.com/sentinelflow/gateway-service/internal/auth"
)

func Me(deps Dependencies) http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		principal, ok := auth.PrincipalFromContext(r.Context())
		if !ok {
			WriteError(w, http.StatusUnauthorized, "unauthorized", "principal not found")
			return
		}

		profile, err := deps.IdentityClient.GetProfile(r.Context(), principal.Subject)
		if err != nil {
			WriteError(w, http.StatusBadGateway, "identity_unavailable", err.Error())
			return
		}

		WriteJSON(w, http.StatusOK, profile)
	}
}
