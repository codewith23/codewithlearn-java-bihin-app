# 備品アプリ（Java実践編 開発編の段階別コード）

備品（プロジェクター・カメラ・工具など）を「誰が・いつまで借りているか」管理する小さな Web アプリです。
Java 21 / Spring Boot 4.1 / Thymeleaf で作ります。開発編の各回の終了状態を git のタグ `j3-01` 〜 `j3-15` で残しています。

## 起動

```
mvnw.cmd spring-boot:run        （Windows）
./mvnw spring-boot:run          （Mac / Linux）
```

ブラウザで http://localhost:8080 を開きます。初回は依存ライブラリのダウンロードで数分かかります。
止めるときは端末で `Ctrl + C`。

## テスト

```
mvnw.cmd test                   （Windows）
./mvnw test                     （Mac / Linux）
```

## 回の切り替え

```
git checkout j3-03      ← 第3回の終了状態（＝第4回の開始状態）
git checkout main       ← 最新
```

自分で手を入れたあとに別の回へ移るときは、先に `git stash` か別ブランチへのコミットで退避してください。

## 公開用のファイル（第1回から同梱）

| ファイル | 役割 |
|---|---|
| `Dockerfile` | Render で動かすための手順書。中身は公開・運用編の第3回で読む |
| `render.yaml` | Render の設定（Blueprint）。公開・運用編の第4回で読む |
| `.env.example` | 本番で必要な環境変数の名前だけ。値は Render の画面で入れる |

秘密情報（パスワード・接続文字列）はこのリポジトリに一切入れません。

---

## 第1回（j3-01）まず世界に出す — ひな形を公開する

### この回で変えた箇所
- `pom.xml`: Web（`spring-boot-starter-webmvc`）・Thymeleaf・Actuator の3つ
- `BihinApplication.java`: 起動クラス
- `HomeController.java`: `GET /` でトップページを返す
- `templates/index.html`: 「備品アプリ」と表示するだけの画面
- `application.properties`: ポートは環境変数 `PORT`（無ければ 8080）、`/actuator/health` を公開

### 確認手順
1. `mvnw.cmd spring-boot:run` で起動
2. http://localhost:8080 に「備品アプリ」と出る
3. http://localhost:8080/actuator/health に `{"status":"UP"}` と出る（Render がこの URL で生存確認する）
4. `mvnw.cmd test` が緑になる（テスト2件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `JAVA_HOME` が無いと言われる | JDK 21 が入っていない／パスが通っていない | 準備編の第2回の手順で JDK を入れ直す |
| `Port 8080 was already in use` | 前回の起動が残っている | 端末で `Ctrl + C`、または `set PORT=8081` で別ポート |
| 画面が真っ白／404 | `templates/index.html` の置き場所が違う | `src/main/resources/templates/` の直下にあるか確認 |
| 動画と自分のコードが違う | AI の出力や手入力のずれ | `git checkout j3-01` でこの回の終了状態に戻せる |
