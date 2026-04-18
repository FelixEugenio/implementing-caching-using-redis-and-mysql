FROM eclipse-temurin:21-jdk
EXPOSE 8081
ADD target/*.jar automation-integration.jar
ENTRYPOINT ["java","-jar","/automation-integration.jar"]