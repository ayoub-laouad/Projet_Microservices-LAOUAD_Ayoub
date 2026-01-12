# Utilisation d'une image Java légère
FROM eclipse-temurin:21-jdk-jammy 

# Définition du fichier JAR (adaptez le nom selon votre projet)
ARG JAR_FILE=target/api-gateway-0.0.1-SNAPSHOT.jar

# Copie du JAR dans l'image
COPY ${JAR_FILE} api-gateway.jar

# Port exposé (doit correspondre au port du service)
EXPOSE 8080

# Commande de lancement
ENTRYPOINT ["java", "-jar", "/api-gateway.jar"]