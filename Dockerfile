FROM eclipse-temurin:21-jdk AS builder
COPY . /app
WORKDIR /app
RUN --mount=type=cache,target=/root/.gradle \
    ./gradlew --no-daemon --build-cache bootJar

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=builder /app/build/libs/*.jar pipe.jar

ENTRYPOINT ["java","-jar","pipe.jar"]