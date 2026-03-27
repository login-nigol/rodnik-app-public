# Этап сборки — компилируем Java проект
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
# Скачиваем зависимости отдельно — кэшируется Docker-ом
COPY src ./src
RUN mvn clean package -DskipTests

# Этап запуска — только JRE, без Maven
FROM eclipse-temurin:21-jre
WORKDIR /app
# Копируем собранный jar из этапа сборки
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]