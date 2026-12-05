FROM maven:3.10.2-eclipse-temurin-17 AS BUILD
WORKDIR /app
COPY . .

RUN mvn clean install -DskipTest
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8083
CMD ["java", "-jar", "/app/app.jar"]
