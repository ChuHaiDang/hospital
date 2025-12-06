
FROM maven:3.9-eclipse-temurin-17-alpine AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -q -DskipTests clean package

FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY --from=build /app/target/clinic-booking-*.jar app.jar

EXPOSE 8080

ENV DB_HOST=db \
    DB_PORT=3306 \
    DB_NAME=clinic_booking \
    DB_USER=clinic \
    DB_PASSWORD=clinic

ENTRYPOINT ["java", "-jar", "app.jar"]
