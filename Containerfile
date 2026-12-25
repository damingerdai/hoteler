FROM docker.io/azul/zulu-openjdk:25.0.5.1-jdk AS builder
WORKDIR /app

COPY gradle ./gradle
COPY settings.gradle build.gradle gradlew ./
RUN sed -i 's|https\\://services.gradle.org/distributions/|https\\://mirrors.cloud.tencent.com/gradle/|g' gradle/wrapper/gradle-wrapper.properties && \
    mkdir -p /root/.gradle/init.d && cp ./gradle/init.d/mirrors.gradle /root/.gradle/init.d/mirrors.gradle
RUN ./gradlew dependencies --no-daemon --parallel --configure-on-demand
COPY src ./src
RUN ./gradlew build \
    -x test \
    -x checkstyleMain \
    -x checkstyleTest \
    --no-daemon \
    --parallel \
    --configure-on-demand

FROM docker.io/azul/zulu-openjdk:25.0.5.1-jdk
WORKDIR /app
COPY --from=builder /app/build/libs/*.jar app.jar

ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

HEALTHCHECK CMD curl --fail http://localhost:8443/ping || exit 1

EXPOSE 8443
CMD ["sh", "-c", "exec java -jar app.jar"]
