# Frontend

Angular app for browsing and editing brands and their cosmetics. It talks to the backend only through the gateway.

In Docker Compose the app is built in the image and served by NGINX, which forwards `/api` to the gateway (see `Dockerfile` and `nginx/default.conf.template`).

To work on the frontend alone, start the backend with Docker Compose and run:

```bash
npm ci
npm start
```

`npm start` serves the app at http://localhost:4200 and proxies `/api` to the gateway on http://localhost:8080 (`proxy.conf.json`). Run the tests with `npm test`.
