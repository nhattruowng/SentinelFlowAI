FROM node:22-alpine AS builder

WORKDIR /app
COPY . .

RUN set -eux; \
    mkdir -p /out; \
    if [ -f package-lock.json ]; then \
        npm ci; \
        npm run build; \
    elif [ -f package.json ]; then \
        npm install; \
        npm run build; \
    else \
        printf '<!doctype html><html><body><h1>frontend-dashboard scaffold is not ready yet</h1></body></html>' > /out/index.html; \
        exit 0; \
    fi; \
    if [ -d dist ]; then \
        cp -R dist/. /out/; \
    elif [ -d build ]; then \
        cp -R build/. /out/; \
    else \
        printf '<!doctype html><html><body><h1>frontend-dashboard build output was not found</h1></body></html>' > /out/index.html; \
    fi

FROM nginx:1.27-alpine

COPY --from=builder /out /usr/share/nginx/html

EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]
