# syntax=docker/dockerfile:1

# Step 1: build the app
FROM eclipse-temurin:21-jdk AS build
WORKDIR /src
COPY .mvn .mvn
COPY mvnw pom.xml ./
COPY src src
# Tests are run separately with ./scripts/run.sh test
RUN --mount=type=cache,target=/root/.m2 ./mvnw -B -DskipTests package
RUN java -Djarmode=tools -jar target/kural.jar extract --destination app

# Step 2: a smaller image with only what is needed to run
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --no-create-home kural
# Libraries change rarely, so they get their own layer
COPY --from=build /src/app/lib lib
COPY --from=build /src/app/kural.jar kural.jar
USER kural
ENV SPRING_PROFILES_ACTIVE=prod
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75"
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "kural.jar"]
