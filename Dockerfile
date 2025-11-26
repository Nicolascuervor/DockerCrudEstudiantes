FROM eclipse-temurin:23-jdk

WORKDIR /app

# Creamos la carpeta del paquete
RUN mkdir gestion

COPY src/main/java/gestion/CrudEstudiantes.java ./gestion/

# Compilamos
RUN javac gestion/CrudEstudiantes.java

# Ejecutamos
CMD ["java", "gestion.CrudEstudiantes"]