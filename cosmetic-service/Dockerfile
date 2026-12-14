FROM maven:3.9.16-eclipse-temurin-25 AS build

WORKDIR /build

COPY pom.xml .
COPY src ./src

RUN --mount=type=cache,target=/root/.m2 mvn -B -q package -DskipTests

FROM eclipse-temurin:25.0.4.1_1-jre

LABEL org.opencontainers.image.title="cosmetic-service"
LABEL org.opencontainers.image.authors="Maria Rek"
LABEL org.opencontainers.image.version="0.0.1-SNAPSHOT"
LABEL org.opencontainers.image.description="Cosmetic (element) service"

ENV VERSION="0.0.1-SNAPSHOT"
ENV SERVER_PORT=8082
ENV SPRING_H2_CONSOLE_ENABLED=false

EXPOSE 8082

RUN useradd --system --no-create-home --shell /usr/sbin/nologin spring

COPY --from=build /build/target/cosmetic-service-${VERSION}.jar /opt/cosmetic-service/cosmetic-service.jar

USER spring

CMD ["java", "-jar", "/opt/cosmetic-service/cosmetic-service.jar"]
