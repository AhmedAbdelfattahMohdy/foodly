FROM openjdk:17-jdk-slim

WORKDIR /app

COPY src/foodly/pom.xml .

RUN apt-get update && apt-get install -y maven && mvn dependency:go-offline

COPY src ./src

WORKDIR /app/src/foodly

CMD ["mvn", "spring-boot:run"]
