# Image contains small Ubuntu Linux + OpenJDK21 created by the Eclipse Temurin project
FROM eclipse-temurin:21-jdk

WORKDIR /app

# Copy only the jar file as this has everything and remname it to app.jar
COPY target/microservice-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
