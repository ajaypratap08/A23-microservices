FROM ubuntu:latest
LABEL authors="Dell"

ENTRYPOINT ["top", "-b"]

FROM openjdk:22-jdk
ADD target/rest-demo.jar rest-demo.jar
ENTRYPOINT ["java","-jar","/rest-demo.jar"]