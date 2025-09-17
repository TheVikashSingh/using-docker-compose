FROM eclipse-temurin:17
COPY target/people-database.jar people-database.jar
ENTRYPOINT ["java","-jar","/people-database.jar"]


