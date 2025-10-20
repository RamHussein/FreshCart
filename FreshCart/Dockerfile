# 1️⃣ Use an official lightweight JDK base image
FROM openjdk:21-jdk-slim

# 2️⃣ Set the working directory inside the container
WORKDIR /app

# 3️⃣ Copy the packaged JAR into the container
COPY target/*.jar app.jar

# 4️⃣ Expose the default Spring Boot port
EXPOSE 8080

# 5️⃣ Run the application with the Docker profile
ENTRYPOINT ["java", "-jar", "app.jar", "--spring.profiles.active=docker"]
