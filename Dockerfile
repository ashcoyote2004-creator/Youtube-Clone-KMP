# --- Stage 1: build the production Kotlin/JS (Compose Multiplatform Web) bundle ---
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY . .
RUN ./gradlew :composeApp:jsBrowserDistribution --no-daemon --console=plain -Dorg.gradle.jvmargs="-Xmx3g"

# --- Stage 2: serve the static output with nginx on Render's $PORT ---
FROM nginx:1.27-alpine
COPY --from=build /app/composeApp/build/dist/js/productionExecutable /usr/share/nginx/html
COPY deploy/nginx.conf.template /etc/nginx/templates/default.conf.template
COPY deploy/write-config.sh /docker-entrypoint.d/40-write-config.sh
# Render injects PORT; the nginx image templates ${PORT} into the config at start (listens on 0.0.0.0).
ENV PORT=10000
EXPOSE 10000
