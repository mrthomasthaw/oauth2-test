# Stage 1: Build the application
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run the application
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /build/target/oauth2-admin-*.jar oauth2-admin.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "oauth2-admin.jar"]

