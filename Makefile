.PHONY: infra-up infra-down tree docs

infra-up:
	docker compose -f infra/compose/docker-compose.yml --env-file infra/env/.env.example up -d

infra-down:
	docker compose -f infra/compose/docker-compose.yml down -v

tree:
	powershell -NoProfile -Command "Get-ChildItem -Depth 3"

docs:
	@echo "Open docs/blueprints/sentinelflow-implementation-blueprint.md"
