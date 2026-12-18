FROM openjdk:17-jdk-slim
WORKDIR /app
COPY . .
RUN ./mvnw clean package -DskipTests
CMD ["java", "-jar", "target/app-0.0.1-SNAPSHOT.jar"]
EXPOSE 8080
