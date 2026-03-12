

FROM eclipse-temurin:21-jdk-jammy
WORKDIR /crud
COPY target/*.jar crud.jar
ENTRYPOINT ["java","-jar","crud.jar"]