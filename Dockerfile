FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /workspace
COPY ecommerce-backend/ecommerce-backend/pom.xml ./pom.xml
COPY ecommerce-backend/ecommerce-backend/src ./src
RUN mvn -q -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /workspace/target/ecommerce-backend-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
