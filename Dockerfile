FROM  openjdk:17.0.1-jdk-slim
#FROM eclipse-temurin:17-jdk-alpine


WORKDIR /app

COPY src/foodly/pom.xml .

RUN apt-get update && apt-get install -y maven && mvn dependency:go-offline

COPY src ./src

WORKDIR /app/src/foodly

CMD ["mvn", "spring-boot:run"]