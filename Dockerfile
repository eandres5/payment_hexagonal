FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

COPY payment-order-domain /app/payment-order-domain
COPY payment-order-application /app/payment-order-application
COPY payment-order-infrastructure /app/payment-order-infrastructure

RUN mvn -q -f payment-order-domain/pom.xml clean install
RUN mvn -q -f payment-order-application/pom.xml clean install

RUN mvn -f payment-order-infrastructure/pom.xml clean package -DskipTests -Dcheckstyle.skip=true

FROM eclipse-temurin:21-jdk
WORKDIR /app

COPY --from=build /app/payment-order-infrastructure/target/payment-order-infrastructure-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]