FROM eclipse-temurin:17-jre-focal

WORKDIR /app


COPY target/game-1.0-SNAPSHOT.jar app.jar

EXPOSE 8088

ENTRYPOINT ["java", "-jar", "app.jar"]