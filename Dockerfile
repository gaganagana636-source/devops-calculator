FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/calculator-1.0.jar app.jar

USER 10001:10001

CMD ["java", "-jar", "app.jar"]
