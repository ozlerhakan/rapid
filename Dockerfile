FROM --platform=$BUILDPLATFORM node:16-alpine AS ui
WORKDIR /react
COPY react/package.json react/yarn.lock ./
RUN yarn install --frozen-lockfile
COPY react/ ./
RUN yarn react-scripts build

FROM --platform=$BUILDPLATFORM maven:3-eclipse-temurin-21-alpine AS build
WORKDIR /rapid
COPY pom.xml ./
COPY src/main src/main
COPY --from=ui /react/build/ src/main/webapp/
RUN --mount=type=cache,target=/root/.m2 mvn -B package -DskipTests \
 && mv target/dependency/jetty-home-* /jetty-home
WORKDIR /rapid/base
RUN java -jar /jetty-home/start.jar --add-modules=http,ee10-deploy,ee10-annotations \
 && cp ../target/rapid.war webapps/ROOT.war

FROM eclipse-temurin:21-jre-alpine
RUN apk upgrade --no-cache && apk del --no-cache gnupg coreutils
COPY --from=build /jetty-home /opt/jetty
COPY --from=build /rapid/base /rapid
WORKDIR /rapid
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/opt/jetty/start.jar"]
