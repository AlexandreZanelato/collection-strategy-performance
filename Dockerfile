# backend/Dockerfile
FROM eclipse-temurin:21-jdk

EXPOSE 8080

COPY build/libs/z-cpf-blacklist-1.0-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-Djava.net.preferIPv4Stack=true", "-jar", "/app.jar", "--server.address=0.0.0.0"]