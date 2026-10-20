# ---- 1段目（build）: JDK の入ったイメージで、アプリをビルドする ----
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
# リポジトリの中身をコピーする（.dockerignore に書いたものは除く）
COPY . .
# Maven で jar を作る。テストはここでは走らせない（GitHub 側で走らせる。公開・運用編 第9回）
RUN chmod +x mvnw && ./mvnw -q -DskipTests package
# jar を展開する（起動を速くするための形。クラスの一覧の記録は2段目で行う）
RUN java -Djarmode=tools -jar target/*.jar extract --destination out

# ---- 2段目（実行用）: JRE だけの小さいイメージに、できあがったものだけを移す ----
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/out/ ./
# アプリを一度起動して「起動時に読み込むクラスの一覧」を app.jsa に記録する（CDS）。
# 記録は、それを使うのと同じ Java（この JRE）で作る。1段目の JDK で作ると、Java の中身が違うので
# 起動時に「Dynamic archive cannot be used: static archive header checksum verification failed.」と出て、記録が使われない
# この起動はプロファイルの指定なし＝組み込みの H2 を使うので、本番の DB にはつながない
RUN java -XX:ArchiveClassesAtExit=app.jsa -Dspring.context.exit=onRefresh -jar *.jar
# SharedArchiveFile: 記録しておいたクラスの一覧を使い、起動を速くする
# TieredStopAtLevel=1: 起動直後の最適化を軽くして、起動を速くする（長く動かしたときの速さは少し落ちる）
# MaxRAMPercentage・UseSerialGC・Xss: 無料プランのメモリ 512MB に収めるための設定
ENV JAVA_TOOL_OPTIONS="-XX:SharedArchiveFile=app.jsa -XX:TieredStopAtLevel=1 -XX:MaxRAMPercentage=60 -XX:+UseSerialGC -Xss512k"
# ポートは環境変数 PORT で受け取る（application.properties の server.port=${PORT:8080}）。Render が PORT を渡す
CMD ["sh", "-c", "exec java -jar *.jar"]
