FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY target/parqueadero-crud-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
