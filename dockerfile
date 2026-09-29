# Usa uma imagem do OpenJDK para rodar a aplicação
FROM eclipse-temurin:17-jdk-alpine

# Define o diretório de trabalho dentro do container
WORKDIR /app

# Copia os arquivos de configuração do Gradle e o código fonte
COPY . .

RUN chmod +x ./gradlew && ./gradlew bootJar --no-daemon

# Expõe a porta padrão da aplicação Spring Boot
EXPOSE 8080

# Comando para rodar o arquivo .jar gerado na pasta build/libs
CMD ["sh", "-c", "java -jar build/libs/*.jar"]
