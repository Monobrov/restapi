FROM gradle:8.5-jdk21 AS builder

WORKDIR /home/gradle/project
COPY . .

RUN gradle build

FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY --from=builder /home/gradle/project/build/libs/*.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]
