FROM node:26.13.0-alpine AS build

ENV NG_CLI_ANALYTICS=false

WORKDIR /app

COPY package.json package-lock.json ./
RUN npm ci

COPY . .
RUN npm run build

FROM nginx:1.30.8

LABEL org.opencontainers.image.title="frontend"
LABEL org.opencontainers.image.authors="Maria Rek"
LABEL org.opencontainers.image.version="0.0.1-SNAPSHOT"
LABEL org.opencontainers.image.description="Frontend Application"

ENV VERSION="0.0.1-SNAPSHOT"
ENV API_URL=http://gateway:8080

EXPOSE 80

COPY --from=build /app/dist/frontend/browser /usr/share/nginx/html
COPY nginx/default.conf.template /etc/nginx/templates/default.conf.template
