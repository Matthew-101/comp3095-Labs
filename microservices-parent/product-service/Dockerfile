# =================================================
# Dockerfile for our Spring Boot product-service
# =================================================

# STAGE 1: Build Image
FROM eclipse-temurin:26-jdk AS build

# Set working directory
WORKDIR /app

# === Copy root-level Gradle files (build context = microserices-parent/) ===
# settings NOT setting
COPY ./build.gradle.kts ./settings.gradle.kts ./
COPY ./build.gradle.kts ./
COPY ./gradlew ./gradlew.bat ./
COPY ./gradle ./gradle

# Copy product-service module source files
COPY ./product-service/build.gradle.kts ./product-service/build.gradle.kts
COPY ./product-service/src ./product-service/src

# Give execute permissions to Gradle wrapper
RUN chmod +x ./gradlew

# Build only the produc-service module/micro-service
RUN ./gradlew  :product-service:clean :product-service:bootjar --no-daemon

# STAGE 2: Package (Runtime) Stage
FROM eclipse-temurin:26-jdk

WORKDIR /app

COPY --from=build /app/product-service/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

