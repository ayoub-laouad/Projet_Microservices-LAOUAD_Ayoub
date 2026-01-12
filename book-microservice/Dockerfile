# Utilisation d'une image Java légère
FROM eclipse-temurin:21-jdk-jammy 

# Définition du fichier JAR 
ARG JAR_FILE=target/book-microservice-0.0.1-SNAPSHOT.jar

# Copie du JAR dans l'image
COPY ${JAR_FILE} book-service.jar

# Port exposé
EXPOSE 8081

# Commande de lancement
ENTRYPOINT ["java", "-jar", "/book-service.jar"]