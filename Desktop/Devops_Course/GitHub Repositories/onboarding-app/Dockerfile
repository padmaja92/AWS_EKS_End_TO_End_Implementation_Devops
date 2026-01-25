# Simple single-stage Dockerfile
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copy the pre-built JAR file
COPY target/onboarding-app-0.0.1-SNAPSHOT.jar app.jar

# Expose the port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
