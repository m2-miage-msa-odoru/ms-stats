# ══════════════════════════════════════════════
# Stage 1 — BUILD
# ══════════════════════════════════════════════
FROM maven:3.9-eclipse-temurin-21-alpine AS build

WORKDIR /app

COPY pom.xml ./pom.xml
COPY rest-api-stats/pom.xml ./rest-api-stats/pom.xml
COPY server-stats/pom.xml ./server-stats/pom.xml

RUN mvn dependency:go-offline -q

COPY rest-api-stats/src ./rest-api-stats/src
COPY server-stats/src ./server-stats/src

RUN mvn clean package -DskipTests -q

# ══════════════════════════════════════════════
# Stage 2 — RUNTIME
# ══════════════════════════════════════════════
FROM eclipse-temurin:21-jre-alpine AS runtime

WORKDIR /app

LABEL maintainer="fello.miage" \
      service="stats-service" \
      version="0.0.1-SNAPSHOT"

RUN apk add --no-cache curl && \
    addgroup -S odoru && \
    adduser -S odoru -G odoru && \
    mkdir -p /app/config && \
    chown -R odoru:odoru /app

COPY --from=build --chown=odoru:odoru /app/server-stats/target/*.jar app.jar

EXPOSE 8085

USER odoru

ENTRYPOINT ["java", \
            "-XX:+UseContainerSupport", \
            "-XX:MaxRAMPercentage=75.0", \
            "-XX:+ExitOnOutOfMemoryError", \
            "-Djava.security.egd=file:/dev/./urandom", \
            "-Dspring.cloud.config.import-check.enabled=false", \
            "-jar", \
            "app.jar"]
