# ---- 1段目（build）: JDK の入ったイメージで、アプリをビルドする ----
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
# リポジトリの中身をコピーする（.dockerignore に書いたものは除く）
COPY . .
# Maven で jar を作る。テストはここでは走らせない（GitHub 側で走らせる。公開・運用編 第9回）
RUN chmod +x mvnw && ./mvnw -q -DskipTests package
# Unpack the jar and record the classes loaded at startup (uses the built-in H2 database)
# jar を展開し、アプリを一度起動して「起動時に読み込むクラスの一覧」を app.jsa に記録する（CDS）。
# この起動はプロファイルの指定なし＝組み込みの H2 を使うので、本番の DB にはつながない
RUN java -Djarmode=tools -jar target/*.jar extract --destination out
RUN cd out && java -XX:ArchiveClassesAtExit=app.jsa -Dspring.context.exit=onRefresh -jar *.jar

# ---- 2段目（実行用）: JRE だけの小さいイメージに、できあがったものだけを移す ----
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/out/ ./
# SharedArchiveFile: 記録しておいたクラスの一覧を使い、起動を速くする
# TieredStopAtLevel=1: 起動直後の最適化を軽くして、起動を速くする（長く動かしたときの速さは少し落ちる）
# MaxRAMPercentage・UseSerialGC・Xss: 無料プランのメモリ 512MB に収めるための設定
ENV JAVA_TOOL_OPTIONS="-XX:SharedArchiveFile=app.jsa -XX:TieredStopAtLevel=1 -XX:MaxRAMPercentage=60 -XX:+UseSerialGC -Xss512k"
# ポートは環境変数 PORT で受け取る（application.properties の server.port=${PORT:8080}）。Render が PORT を渡す
CMD ["sh", "-c", "exec java -jar *.jar"]
