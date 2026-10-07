FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY . .
RUN chmod +x mvnw && ./mvnw -q -DskipTests package
# Unpack the jar and record the classes loaded at startup (uses the built-in H2 database)
RUN java -Djarmode=tools -jar target/*.jar extract --destination out
RUN cd out && java -XX:ArchiveClassesAtExit=app.jsa -Dspring.context.exit=onRefresh -jar *.jar

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/out/ ./
ENV JAVA_TOOL_OPTIONS="-XX:SharedArchiveFile=app.jsa -XX:TieredStopAtLevel=1 -XX:MaxRAMPercentage=60 -XX:+UseSerialGC -Xss512k"
CMD ["sh", "-c", "exec java -jar *.jar"]
