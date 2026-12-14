FROM tomcat:10.1-jdk17-temurin
WORKDIR /usr/local/tomcat
ADD --checksum=sha256:5c8609d2ca341deb8c6f71778974b5ba4995c7d32d7c7c89d9392a3e72c39291 https://maven-central.storage-download.googleapis.com/maven2/org/xerial/sqlite-jdbc/3.49.1.0/sqlite-jdbc-3.49.1.0.jar lib/sqlite-jdbc.jar
COPY web/ webapps/ROOT/
COPY src/ /tmp/java-src/
RUN mkdir -p webapps/ROOT/WEB-INF/classes && javac -encoding UTF-8 -cp 'lib/*' -d webapps/ROOT/WEB-INF/classes /tmp/java-src/*.java
EXPOSE 8080
CMD ["catalina.sh", "run"]
