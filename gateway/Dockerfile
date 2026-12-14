FROM eclipse-temurin:25.0.4.1_1-jre

LABEL org.opencontainers.image.title="gateway"
LABEL org.opencontainers.image.authors="Maria Rek"
LABEL org.opencontainers.image.version="0.0.1-SNAPSHOT"
LABEL org.opencontainers.image.description="API gateway"

ENV VERSION="0.0.1-SNAPSHOT"
ENV SERVER_PORT=8080
ENV BRANDS_URL=http://brand-service:8081
ENV COSMETICS_URL=http://cosmetic-service:8082

EXPOSE 8080

RUN useradd --system --no-create-home --shell /usr/sbin/nologin spring

COPY target/gateway-${VERSION}.jar /opt/gateway/gateway.jar

USER spring

CMD ["java", "-jar", "/opt/gateway/gateway.jar"]