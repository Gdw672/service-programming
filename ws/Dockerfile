FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY lib /app/lib
COPY pom.xml .
COPY src ./src

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]