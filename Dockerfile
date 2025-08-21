# Usa una imagen base de Java optimizada para aplicaciones Spring
FROM openjdk:17-jdk-slim

# Define un argumento para el nombre del archivo JAR
ARG JAR_FILE=target/*.jar

# Copia el archivo JAR en el contenedor como 'app.jar'
COPY ${JAR_FILE} app.jar

# Define el puerto que la aplicación escuchará
EXPOSE 8080

# Comando para ejecutar la aplicación cuando el contenedor se inicie
ENTRYPOINT ["java", "-jar", "app.jar"]