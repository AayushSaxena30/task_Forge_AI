FROM maven:3.9.6-eclipse-temurin-17-alpine AS builder

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests -B

FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

RUN mkdir -p /app/data && chmod 777 /app/data

COPY --from=builder /app/target/*.jar app.jar

ENV PORT=8080 \
    SPRING_PROFILES_ACTIVE=prod \
    SPRING_JPA_HIBERNATE_DDL_AUTO=update \
    SPRING_DATASOURCE_URL=jdbc:h2:file:./data/taskforgedb;DB_CLOSE_ON_EXIT=FALSE;AUTO_RECONNECT=TRUE

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=5s --start-period=15s --retries=3 \
  CMD wget --quiet --tries=1 --spider http://localhost:${PORT:-8080}/api/dashboard/ceo-stats || exit 1

ENTRYPOINT ["java", "-jar", "app.jar"]
