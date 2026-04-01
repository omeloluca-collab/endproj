FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /build

COPY pom.xml pom.xml
COPY order-service/pom.xml order-service/pom.xml
COPY processing-service/pom.xml processing-service/pom.xml
COPY print-service/pom.xml print-service/pom.xml
COPY print-service/src print-service/src

RUN mvn -pl print-service -am clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /build/print-service/target/print-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
