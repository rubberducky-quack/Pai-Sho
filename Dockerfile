FROM maven:3.9-eclipse-temurin-17-focal AS builder

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline


COPY src ./src


RUN mvn package -DskipTests


FROM eclipse-temurin:17-jre-focal


WORKDIR /app


COPY --from=builder /app/target/game-1.0-SNAPSHOT.jar app.jar

# todo check if exposing is needed
# EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]