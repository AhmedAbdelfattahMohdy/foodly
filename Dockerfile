# Build stage
FROM maven:3.8.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copy Maven wrapper and POM
COPY src/foodly/pom.xml .
#COPY src/foodly/mvnw .
#COPY src/foodly/.mvn .mvn

# Download all dependencies (Changed layer)
#RUN chmod +x mvnw && \
#    ./mvnw dependency:go-offline -B

# Copy source code
COPY src/foodly/src ./src

# Build the application
RUN ./mvnw clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Copy the JAR file from the build stage
COPY --from=build /app/target/*.jar app.jar

# Expose the application port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
