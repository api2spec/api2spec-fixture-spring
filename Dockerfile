FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Install maven
RUN apk add --no-cache maven

# Copy pom first for caching
COPY pom.xml ./
RUN mvn dependency:go-offline

# Copy source
COPY src ./src
RUN mvn package -DskipTests

EXPOSE 8080

CMD ["java", "-jar", "target/api2spec-fixture-spring-0.1.0.jar"]
