# Etapa 1: Construcción (Compila el .jar)
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución (Corre el .jar en un entorno ligero)
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
# Render nos da la variable $PORT, usamos ese puerto
ENTRYPOINT ["sh", "-c", "java -jar app.jar --server.port=${PORT:-8080}"]