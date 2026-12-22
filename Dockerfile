# Estágio 1: Build da aplicação com Maven
FROM maven:3.9.9-eclipse-temurin-25 AS build
WORKDIR /app

# Copia o pom.xml primeiro para aproveitar o cache de dependências do Docker
COPY pom.xml .
RUN mvn dependency:go-offline

# Copia o código-fonte e gera o arquivo .jar (pulando testes que já rodam no CI)
COPY src ./src
RUN mvn clean package -DskipTests

# Estágio 2: Imagem final leve apenas com o JRE para execução
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app

# Cria um usuário sem privilégios de root por boa prática de segurança
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

# Copia o artefato gerado no estágio anterior
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8081

# Permite sobrescrever configurações via variáveis de ambiente ao subir o container
ENTRYPOINT ["java", "-jar", "app.jar"]
