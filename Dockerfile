# Use a Maven image that includes Java 17
FROM eclipse-temurin:17-jdk-focal

WORKDIR /opt
COPY target/*.jar /opt/app.jar

# Command to run the Spring Boot application
# 'java -jar' executes the JAR file
ENTRYPOINT ["java", "-jar", "app.jar"]