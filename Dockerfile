# Etapa 1: Construcción (Usamos una imagen de Maven con Java 21)
FROM maven:3.9.8-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución (Usamos una imagen de Java 21 para correr el .jar)
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
# Render nos da la variable $PORT, usamos ese puerto
ENTRYPOINT ["sh", "-c", "java -jar app.jar --server.port=${PORT:-8080}"]