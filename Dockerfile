
# Use a lightweight JDK 17 base image
FROM eclipse-temurin:17-jdk-alpine

# Set working directory inside container
WORKDIR /app

# Copy your Spring Boot fat jar to the container
COPY target/MovieBookingReviewAPI-3.3.0.jar app.jar

# Copy your production properties file
COPY src/main/resources/application.properties /app/application.properties

# Create a directory for logs (optional, remove if not needed)
RUN mkdir /app/logs

# Expose the port your Spring Boot app listens on
EXPOSE 8080

# Command to run the application with production profile and custom config location
CMD ["java", "-jar", "app.jar","--spring.config.location=file:/app/application.properties"]
