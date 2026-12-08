FROM eclipse-temurin:25-jdk AS builder
WORKDIR /app
COPY pom.xml ./
COPY mvnw ./
COPY .mvn .mvn
COPY --chmod=755 mvnw ./
RUN ./mvnw dependency:go-offline -B
COPY src ./src
COPY .git ./.git
RUN ./mvnw clean package -DskipTests -B

FROM gcr.io/distroless/java25-debian13:nonroot AS runtime
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8080
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75.0 -XX:+ExitOnOutOfMemoryError"
ENTRYPOINT ["java", "-jar", "app.jar"]