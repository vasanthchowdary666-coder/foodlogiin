FROM tomcat:10.1-jdk21 AS build

WORKDIR /app
COPY src ./src

RUN mkdir -p /tmp/war/WEB-INF/classes \
    && cp -r src/main/webapp/. /tmp/war/ \
    && find src/main/java -name "*.java" > /tmp/sources.txt \
    && javac --release 21 \
        -cp "/usr/local/tomcat/lib/servlet-api.jar:src/main/webapp/WEB-INF/lib/*" \
        -d /tmp/war/WEB-INF/classes \
        @/tmp/sources.txt \
    && jar -cf /tmp/ROOT.war -C /tmp/war .

FROM tomcat:10.1-jdk21

RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /tmp/ROOT.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080
CMD ["sh", "-c", "sed -i \"s/port=\\\"8080\\\"/port=\\\"${PORT:-8080}\\\"/\" /usr/local/tomcat/conf/server.xml && catalina.sh run"]
