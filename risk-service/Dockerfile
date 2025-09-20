# ---- Build stage ----
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Pré-télécharger les dépendances pour accélérer les builds
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline

# Compiler & repackage
COPY src ./src
RUN mvn -q -DskipTests package spring-boot:repackage

# ---- Runtime stage ----
FROM eclipse-temurin:21-jre
WORKDIR /app

# Optionnel : variables Java (mémoire, GC, etc.)
ENV JAVA_OPTS=""

# Copier l’artefact
COPY --from=build /app/target/*.jar /app/app.jar

# Port interne du service
EXPOSE 8083

# Démarrage
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar /app/app.jar"]

