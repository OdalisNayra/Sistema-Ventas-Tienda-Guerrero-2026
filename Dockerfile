# =========================================================
# ETAPA 1: COMPILAR EL PROYECTO
# =========================================================
FROM tomcat:11.0.29-jdk25-temurin AS build

USER root

# Instalar Apache Ant
RUN apt-get update \
    && apt-get install -y ant \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

# Copiar el proyecto
COPY . .

# Compilar el proyecto NetBeans y generar el WAR
RUN ant -Dj2ee.server.home=/usr/local/tomcat clean dist


# =========================================================
# ETAPA 2: EJECUTAR EN TOMCAT
# =========================================================
FROM tomcat:11.0.29-jre25-temurin

# Eliminar aplicaciones de ejemplo de Tomcat
RUN rm -rf /usr/local/tomcat/webapps/*

# Copiar nuestro WAR como aplicación principal
COPY --from=build /app/dist/VENTAS_GUERRERO.war \
     /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080

CMD ["catalina.sh", "run"]