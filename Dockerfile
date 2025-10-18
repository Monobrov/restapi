FROM gradle:8.5-jdk21 AS builder

COPY . .
COPY settings.gradle /home/gradle

RUN gradle build

FROM eclipse-temurin:21-jdk-alpine

COPY --from=builder /build/libs/*.jar api.jar

ENTRYPOINT ["java", "-jar", "api.jar"]
