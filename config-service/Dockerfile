FROM eclipse-temurin:21-jdk
LABEL authors="datrixdev"
WORKDIR /app
copy target/config-service-0.0.1-SNAPSHOT.jar /app/config-service-0.0.1-SNAPSHOT.jar

EXPOSE 8763

ENTRYPOINT ["java", "-jar", "/app/config-service-0.0.1-SNAPSHOT.jar"]