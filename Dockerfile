FROM maven:3.8.1-openjdk-17 as build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM tomcat:10.1-jdk17-openjdk-slim
COPY --from=build /app/WebApp/target/fooddelivery.war $CATALINA_HOME/webapps/fooddelivery.war
COPY --from=build /app/WebApp/target/fooddelivery.war $CATALINA_HOME/webapps/ROOT.war

# Set environment variables for database
ENV FOODDB_URL="jdbc:mysql://${DB_HOST}:3306/fooddb?useSSL=false&serverTimezone=UTC"
ENV FOODDB_USER="${DB_USER}"
ENV FOODDB_PASSWORD="${DB_PASSWORD}"

EXPOSE 8080

CMD ["catalina.sh", "run"]
