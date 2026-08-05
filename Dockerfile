FROM openjdk:17-jdk-alpine
WORKDIR /app
COPY sbv-0.0.1-SNAPSHOT.jar sbv-0.0.1-SNAPSHOT.jar
EXPOSE 8082
ENTRYPOINT [ "java","-jar","sbv-0.0.1-SNAPSHOT.jar" ]