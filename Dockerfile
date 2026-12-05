# Estágio 1: Build da aplicação
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

# Copia os arquivos do Gradle e baixa as dependências (aproveita cache do Docker)
COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./
RUN chmod +x ./gradlew
RUN ./gradlew dependencies --no-daemon

# Copia o código-fonte e gera o .jar
COPY src src
RUN ./gradlew bootJar --no-daemon

# Estágio 2: Execução (imagem final leve)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copia apenas o .jar gerado no estágio anterior
COPY --from=build /app/build/libs/*.jar app.jar

# Expõe a porta padrão e limita o uso de RAM para o plano gratuito (512MB)
EXPOSE 8080
ENTRYPOINT ["java", "-Xmx384m", "-Xms256m", "-jar", "app.jar"]
