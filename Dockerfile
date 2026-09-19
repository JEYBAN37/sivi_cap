# Usa la imagen de Maven con la versión de Java correcta (ejemplo Java 21)
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Fase de ejecución ligera con la misma versión de Java
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

ENV JAVA_TOOL_OPTIONS="-Xms128m -Xmx300m -XX:+UseSerialGC -XX:MaxMetaspaceSize=128m"

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]