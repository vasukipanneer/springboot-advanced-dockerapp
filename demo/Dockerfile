FROM eclipse-temurin:22-jre-alpine

WORKDIR /app

# create low-privilege user
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# copy application first
COPY target/dockerApp.jar app.jar

# switch to non-root user
USER appuser

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]