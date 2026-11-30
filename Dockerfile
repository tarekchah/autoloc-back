# Image du livrable Spring Boot (jar construit par Maven dans target/)
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY target/autoloc-api-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
