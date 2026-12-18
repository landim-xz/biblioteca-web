# Build
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY . .
RUN chmod +x mvnw && ./mvnw -DskipTests package

# Execução
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/biblioteca-web-0.1.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
