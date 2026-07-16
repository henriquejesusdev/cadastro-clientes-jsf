FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q clean package -DskipTests

FROM payara/server-full:6.2025.6-jdk17
USER root
RUN wget -q -O /opt/payara/appserver/glassfish/domains/domain1/lib/postgresql.jar \
    https://repo1.maven.org/maven2/org/postgresql/postgresql/42.7.7/postgresql-42.7.7.jar
USER payara
COPY --from=build /app/target/cadastro-clientes.war $DEPLOY_DIR/cadastro-clientes.war
COPY post-boot-commands.asadmin $POSTBOOT_COMMANDS
