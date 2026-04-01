FROM gradle:8.12-jdk21-alpine AS builder

WORKDIR /workspace
COPY . .

RUN set -eux; \
    mkdir -p /out; \
    if [ -f gradlew ]; then \
        chmod +x ./gradlew; \
        ./gradlew clean bootJar --no-daemon; \
        cp "$(find build/libs -maxdepth 1 -type f -name '*.jar' | head -n 1)" /out/app.jar; \
    elif [ -f build.gradle ] || [ -f build.gradle.kts ]; then \
        gradle clean bootJar --no-daemon; \
        cp "$(find build/libs -maxdepth 1 -type f -name '*.jar' | head -n 1)" /out/app.jar; \
    else \
        printf '#!/bin/sh\n' > /out/run.sh; \
        printf 'echo "rules-policy-service source scaffold is not ready yet"\n' >> /out/run.sh; \
        chmod +x /out/run.sh; \
    fi

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app
COPY --from=builder /out /app

EXPOSE 8086 50056

CMD ["/bin/sh", "-c", "if [ -f /app/app.jar ]; then exec java -jar /app/app.jar; else exec /app/run.sh; fi"]
