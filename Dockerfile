# ----------- Build Stage -----------
FROM maven:3.8.4-openjdk-17-slim AS build

# Set working directory inside container
WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
RUN ./mvnw dependency:go-offline

# Copy the rest of the source code
COPY src ./src

# Build the application (skip tests if desired)
RUN ./mvnw clean package -DskipTests

# ----------- Runtime Stage -----------
FROM openjdk:17-jdk-slim

# Set working directory
WORKDIR /app

# Copy the jar from build stage
COPY --from=build /app/target/blog-app-apis-0.0.1-SNAPSHOT.jar .

# Expose port (optional)
EXPOSE 8080

# Run the app
ENTRYPOINT ["java", "-jar", "blog-app-apis-0.0.1-SNAPSHOT.jar"]
