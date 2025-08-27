# ---------- Stage 1: Build ----------
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app

# 1️⃣ Pre-download dependencies – leverages Docker cache
COPY mvnw .
COPY .mvn/ .mvn/
COPY pom.xml .
RUN chmod +x mvnw && ./mvnw -B -Dmaven.test.skip=true dependency:go-offline

# 2️⃣ Build application
COPY src ./src
RUN ./mvnw -B clean package -Dmaven.test.skip=true

# ---------- Stage 2: Runtime ----------
FROM eclipse-temurin:17-jre
ENV JAVA_TOOL_OPTIONS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"
WORKDIR /app

# Create non-root user for better security
RUN addgroup --system spring && adduser --system spring --ingroup spring
USER spring:spring

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
