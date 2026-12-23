FROM --platform=$BUILDPLATFORM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src src
RUN mvn -B -ntp clean verify

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/uptime-budget.jar .
USER 10001
ENTRYPOINT ["java", "-jar", "uptime-budget.jar"]
