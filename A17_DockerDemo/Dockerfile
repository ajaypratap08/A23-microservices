FROM ubuntu:latest
LABEL authors="Dell"

ENTRYPOINT ["top", "-b"]
# Use correct JDK
FROM openjdk:22-jdk

# Copy jar from target folder to container
COPY target/rest-demo.jar /app/rest-demo.jar

# Set working directory
WORKDIR /app

# Run the jar
CMD ["java", "-jar", "rest-demo.jar"]
