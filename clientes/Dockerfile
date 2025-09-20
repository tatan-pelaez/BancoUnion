# Usamos la imagen oficial de Java como base
FROM openjdk:21-jdk-slim

# Directorio dentro del contenedor
WORKDIR /app

# Copiamos el jar generado al contenedor
COPY target/clientes-0.0.1-SNAPSHOT.jar app.jar

# Exponemos el puerto que usa tu aplicación
EXPOSE 8080

# Comando para ejecutar la app
ENTRYPOINT ["java","-jar","app.jar"]
