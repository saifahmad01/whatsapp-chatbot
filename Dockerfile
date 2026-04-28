# ────────────────────────────────────────────
# Stage 1: Build the JAR using Maven
# ────────────────────────────────────────────
FROM maven:3.9.6-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy pom.xml first (layer caching — faster rebuilds)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Now copy source code
COPY src ./src

# Build the JAR, skip tests (tests run in CI, not during build)
RUN mvn clean package -DskipTests -B

# ────────────────────────────────────────────
# Stage 2: Minimal runtime image
# ────────────────────────────────────────────
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Create a non-root user (security best practice)
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# Copy only the JAR from builder stage
COPY --from=builder /app/target/*.jar app.jar

# Switch to non-root user
USER appuser

# Render sets PORT dynamically — expose is just documentation
EXPOSE 8080

# JVM tuning for containers + use Render's PORT variable
ENTRYPOINT ["sh", "-c", "java \
  -XX:MaxRAMPercentage=75.0 \
  -Djava.security.egd=file:/dev/./urandom \
  -jar app.jar \
  --server.port=${PORT:-8080}"]