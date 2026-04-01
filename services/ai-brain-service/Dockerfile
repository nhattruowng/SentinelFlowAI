FROM python:3.12-slim

WORKDIR /app
COPY . .

RUN set -eux; \
    python -m pip install --no-cache-dir --upgrade pip; \
    if [ -f requirements.txt ]; then python -m pip install --no-cache-dir -r requirements.txt; fi; \
    if [ -f pyproject.toml ]; then python -m pip install --no-cache-dir .; fi; \
    printf '#!/bin/sh\n' > /app/entrypoint.sh; \
    printf 'set -eu\n' >> /app/entrypoint.sh; \
    printf 'if [ -f /app/main.py ]; then exec python /app/main.py; fi\n' >> /app/entrypoint.sh; \
    printf 'if [ -f /app/app/main.py ]; then exec python /app/app/main.py; fi\n' >> /app/entrypoint.sh; \
    printf 'if [ -f /app/app.py ]; then exec python /app/app.py; fi\n' >> /app/entrypoint.sh; \
    printf 'echo "ai-brain-service source scaffold is not ready yet"\n' >> /app/entrypoint.sh; \
    chmod +x /app/entrypoint.sh

EXPOSE 8084 50054

CMD ["/app/entrypoint.sh"]
