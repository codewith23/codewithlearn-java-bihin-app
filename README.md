# 備品アプリ（「Java実践編：アプリ開発」「Java実践編：公開・運用」の段階別コード）

備品（プロジェクター・カメラ・工具など）を「誰が・いつまで借りているか」管理する小さな Web アプリです。
Java 21 / Spring Boot 4.1 / Thymeleaf で作ります。「アプリ開発」の講座の各回の終了状態を git のタグ `j3-01` 〜 `j3-22`、「公開・運用」の講座を `j4-01` 〜 `j4-11` で残しています。

教材の動画と、タグに切り替えたときの `README.md`・コードの中の説明では、講座を前の名前で呼んでいます。「準備編」は環境構築、「Java 編」は Java基礎編、「開発編」はアプリ開発、「公開・運用編」は公開・運用のことです。回の番号は同じです。

**タグに切り替えたときの `README.md` は、そのタグを作った時点のままです（あとで分かった直しは入っていません）。この README（`main` の最新。切り替えたままなら `git show main:README.md`）と食い違うときは、教材（資料・動画）が正です。**

| タグ | 内容 |
|---|---|
| `j3-01` 〜 `j3-22` | アプリ開発 第1〜22回の終了状態（＝次の回の開始状態） |
| `j3-09a`・`j3-10a`・`j3-12a`・`j3-13a`・`j3-14a`・`j3-16a`・`j3-17a`・`j3-18a`・`j3-19a`・`j3-20a`・`j3-21a`・`j3-22a` | 途中のタグ。教材では、長い回を前編・後編に分けています。前編の終わりが `…a` のタグ（＝後編の開始状態）。後から足したタグなので、見つからないときは `git fetch --tags` |
| `j4-01` 〜 `j4-11` | 公開・運用の各回の終了状態（第6回・第12回はコードを変えない回なので、タグはありません） |
| `j4-11-start` | 公開・運用 第11回の演習用に、**意図的に不具合を入れた版**（直した版が `j4-11`） |
| `final` | 最終回（`j4-11`）の後に見つかった穴（返却期限に過去の日）を塞いだ完成形 |
| `final-2` | 教材の制作で見つかった残りの穴を塞いだ完成形。`final` との違いは、このファイルの「完成形（final-2）」の節 |
| `final-3` | 公開先（Render）で動かして見つかった、登録日時・更新日時の時刻帯のずれを直した完成形。`final-2` との違いは、このファイルの最後の「完成形（final-3）」の節 |
| `final-4` | Dockerfile で、起動を速くするクラスの記録（CDS）が公開先で使われていなかったのを直した完成形。`final-3` との違いは、このファイルの最後の「完成形（final-4）」の節 |

## 起動

```
.\mvnw.cmd spring-boot:run        （Windows）
./mvnw spring-boot:run          （Mac / Linux）
```

Windows は PowerShell でもコマンドプロンプトでも `.\mvnw.cmd <引数>` と打ちます（PowerShell では、先頭の `.\` が無いと「認識されません」になる）。`-D` で始まる引数は `"-Dtest=LoanServiceTest"` のように引用符で囲みます（PowerShell は、囲まないと `.` の所で引数を切ってしまう）。
ブラウザで http://localhost:8080 を開きます。初回は依存ライブラリのダウンロードで数分かかります。
Mac / Linux で `./mvnw: Permission denied` と出るときは、`chmod +x mvnw` を1回実行してください（`j4-08` までのタグは、`mvnw` に実行の許可が付いていません。`j4-09` から付けています）。
止めるときは端末で `Ctrl + C`。

## テスト

```
.\mvnw.cmd test                   （Windows）
./mvnw test                     （Mac / Linux）
```

## 回の切り替え

```
git checkout j3-03      ← 第3回の終了状態（＝第4回の開始状態）
git checkout j3-16a     ← 第16回（前編）の終了状態（＝第16回（後編）の開始状態）
git checkout final-4    ← 完成形
git checkout main       ← 最新
git fetch --tags        ← 途中のタグ（j3-16a など）や final-4 が見つからないとき（先に複製していた場合）
```

自分で手を入れたあとに別の回へ移るときは、先に `git stash` か別ブランチへのコミットで退避してください。
**タグを切り替えたら、起動やテストの前に `.\mvnw.cmd clean`（Mac / Linux は `./mvnw clean`）を実行してください。** 前のタグでビルドした画面のファイルなどが `target` フォルダに残り、そのタグではまだ作っていない画面が開けてしまうことがあります。

### 前編・後編に分けた回と、途中のタグ

教材では、長い回を前編・後編に分けています。前編は「前の回のタグ → `…a`」、後編は「`…a` → その回のタグ」です。件数は、そのタグで `.\mvnw.cmd test`（Mac / Linux は `./mvnw test`）を実行したときのテストの数です。

| 回 | 前編（開始 → 終了） | 後編（開始 → 終了） |
|---|---|---|
| 第9回 | `j3-08` → `j3-09a`（16件） | `j3-09a` → `j3-09`（17件） |
| 第10回 | `j3-09` → `j3-10a`（17件） | `j3-10a` → `j3-10`（17件） |
| 第12回 | `j3-11` → `j3-12a`（18件） | `j3-12a` → `j3-12`（19件） |
| 第13回 | `j3-12` → `j3-13a`（21件） | `j3-13a` → `j3-13`（24件） |
| 第14回 | `j3-13` → `j3-14a`（26件） | `j3-14a` → `j3-14`（28件） |
| 第16回 | `j3-15` → `j3-16a`（51件） | `j3-16a` → `j3-16`（71件） |
| 第17回 | `j3-16` → `j3-17a`（79件） | `j3-17a` → `j3-17`（80件） |
| 第18回 | `j3-17` → `j3-18a`（84件） | `j3-18a` → `j3-18`（92件） |
| 第19回 | `j3-18` → `j3-19a`（95件） | `j3-19a` → `j3-19`（98件） |
| 第20回 | `j3-19` → `j3-20a`（105件） | `j3-20a` → `j3-20`（109件） |
| 第21回 | `j3-20` → `j3-21a`（113件） | `j3-21a` → `j3-21`（115件） |
| 第22回 | `j3-21` → `j3-22a`（119件） | `j3-22a` → `j3-22`（123件） |

- 途中のタグは、前の回のタグから枝分かれさせて作ってあります。**途中のタグに切り替えたときの `README.md` には、その回の節がまだありません**。各回の説明は、`main` のこのファイルで読んでください（切り替えたままで読むなら `git show main:README.md`）
- 各回の節の冒頭に、前編・後編の範囲と、途中のタグの時点でまだ無いものを書いています

タグ `j4-11-start` は、公開・運用 第11回の演習用に**意図的に不具合を入れた版**です（直した版が `j4-11`）。
タグ **`final`** は、最終回（`j4-11`）の後に見つかった穴を塞いだ完成形です。タグ **`final-2`** は、そのあと教材の制作で見つかった残りの穴を塞いだ完成形です。タグ **`final-3`** は、公開先（Render）で実際に動かして見つかった時刻帯のずれを直した完成形、タグ **`final-4`** は、Dockerfile のクラスの記録（CDS）が使われていなかったのを直した完成形です（内容はこのファイルの最後の4つの節。各回のタグと `final`〜`final-3` は動かしていません）。`main` の最新は `final-4` と同じか、それより新しい状態です。各回の開始タグ・終了タグの一覧は `docs/lesson-notes.md` の冒頭にあります。

## 公開用のファイル（第1回から同梱）

| ファイル | 役割 |
|---|---|
| `Dockerfile` | Render で動かすための手順書。中身は公開・運用の第3回で読む |
| `render.yaml` | Render の設定（Blueprint）。公開・運用の第4回で使う（「アプリ開発」の講座の間は使わない）。`DB_HOST`・`DB_NAME`・`DB_USER` は `REPLACE-WITH-YOUR-…` という印になっているので、**自分の Neon の本番ブランチの値に書き換えて push してから**公開する。`DB_PASSWORD` は書かず、Render の画面で入力する |
| `.env.example` | 本番で必要な環境変数の名前だけ。値は Render の画面で入れる |

秘密情報（パスワード・接続文字列）はこのリポジトリに一切入れません。

### 「アプリ開発」の講座（第1〜22回）の間の公開
「アプリ開発」の講座の間は `render.yaml` を使いません。Render の画面で New → Web Service を選び、このリポジトリを Docker で動かします（第1回の手順）。
環境変数を何も設定しなければ既定のプロファイルで起動し、データベースはアプリに組み込みの H2（メモリ内）です。**再起動するとデータは消えます**（無料プランは15分アクセスが無いと停止するので、そのたびに初期の4件に戻ります）。
第17回（ログイン）以降は、Render の Environment に `APP_PASSWORD`（初期の利用者のパスワード）を1つだけ足します（第17回の節を参照）。
`render.yaml`（Blueprint）と Neon を使う本格的な公開は、公開・運用の第4回からです。第1〜15回の節に `render.yaml` や `prod` プロファイルでの公開に触れた箇所があっても、「アプリ開発」の講座の間はこの方式で進めます。

---

## 第1回（j3-01）まず世界に出す — ひな形を公開する

### この回で変えた箇所
- `pom.xml`: Web（`spring-boot-starter-webmvc`）・Thymeleaf・Actuator の3つ
- `BihinApplication.java`: 起動クラス
- `HomeController.java`: `GET /` でトップページを返す
- `templates/index.html`: 「備品アプリ」と表示するだけの画面
- `application.properties`: ポートは環境変数 `PORT`（無ければ 8080）、`/actuator/health` を公開

### 確認手順
1. `.\mvnw.cmd spring-boot:run` で起動
2. http://localhost:8080 に「備品アプリ」と出る
3. http://localhost:8080/actuator/health に `{"groups":["liveness","readiness"],"status":"UP"}` と出る（`status` が `UP` ならよい。Render がこの URL で生存確認する）
4. `.\mvnw.cmd test` が緑になる（テスト2件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `The JAVA_HOME environment variable is not defined correctly, this environment variable is needed to run this program.` | 環境変数 `JAVA_HOME` が、JDK の無いフォルダーを指している | 環境構築の第3回の手順で、`JAVA_HOME` を JDK 21 のフォルダーに直す |
| `Port 8080 was already in use` | 前回の起動が残っている | 端末で `Ctrl + C`。別のポートで起動するなら、先に `$env:PORT="8081"`（PowerShell）／`set PORT=8081`（コマンドプロンプト）／`export PORT=8081`（Mac / Linux） |
| トップが 500 の白いエラーの画面（`Whitelabel Error Page`）になり、端末に `TemplateInputException: Error resolving template [index]` | `templates/index.html` の置き場所が違う | `src/main/resources/templates/` の直下に置く。動かしたあとは `.\mvnw.cmd clean` をしてから起動し直す（`target` に前のファイルが残っていると、直っていなくても開けてしまう） |
| 動画と自分のコードが違う | AI の出力や手入力のずれ | `git checkout j3-01` でこの回の終了状態に戻せる |

---

## 第2回（j3-02）Spring Boot の構造と DI

### この回で変えた箇所
- `ClockConfig.java`: `@Configuration` で `Clock` を Bean にする（テストで「今日」を固定するため）
- `TodayService.java`: `@Service`。`Clock` をコンストラクタで受け取り、今日の日付を返す
- `HomeController.java`: `TodayService` をコンストラクタインジェクションで受け取り、トップに今日の日付を出す
- `templates/index.html`: `th:text="${today}"`

### new しない理由
`HomeController` の中で `new TodayService(new Clock...)` と書くと、Controller が「TodayService の作り方」まで知ることになります。
Spring に任せると、作り方を一か所（`ClockConfig`）に集められ、テストでは別の `Clock` に差し替えられます。
「使う側は、使うものの作り方を知らない」のが DI の目的です。

### 確認手順
1. 起動して http://localhost:8080 に「今日は 2026/10/07 です。」のように今日の日付が出る
2. `.\mvnw.cmd test` が緑（テスト4件。`TodayServiceTest` は Spring を起動しない単体テスト）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `Parameter 0 of constructor ... required a bean of type 'java.time.Clock'` | `ClockConfig` に `@Configuration` か `@Bean` が無い | 注釈を付ける。クラスが `com.example.bihin` 配下にあるか確認 |
| 日付が1日ずれる | PC のタイムゾーン | `Clock.systemDefaultZone()` は PC の時刻帯を使う。本番の時刻帯は公開・運用の第11回で扱う（`j4-11` で、時刻帯を `Asia/Tokyo` に固定した） |

---

## 第3回（j3-03）Controller — URL とメソッドをつなぐ

### この回で変えた箇所
- `Item.java`: 備品（id・名前・管理番号）。まだ DB は無く、ただのクラス
- `ItemController.java`: 固定の4件を持ち、`GET /items`（`@RequestParam` の検索語 `q`）と `GET /items/{id}`（`@PathVariable`）
- `templates/items/list.html`・`templates/items/detail.html`: 一覧と詳細の画面（この回は最小。見た目は第4回）

### 確認手順
1. http://localhost:8080/items に4件出る
2. http://localhost:8080/items?q=カメラ で「デジタルカメラ」だけになる
3. http://localhost:8080/items/1 でプロジェクターの詳細が出る
4. `.\mvnw.cmd test` が緑（テスト7件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `/items/5` で 500 エラー | 無い id を `orElseThrow()` している | この回はそのまま（404 の出し分けは第19回）。id は 1〜4 で試す |
| `TemplateInputException: Error resolving template [items/list]` | テンプレートの置き場所か戻り値の文字列が違う | `templates/items/list.html` と `return "items/list"` を突き合わせる |
| 備品の名前や画面の見出しが、読めない文字になる | ファイルの文字コードが UTF-8 でない | VS Code 右下の文字コードを UTF-8 にして保存し直す |

---

## 第4回（j3-04）Thymeleaf — 画面を作る

### この回で変えた箇所
- `templates/layout.html`: 共通部品（fragment）。`head(title)` と `header`（「備品アプリ」のヘッダーとナビ）
- `templates/index.html`・`items/list.html`・`items/detail.html`: `th:replace="~{layout :: head('…')}"` で共通部品を差し込む。一覧は `th:each` / `th:if` / `th:unless` / `th:href`
- `static/css/app.css`: 最小限の見た目。`static/` 配下は URL `/css/app.css` でそのまま配られる

### 確認手順
1. どの画面にも青いヘッダー「備品アプリ」とナビが出る
2. http://localhost:8080/items?q=存在しない で「該当する備品はありません。」と出る
3. `.\mvnw.cmd test` が緑（テスト8件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| CSS が効かない | パスが `/static/css/app.css` になっている | `th:href="@{/css/app.css}"`（`static` は URL に含めない） |
| 画面が 500 になり、ログに `Cannot resolve fragment. Signature …` | `layout :: head` に渡す引数の数が違う | `th:fragment="head(title)"` と呼び出し側の `head('備品一覧')` を揃える |
| `<header>` の中にもう1つ `<header>` が入る（タグが入れ子になる。見た目はほぼ同じ） | `th:replace` ではなく `th:insert` を使った | `th:replace` は要素ごと置き換える。この教材は `th:replace` で統一 |

---

## 第5回（j3-05）フォームで受け取る

### この回で変えた箇所
- `ItemForm.java`: 画面の入力（名前・管理番号）を受け取るフォームクラス
- `ItemStore.java`: `@Service`。備品をメモリ上の `ArrayList` に持つ（起動時に固定の4件）。`ItemController` の固定リストはこちらへ移動
- `ItemController.java`: `GET /items/new`（空のフォームを渡す）、`POST /items`（`@ModelAttribute` で受け取り → 保存 → `redirect:/items`）。`RedirectAttributes.addFlashAttribute` で「登録しました」を次の画面に1回だけ渡す
- `templates/items/new.html`: `th:object` と `th:field` のフォーム
- `templates/items/list.html`: フラッシュメッセージと「新しい備品を登録する」リンク

### PRG（POST → Redirect → GET）
登録の POST に対して画面を直接返すと、ブラウザの再読み込みで同じ POST がもう一度送られて二重登録になります。
POST の処理が終わったら一覧へリダイレクトし、ブラウザには GET の結果だけを見せます。

### 確認手順
1. http://localhost:8080/items/new で名前と管理番号を入れて登録 → 一覧に戻り「登録しました」が出て、件数が5件になる
2. 一覧で再読み込みしても件数が増えない（PRG の効果）
3. アプリを再起動すると4件に戻る（メモリ上なので消える。DB は第8回）
4. `.\mvnw.cmd test` が緑（テスト9件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `Neither BindingResult nor plain target object for bean name 'form'` | `GET /items/new` で `model.addAttribute("form", …)` を忘れた／`th:object` の名前が違う | Controller の属性名と `th:object="${form}"` を揃える |
| 「登録」を押すと一覧が出るが、登録されていない（アドレスが `/items?name=…&assetCode=…` になる） | `<form>` の `method="post"` が抜けている（GET で送られ、一覧の表示として扱われる） | `method="post"` を付ける |
| 「登録」を押すと 405（ログに `Request method 'POST' is not supported`） | `POST /items` を受けるメソッド（`create`）が無い／`@PostMapping` の書き間違い | `@PostMapping("/items")` の付いた `create` を確認 |
| 登録はされるのに「登録しました」が出ない（アドレスが `/items?message=…` になる） | `addAttribute` を使った（URL のパラメータになり、画面には渡らない） | `addFlashAttribute` にする |

---

## 第6回（j3-06）入力チェック

### この回で変えた箇所
- `pom.xml`: `spring-boot-starter-validation`（とテスト用の `-validation-test`）を追加
- `ItemForm.java`: `@NotBlank` / `@Size(max = 50)` を付け、`message` に日本語の文言
- `ItemController.java`: `@Valid` でチェックし、結果を `BindingResult` で受ける。エラーがあれば登録画面をそのまま返す（リダイレクトしない）
- `templates/items/new.html`: `#fields.hasErrors('name')` と `th:errors` でエラー文言を表示

### サーバーで検査する理由
ブラウザの `required` 属性は、利用者が開発者ツールで外せます。アプリを守るのはサーバー側の検査です（ブラウザ側の検査は「親切」、サーバー側の検査は「守り」）。

### 確認手順
1. 名前を空にして登録 → 登録画面のまま「名前を入力してください」が赤字で出る
2. 名前に51文字入れると「名前は50文字以内です」
3. `.\mvnw.cmd test` が緑（テスト10件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 空でも登録できてしまう | `@Valid` が無い | `@Valid` を付ける |
| コンパイルが通らない（`パッケージjakarta.validationは存在しません`） | `spring-boot-starter-validation` が `pom.xml` に無い | 依存を足す。`pom.xml` を変えたら VS Code で再読み込み |
| `BindingResult` を付けたのに 400 エラー | `BindingResult` の引数がフォームの直後にない | 引数の並びは「`@Valid` フォーム → `BindingResult`」の順。間に他の引数を挟まない |
| エラー文言が「空白は許可されていません」のような既定の文（英語のブラウザでは `must not be blank`） | `message` を書いていない | `@NotBlank(message = "…")` を付ける |

---

## 第7回（j3-07）3層に分ける — Controller・Service・Repository

### この回で変えた箇所
パッケージを役割ごとに分けました。クラスの中身はほぼ同じで、置き場所と呼び出しの向きが変わっています。

| パッケージ | 役割 | クラス |
|---|---|---|
| `web` | 画面と URL のこと | `HomeController`・`ItemController`・`ItemForm` |
| `service` | 業務のルール | `ItemService`・`TodayService` |
| `repository` | 保存と取り出し | `ItemRepository`（インターフェース）・`InMemoryItemRepository`（メモリ実装） |
| `domain` | 業務の「もの」 | `Item` |
| `config` | Spring の設定 | `ClockConfig` |

- `ItemStore` は廃止。`ItemRepository`（約束）と `InMemoryItemRepository`（実装）に分けた。第8回で実装を DB に差し替える
- `ItemController` は `ItemService` だけを呼ぶ。Controller が Repository を直接触らない
- `ItemServiceTest`: Repository を Mockito の偽物にして、Service だけを試す（DB もメモリ実装も不要）

### 責務の線
- Controller: リクエストを受けて、Service を呼び、画面を返す。業務の判断を書かない
- Service: 業務のルール（「借りられるのは利用可能なときだけ」など）。第15回で本格的に使う
- Repository: 保存と取り出しだけ。ルールを書かない

### 確認手順
1. 画面の動きは第6回と同じ（一覧・検索・詳細・登録・入力チェック）
2. `.\mvnw.cmd test` が緑（テスト13件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `パッケージcom.example.bihin.serviceは存在しません`（英語の環境では `package … does not exist`）など、パッケージに関するコンパイルエラー | ファイルを動かしたのに `package` 行が古い | 各ファイルの1行目をフォルダに合わせる。VS Code の「移動」機能を使うと自動で直る |
| `No qualifying bean of type 'ItemRepository'` | `InMemoryItemRepository` に `@Repository` が無い | 注釈を付ける |

---

## 第8回（j3-08）JPA と PostgreSQL につなぐ

### この回で変えた箇所
- `pom.xml`: `spring-boot-starter-data-jpa`、`h2`（ローカル用、runtime）、`postgresql`（本番用、runtime）、テスト用 `-data-jpa-test`
- `domain/Item.java`: `@Entity @Table(name = "items")`。`id`（自動採番）・`name`・`assetCode`（一意）・`createdAt`。JPA 用の引数なしコンストラクタ
- `repository/ItemRepository.java`: `extends JpaRepository<Item, Long>`。`InMemoryItemRepository` は削除（実装クラスは Spring Data が作る）
- `config/DataInitializer.java`: `CommandLineRunner`。起動時にテーブルが空なら固定の4件を入れる
- `application.properties`: `spring.jpa.hibernate.ddl-auto=update`（Entity からテーブルを作る）、`spring.jpa.open-in-view=false`
- `application-prod.properties`: 本番（`prod` プロファイル）の接続先。`DB_HOST` などの環境変数から組み立てる
- `ItemRepositoryTest`: `@DataJpaTest` で保存と検索を試す

### テーブル名について
テーブル名は Entity 名（`Item`）ではなく複数形の `items` を `@Table` で明示しています。DB の中では「備品の集まり」を表すので複数形にする、という慣習に合わせています（以降の `categories`・`users`・`loans` も同じ）。

### プロファイル
| プロファイル | DB | いつ使う |
|---|---|---|
| （指定なし） | H2 のメモリ DB。再起動で消える | ローカルの学習・テスト |
| `prod` | PostgreSQL（Neon）。環境変数で接続先を渡す | Render で公開するとき |

ローカルで Neon の開発ブランチ（`dev`）につなぐ練習は、`.env.example` の項目を環境変数に設定し `SPRING_PROFILES_ACTIVE=prod` で起動します（教材の付録「発展」。パスワードはファイルに書かない）。**手元から Neon につなぐ手順は、制作時に Neon では確かめていません**（手元の PostgreSQL 18 で同じ設定を確かめた範囲）。

### `ddl-auto` の意味と危うさ
`update` は Entity に合わせてテーブルを作り、列を足します。列の削除や型の変更はしません。本番で `create` にすると起動のたびにデータが消えます。本番の扱いは公開・運用の第5回・第10回で扱います。

### 確認手順
1. 起動して http://localhost:8080/items に4件出る（`DataInitializer` が入れた）
2. 登録した備品は再起動すると消える（H2 のメモリ DB だから）
3. 同じ管理番号で2回登録すると 500 エラー（`unique` 制約。画面での扱いは第19回）
4. `.\mvnw.cmd test` が緑（テスト15件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 起動が止まり `Entity 'com.example.bihin.domain.Item' has no identifier` | `@Id` が無い | `id` に `@Id` と `@GeneratedValue(strategy = GenerationType.IDENTITY)` を付ける |
| 起動はするが、一覧が 500 になり端末に `No default constructor for entity` | 引数なしコンストラクタが無い（JPA は DB から読み出すときに使う） | `protected Item() {}` を足す |
| 起動が止まり `Caused by: java.net.UnknownHostException: ${DB_HOST}` | `prod` を指定したのに `DB_HOST` などの環境変数が無い | 手元の練習ならプロファイルの指定をやめる（`Remove-Item Env:SPRING_PROFILES_ACTIVE`）。ローカルではプロファイルを指定しない |
| `relation "items" does not exist`（本番） | `ddl-auto` が `none` になっている | この教材では `update` のまま |

---

## 第9回（j3-09）CRUD を一周する

教材では、第9回を前編と後編に分けています。前編の終わりの状態がタグ `j3-09a` です（後から足したタグなので、見つからないときは `git fetch --tags`）。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-08` → `j3-09a` | 編集（`ItemService.update`・`@Transactional`・`ItemController` の `editForm`・`update`・`edit.html`・詳細のフラッシュと「編集する」） | 16件 |
| 後編 | `j3-09a` → `j3-09` | 削除（`ItemService` と `ItemController` の2つの `delete`・詳細の削除のフォーム） | 17件 |

`j3-09a` の詳細画面には「削除する」のボタンがまだありません。タグ `j3-09a` の README にはこの節が無いので、`git show j3-09:README.md` か、`main` の README で読みます。

### この回で変えた箇所
- `service/ItemService.java`: `@Transactional` をクラスに付け、`update`（取り出した Entity を書き換えるだけで UPDATE される）と `delete` を追加
- `web/ItemController.java`: `GET /items/{id}/edit`（既存の値をフォームに詰める）、`POST /items/{id}`（更新）、`POST /items/{id}/delete`（削除）
- `templates/items/edit.html`: 編集画面（新規とほぼ同じ。1つにまとめるのは第12回）
- `templates/items/detail.html`: 「編集する」リンク、「削除する」ボタン（`confirm` で確認）、フラッシュメッセージ
- `ItemControllerTest`: 編集と削除。テスト内で `ItemRepository` に備品を保存してから操作する

### 一周の URL
| 操作 | URL | メソッド |
|---|---|---|
| 一覧（検索） | `/items?q=` | GET |
| 詳細 | `/items/{id}` | GET |
| 登録画面／登録 | `/items/new` ／ `/items` | GET ／ POST |
| 編集画面／更新 | `/items/{id}/edit` ／ `/items/{id}` | GET ／ POST |
| 削除 | `/items/{id}/delete` | POST |

削除や更新を GET にしない理由: リンクを踏んだだけ・検索エンジンが巡回しただけで実行されてしまうため。変更を伴う操作は POST にします。

### 確認手順
1. 詳細 → 編集する → 名前を変えて更新 → 詳細に「更新しました」
2. 詳細 → 削除する → 確認ダイアログ → 一覧に「削除しました」、件数が減る
3. `.\mvnw.cmd test` が緑（テスト17件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 更新したのに DB が変わらない | `ItemService` に `@Transactional` が無い（変更が DB に流れない） | クラスに `@Transactional` を付ける |
| 削除で 405 | `<form method="post">` ではなく `<a>` で呼んでいる | ボタン付きフォームにする |

---

## 第10回（j3-10）アプリを設計する

この回はコードより設計図が主役です。`docs/design.md` に画面一覧・テーブル・権限・状態遷移・固定値をまとめました。以降の回はこの表に沿って作ります。

教材では、第10回を前編と後編に分けています。前編の終わりの状態がタグ `j3-10a` です（後から足したタグなので、見つからないときは `git fetch --tags`）。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-09` → `j3-10a` | 設計メモ `docs/design.md`（画面一覧・テーブル・権限・状態遷移と業務ルール・固定値）。コードは `j3-09` のまま | 17件 |
| 後編 | `j3-10a` → `j3-10` | `domain/ItemStatus.java`（新規）・`domain/Item.java` の `status`・`note` | 17件 |

`j3-10a` の時点では、`ItemStatus` がまだ無く、`Item` に `status`・`note` もありません。タグ `j3-10a` の README にはこの節が無いので、`git show j3-10:README.md` か、`main` の README で読みます。

### この回で変えた箇所
- `docs/design.md`: 設計メモ（画面・テーブル・権限・状態遷移・固定値）
- `domain/ItemStatus.java`: 備品の状態 `AVAILABLE`／`ON_LOAN`／`RETIRED` と日本語ラベル `label()`
- `domain/Item.java`: `status`（`@Enumerated(EnumType.STRING)`、既定 `AVAILABLE`）と `note`（備考）の列を追加。画面にはまだ出さない（第11・12回）

### `@Enumerated(EnumType.STRING)` にする理由
既定の `ORDINAL` は enum の並び順（0, 1, 2）で保存します。あとで enum の順番を変えると DB の意味がずれるので、名前の文字列で保存します。

### 確認手順
1. `docs/design.md` を読み、自分の言葉で状態遷移図を描いてみる（記述演習）
2. 起動して `/items` が今までどおり動く（`ddl-auto=update` が `status`・`note` 列を足す）
3. `.\mvnw.cmd test` が緑（テスト17件。この回はテストを足していない）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 起動時のログに `NULL not allowed for column "STATUS"` の警告が出て（起動は止まらない）、そのあと `/items` が 500 | H2 ではなく永続 DB に、状態の列が無かったころの行が残っている | ローカルは H2 のメモリ DB なので再起動で消える。Neon の開発ブランチなら `items` を空にしてから起動 |

---

## 第11回（j3-11）一覧と詳細を仕上げる

### この回で変えた箇所
- `templates/items/detail.html`: 状態（日本語ラベル・バッジ）、備考（無ければ「（なし）」）、登録日時。「貸出履歴」の見出し（中身は第15回）
- `templates/items/list.html`: 状態のバッジ列と登録日の列
- `static/css/app.css`: `.badge` と状態ごとの色（`.status-available` など）、詳細の表の見出しの幅（`.props th`）

### 表示の整形
- 日付: `${#temporals.format(item.createdAt, 'yyyy/MM/dd')}`。`java.time` の値は `#temporals` で整形する
- enum: `${item.status.label()}` で日本語に。テンプレートに `AVAILABLE` のような内部の名前を出さない
- 空の備考: `${item.note} ?: '（なし）'`（エルビス演算子。null なら右側）

### 確認手順
1. 詳細に「利用可能」のバッジと登録日時が出る
2. 一覧に状態の列が出る
3. `.\mvnw.cmd test` が緑（テスト18件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 画面が 500 になり、ログに `Attempted to call method format(…) on null context object` | `#temporals` の名前の書き間違い（`#temporal` など） | `#temporals`（複数形）にする |
| 画面が 500 になり、ログに `Method format(…) cannot be found on type org.thymeleaf.expression.Temporals` | `#temporals.format` に `java.time` 以外の型（文字列など）を渡している | 渡す値の型が `LocalDateTime` か確認 |
| バッジの色が付かない | `th:classappend` のクラス名と CSS が一致していない | `status-` + enum 名の小文字（`status-on_loan`）に揃える |

---

## 第12回（j3-12）登録と編集を仕上げる

教材では、第12回を前編と後編に分けています。前編の終わりの状態がタグ `j3-12a` です（後から足したタグなので、見つからないときは `git fetch --tags`）。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-11` → `j3-12a` | フォームの共用（`form.html`）・状態の `select`・備考（`ItemForm`・`ItemController`・`ItemService`） | 18件 |
| 後編 | `j3-12a` → `j3-12` | `Item` の更新日時・`@PrePersist`／`@PreUpdate`・`detail.html` の更新日時の行・`ItemServiceUpdateTest` | 19件 |

`j3-12a` の時点では、`Item` に `updatedAt` がまだ無く、詳細に更新日時の行もありません。タグ `j3-12a` の README にはこの節が無いので、`git show j3-12:README.md` か、`main` の README で読みます。

### この回で変えた箇所
- `templates/items/form.html`: 新規と編集で1つのフォームを共用。`id` が無ければ登録、あれば編集（タイトル・送信先・ボタンの文言を `${id == null}` で切り替え）。`new.html`・`edit.html` は削除
- `web/ItemForm.java`: `status`（`@NotNull`）と `note`（`@Size(max = 500)`）を追加。編集用に `ItemForm(Item)` コンストラクタ
- `web/ItemController.java`: `@ModelAttribute("statuses")` で状態の選択肢を全画面に渡す。`create`／`update` が状態と備考も受け取る
- `domain/Item.java`: `updatedAt` を追加。`@PrePersist` で `createdAt`／`updatedAt`、`@PreUpdate` で `updatedAt` を自動設定（コンストラクタで `now()` していたのをやめた）
- `service/ItemService.java`: `create`／`update` に状態・備考の引数
- `templates/items/detail.html`: 更新日時の行
- `ItemServiceUpdateTest`: 編集で `updatedAt` が進み、`createdAt` は変わらないことを H2 で確認

### `select` と enum
`<select th:field="*{status}">` の `option` に `th:value="${s}"` で enum を渡すと、送信される値は `AVAILABLE` のような名前です。Spring が自動で `ItemStatus` に変換してフォームに入れます。

### 確認手順
1. 登録画面に「状態」の選択肢（利用可能／貸出中／廃棄）と「備考」が出る
2. 編集で状態を「廃棄」にして更新 → 詳細のバッジが灰色の「廃棄」になり、更新日時が進む（画面の日時は分までなので、登録と同じ分のうちに更新すると進んだことが見えない。**1分以上待ってから**更新する）
3. `.\mvnw.cmd test` が緑（テスト19件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 編集画面の `select` に今の状態が選ばれていない | `th:field` ではなく `name` 属性で書いている | `th:field="*{status}"` にすると選択中の `option` に `selected` が付く |
| `Failed to convert ... to ItemStatus` | `option` の `value` に日本語ラベルを入れた | `th:value="${s}"`（enum の名前）、表示は `th:text="${s.label()}"` |
| 更新日時が変わらない（`ItemServiceUpdateTest` が赤） | `@PreUpdate` の印を付け忘れた | `onUpdate()` に `@PreUpdate` を付ける。メソッドは `private` でも動く。`static` を付けると、中の `this.updatedAt` がコンパイルエラー（`staticでない変数 thisをstaticコンテキストから参照することはできません`）になる |
| 後編で、`Item.java` を変える前に `j3-12` のテストを取り込むと、テストのコンパイルで止まる（`getUpdatedAt()` が見つからない） | テストが先に新しいメソッドを使っている | `Item.java` に `updatedAt` を足してから取り込む |

---

## 第13回（j3-13）検索とページ送り

教材の第13回は、前編と後編に分かれています。前編の終わりの状態がタグ `j3-13a`（名前と状態を組み合わせた検索まで。一覧は `List` のまま。テスト21件）、後編の終わりが `j3-13`（`Pageable`・`Page`、並べ替え、ページ送り。テスト24件）です。`j3-13a` は後から足したタグなので、見つからないときは `git fetch --tags` を実行してください。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-12` → `j3-13a` | 名前と状態の検索（`findByNameContainingAndStatus`・`ItemService.search(q, status)`・一覧の状態の `select`） | 21件 |
| 後編 | `j3-13a` → `j3-13` | ページ送りと並べ替え（`Pageable`・`Page`・列見出しのリンク・「前へ／次へ」） | 24件 |

**後編（`j3-13a` → `j3-13`）は、アプリを起動する前に `git checkout j3-13 -- src/test` でテストを取り込みます**（前編のテストのままだと、`clean` の後はテストのコンパイルエラーで起動しません）。

### この回で変えた箇所
- `repository/ItemRepository.java`: `Page<Item> findByNameContaining(String q, Pageable pageable)` と `findByNameContainingAndStatus(...)`。`Pageable` を受け取ると LIMIT／OFFSET／ORDER BY が自動で付く
- `service/ItemService.java`: `search(q, status, pageable)`。状態が未指定なら名前だけで絞る（派生クエリを2本用意して Service で選ぶ）
- `web/ItemController.java`: `@RequestParam(required = false) ItemStatus status`（`required = false` で任意にする。付けないと必須になる）と `@PageableDefault(size = 10, sort = "id") Pageable`。URL の `page`／`size`／`sort` を Spring が `Pageable` に変換する
- `templates/items/list.html`: 状態の `select`、列見出しの並べ替えリンク（`sort=name,asc` など）、「前へ／次へ」と「n / m ページ（全 k 件）」
- `ItemRepositoryTest`: 11件入れて2ページ目に1件残ること、名前と状態の組み合わせ、並べ替え

### URL の例
| URL | 意味 |
|---|---|
| `/items?q=カメラ` | 名前に「カメラ」を含む |
| `/items?status=AVAILABLE` | 利用可能だけ |
| `/items?sort=name,asc` | 名前の昇順 |
| `/items?page=1&size=10` | 2ページ目（`page` は 0 始まり） |

### 確認手順
1. 一覧で状態を「廃棄」にして検索 → 「該当する備品はありません。」
2. 列見出し「名前」をクリック → 名前順に並ぶ
3. 固定値は4件なので画面で2ページ目は見えない。`/items?size=2` で「1 / 2 ページ（全 4 件）」と「次へ」が出る。2ページ目は `/items?size=2&page=1` と打って開く（**「次へ」のリンクは `size` と `sort` を引き継がない**ので、押すと `/items?q=&status=&page=1` に移り「該当する備品はありません。」になる。タグ `j3-13`〜`final` に残っている穴。`final-2` で塞いだ）
4. `.\mvnw.cmd test` が緑（テスト24件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 起動が `No property 'nam' found for type 'Item'` で止まる | 派生クエリのメソッド名の綴り | メソッド名の `findBy` 以降は Entity のフィールド名と一致させる |
| `/items?sort=nam,asc` のように開くと 500（ログは同じ `No property 'nam' found for type 'Item'`） | 並べ替えに、Entity に無いフィールド名を渡した | `name`・`assetCode`・`createdAt` のようにフィールド名で指定する。想定外の名前が 500 になるのは、この回のまま（残っている穴） |
| 何も付けない `/items` を開くと 400。`.\mvnw.cmd test` は `ItemControllerTest` の4件（前編 `j3-13a`。後編 `j3-13` では5件）が `Status expected:<200> but was:<400>` で失敗 | `@RequestParam ItemStatus status` に `required = false` が無い（`status` が必須になる） | `@RequestParam(required = false) ItemStatus status` にする |
| 状態を選んで検索すると 400 | `option` の `value` が enum の名前でない（日本語のラベルなど）。アドレスバーに `status=XYZ` と打っても同じ | `th:value="${s}"` で enum の名前を送る。「すべて」は `value=""` |
| 後編で、起動が `COMPILATION ERROR`（`ItemRepositoryTest.java`）で止まる | テストが前編（`j3-13a`）のまま | `git checkout j3-13 -- src/test` で取り込む |

---

## 第14回（j3-14）関連を持たせる

教材では、第14回を前編と後編に分けています。前編の終わりはタグ `j3-14a`（テスト26件。カテゴリは登録・編集の欄にだけ出る。一覧・詳細・`ItemRepository` は第13回のまま）。後から足したタグなので、見つからないときは `git fetch --tags`。後編（`j3-14a` → `j3-14`）で一覧と詳細に名前を出し、`@Query` と `join fetch` にします（テスト28件）。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-13` → `j3-14a` | カテゴリ（`Category`）・利用者（`AppUser`）・`@ManyToOne`・フォームのカテゴリの `select`・初期データ | 26件 |
| 後編 | `j3-14a` → `j3-14` | 一覧と詳細にカテゴリ名・`@Query`・`join fetch`・`findByIdWithCategory`・`ItemServiceSearchTest` | 28件 |

### この回で変えた箇所
- `domain/Category.java`: カテゴリ（`@Table(name = "categories")`、`name` は一意）
- `domain/AppUser.java`: 利用者（`@Table(name = "users")`、`username` は一意、`displayName`、`role` は `USER`／`ADMIN` の文字列）。パスワードの列は第17回で足す
- `domain/Item.java`: `@ManyToOne(fetch = FetchType.LAZY, optional = false) Category category`。コンストラクタがカテゴリを受け取る
- `repository/ItemRepository.java`: 一覧は `@Query("select i from Item i join fetch i.category ...")`（`countQuery` 付き）、詳細は `findByIdWithCategory`。第13回の派生クエリは `@Query` に置き換えた
- `repository/CategoryRepository.java`・`AppUserRepository.java`
- `service/ItemService.java`: `create`／`update` が `categoryId` を受け取り、`CategoryRepository` で `Category` に変換
- `web/ItemForm.java`: `categoryId`（`@NotNull`）。`web/ItemController.java`: `@ModelAttribute("categories")` で選択肢を渡す
- `templates/items/form.html`: カテゴリの `select`。一覧・詳細にカテゴリ名
- `config/DataInitializer.java`: カテゴリ3件・利用者3件・備品4件（カテゴリ付き）
- `ItemServiceSearchTest`: トランザクションの外でカテゴリ名が読めること（`join fetch` の効果）

### 遅延読み込みと N+1
`fetch = LAZY` は「カテゴリは使うまで読まない」という設定です。一覧で各行の `item.category.name` を出すと、備品10件のカテゴリがすべて違えば10回カテゴリを読みに行きます（1 + N 回の SQL。同じカテゴリは1回で済むので、増えるのはカテゴリの種類の数。初期の4件は3種類なので3回）。
`join fetch` を付けると、一覧の1回の SQL でカテゴリも一緒に読みます。
さらにこのアプリは `spring.jpa.open-in-view=false` なので、画面の描画時にはもう DB につながっていません。読んでいないカテゴリに触ると `LazyInitializationException` になります。「画面で使うものは Repository で一緒に読む」が原則です。

### 確認手順
1. 登録画面にカテゴリの選択肢（映像機器・撮影機材・工具の3つ）が出る。未選択で登録すると「カテゴリを選んでください」。並ぶ順は、手元の H2 では上から 工具・撮影機材・映像機器 だった（選択肢を読む SQL に並べ替えの指定が無いので、順はデータベースが決める）
2. 一覧と詳細にカテゴリ名が出る
3. ログに出る SQL を見る（`application.properties` に `spring.jpa.show-sql=true` を一時的に足す）。一覧で `items` と `categories` を `join` している1本の SQL が出る（その前に、選択肢のための `select … from categories` も1本出る）
4. `.\mvnw.cmd test` が緑（テスト28件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `LazyInitializationException: Could not initialize proxy […] - no session` | 画面で使う関連を `join fetch` していない | 一覧なら `searchByName` の `@Query`、詳細なら `findByIdWithCategory` を使う |
| 起動の終わりに `NULL not allowed for column "CATEGORY_ID"` と出て止まる | カテゴリを渡さずに（`null` で）`Item` を保存した | テストでも `Category` を先に保存して渡す |
| 起動時に `categories` の一意制約違反 | 備品だけ消してカテゴリが残った DB（データが残る DB で、備品を全件削除して起動し直したとき） | ローカルは H2 のメモリ DB なので起きない。永続 DB なら `categories`・`users` も空にする（`final-2` で塞いだ。カテゴリは名前ごとに「無ければ作る」） |

`countQuery` について: `@Query` から `countQuery` を消しても、エラーにはなりません（件数を数える SQL が自動で作られ、ページ送りの表示もテスト28件も同じでした）。配布コードは、数える SQL を自分で決めて見えるようにするために書いています。

---

## 第15回（j3-15）貸出と返却 — 状態の変化

この回がこの教材の中心です。「備品の状態（利用可能 → 貸出中 → 利用可能）を Service で守る」形を作ります。

### この回で変えた箇所
- `domain/Loan.java`: 貸出の記録（`@Table(name = "loans")`）。`item`・`user`（どちらも `@ManyToOne(fetch = LAZY)`）、`loanedAt`、`dueDate`、`returnedAt`（null＝貸出中）。`isReturned()`、`isOverdue(LocalDate today)`
- `repository/LoanRepository.java`: `findByItemIdOrderByLoanedAtDesc`（履歴）、`findByItemIdAndReturnedAtIsNull`（現在の貸出）、`findCurrentWithItemAndUser`（トップ用の `join fetch`）
- `service/ItemNotAvailableException.java`・`LoanAlreadyReturnedException.java`: 業務ルール違反を表す例外
- `service/LoanService.java`: `borrow`・`giveBack`・`defaultDueDate`・`currentLoans`・`historyOf`・`currentLoanOf`。`Clock` をコンストラクタで受け取る（テストで「今日」を固定するため）
- `web/LoanForm.java`: `record`（`userId`・`dueDate`）
- `web/LoanController.java`: `POST /items/{id}/loans`（借りる）と `POST /loans/{id}/return`（返す）。例外は `try / catch` でフラッシュの `error` にして詳細へ戻す
- `web/ItemController.java`: 詳細に現在の貸出・履歴・利用者・既定の返却期限を渡す。`web/HomeController.java`: 貸出中の一覧と延滞件数
- `templates/items/detail.html`: 「現在の貸出」（延滞なら赤いバッジ）、「借りる」フォーム（利用可能のときだけ）、「返却する」ボタン（貸出中のときだけ）、「貸出履歴」の表
- `templates/index.html`: 貸出中の備品の一覧と「延滞 N 件」の注意
- `LoanServiceTest`（7本）と `LoanControllerTest`（4本）

### 借りる処理の順番（動画で説明する形。順番を変えない）
```java
public Loan borrow(Long itemId, Long userId,
        LocalDate dueDate) {
    Item item = items.findById(itemId).orElseThrow();        // 1. 取り出す
    if (item.getStatus() != ItemStatus.AVAILABLE) {           // 2. 状態を確かめる
        throw new ItemNotAvailableException(item);
    }
    item.setStatus(ItemStatus.ON_LOAN);                       // 3. 状態を変える
    AppUser user = users.findById(userId).orElseThrow();
    LocalDate today = LocalDate.now(clock);
    LocalDate due = dueOrDefault(dueDate);                    // 指定が無ければ今日＋7日
    return loans.save(new Loan(item, user, today, due));      // 4. 記録を残す
}
```
「確かめてから変える」が原則です。先に「貸出中」に変えてしまうと、確かめるときにはもう貸出中になっているので、利用可能な備品まで「この備品は貸出中のため借りられません」で止まり、何も借りられなくなります（例外で止まったときの状態の変更は、`@Transactional` が巻き戻します）。

### 設計上の決めごと
- 延滞は状態として持たない。「返却期限が今日より前 かつ 未返却」で毎回計算する（`Loan.isOverdue(today)`）。状態にすると「いつ延滞に切り替えるか」という仕事が増える
- 編集画面から状態を自由に変えられる穴（貸出中 → 利用可能、貸出中 → 廃棄 → 返却で利用可能）は、この回の時点では残っている。第16回（`j3-16`）の最初に塞ぐ
- 状態の変更は `Item.lend()` のようなメソッドを Entity に持たせず、この回は Service が守る。Entity に持たせる案は第21回（トランザクションと同時更新）で扱う
- ログインがまだ無いので、借りる人はフォームの `select` で選ぶ。第17回でログインした本人に置き換える
- 返却の `POST /loans/{id}/return` は hidden の `itemId` を一緒に送り、戻り先の詳細画面を決める

### 確認手順
1. 詳細で「借りる人」に佐藤、返却期限を今日より前の日にして「借りる」→「貸し出しました」。バッジが「貸出中」になり、「現在の貸出」に赤い「延滞」（**この手順が使えるのはタグ `j3-15`〜`j4-11`**。`final` では返却期限に過去の日を指定できないので、延滞の確かめ方は最後の「完成形（final）」の節を参照）
2. トップに「延滞 1 件があります」と貸出中の一覧
3. もう一度借りようとする（別タブで詳細を開いて送信）→「この備品は貸出中のため借りられません」
4. 「返却する」→「返却しました」。バッジが「利用可能」、履歴に返却日
5. 借りた状態で、同じ備品の詳細を2つのタブで開く。片方で「返却する」→ もう片方（古い画面のまま）でも「返却する」→「この貸出はすでに返却されています」
6. 編集で状態を「廃棄」にして「借りる」フォームが消えることを確認
7. `.\mvnw.cmd test` が緑（テスト39件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `LazyInitializationException` が詳細やトップで出る | `Loan` の `user`／`item` を読まずに画面で使った | `@EntityGraph(attributePaths = "user")` か `join fetch` の付いた Repository メソッドを使う |
| 「借りる」を押しても状態が変わらない | `LoanService` に `@Transactional` が無い | クラスに付ける。`item.setStatus` は保存を呼ばなくてもトランザクションの終わりに UPDATE される |
| テストで今日の日付がずれる | `FixedClockConfig` を `@Import` していない | `@Import(FixedClockConfig.class)` を付ける。`@Primary` の `Clock` が優先される |
| 備品を削除すると 500 | 貸出の記録（`loans`）がその備品を参照している | 貸出がある備品は「廃棄」にする。第19回（`j3-19`）で、500 ではなく理由を出して詳細へ戻すようにした |

---

## 第16回（j3-16）予約 — 期間の重なりを扱う

「先の予定を押さえる」予約を足します。この回の中心は、Java基礎編の第14回で書いた**期間の重なり判定**を、DB の検索と業務ルールに使うことです。

教材では、第16回を前編と後編の2回に分けています。`j3-16a` は前編の終わりの状態です（後から足したタグ。見つからないときは `git fetch --tags`）。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-15` → `j3-16a` | 前回の残り（編集画面からの状態変更を守る）・予約のモデル（`Reservation`・`ReservationStatus`・重なりの判定） | 51件 |
| 後編 | `j3-16a` → `j3-16` | 予約の登録と取消・貸出への影響・自分の履歴 | 71件 |

`j3-16a` では、予約は記録の形（`Reservation`）と重なりの判定だけで、予約の画面（`/items/{id}/reservations/new`）と `/my` はまだありません（開くと 404）。

### 前回の残り: 編集画面からの状態変更を守る
第15回の時点では、編集画面の「状態」を自由に変えられました。貸出中の備品を「利用可能」に変えると、返していないのにもう一度借りられ、未返却の貸出が2件になって詳細画面が 500 エラーになります。予約を足す前に、ここを塞ぎます。

- `service/ItemService.java`: `checkStatusChange`。編集で変えてよいのは「利用可能 → 廃棄」だけ。貸出中の備品の状態は変えられない／廃棄済みは戻せない／編集や登録で「貸出中」にはできない（違反は `InvalidStatusChangeException`）
- `service/LoanService.java`: `giveBack` は「貸出中」のときだけ利用可能に戻す（廃棄済みを生き返らせない）
- `web/ItemController.java`: `InvalidStatusChangeException` を受けて、状態の欄のエラーとして編集画面に出す（`result.rejectValue`）
- `ItemStatusChangeTest`（7本）、`ItemControllerTest` に1本

「状態を変えられる入口を1つに絞る」のが要点です。利用可能 ⇄ 貸出中 は `LoanService` の `borrow`／`giveBack` だけ、利用可能 → 廃棄 は編集だけが受け持ちます。

### この回で変えた箇所
- `domain/Reservation.java`・`ReservationStatus.java`: 予約の記録（`@Table(name = "reservations")`）。`item`・`user`・`startDate`・`endDate`・`status`（`ACTIVE` 予約中／`FULFILLED` 貸出済み／`CANCELLED` 取消）・`createdAt`。`overlaps(from, to)`、`isExpired(today)`
- `repository/ReservationRepository.java`: `findActiveOverlapping(itemId, from, to)`（期間が重なる「予約中」の予約）、詳細画面用・自分の履歴用の検索
- `service/ReservationService.java`: `reserve`（日付 → 備品 → 重なり の順に確かめてから保存）・`cancel`・`activeOf`・`reservationsOf`
- `service/ReservationOverlapException.java`・`InvalidReservationException.java`・`ItemReservedException.java`: ルール違反を表す例外
- `service/LoanService.java`: `borrow` に「借りる期間（今日〜返却期限）と重なる予約」の確認を追加。他人の予約なら止め、自分の予約なら借りられて予約は「貸出済み」になる。`loansOf(userId)`
- `web/ReservationController.java`・`ReservationForm.java`: `GET /items/{id}/reservations/new`（予約画面）、`POST /items/{id}/reservations`（予約）、`POST /reservations/{id}/cancel`（取消）
- `web/MyController.java`・`templates/my.html`: `GET /my`（自分の履歴。予約と貸出の一覧）
- `templates/reservations/form.html`: 予約画面。`templates/items/detail.html`: 「予約状況」と「予約する」リンク。`templates/layout.html`: ナビに「自分の履歴」
- `ReservationTest`（4本）・`ReservationServiceTest`（10本）・`ReservationControllerTest`（7本）、`LoanServiceTest` に3本

### 期間の重なり判定
開始日も終了日も「その日を含む」と決めます。2つの期間 A・B が重なるのは、次の2つが両方成り立つときです。

```
A の開始 ≦ B の終了   かつ   B の開始 ≦ A の終了
```

「重ならない場合（A が B より完全に前／完全に後）」を考え、その否定を取ると覚えやすくなります。
同じ条件を2か所に書いています。Java の `Reservation.overlaps`（単体テストで確かめる用）と、JPQL の `r.startDate <= :to and r.endDate >= :from`（DB で絞る用）です。

### 業務ルール（設計メモ `docs/design.md` の 2 と 3）
| ルール | 守っている場所 | 違反したとき |
|---|---|---|
| 同じ備品の「予約中」の予約どうしは期間が重ならない（自分の予約どうしでも） | `ReservationService.reserve` | `ReservationOverlapException`「この期間はすでに予約が入っています」 |
| 借りる期間（今日〜返却期限）が他人の予約と重なるなら借りられない | `LoanService.borrow` | `ItemReservedException`「ほかの人の予約（…〜…）と重なるため借りられません」 |
| 自分の予約と重なるなら借りられ、その予約は「貸出済み」になる | `LoanService.borrow` | — |
| 開始日は今日以降、終了日は開始日以降。廃棄済みの備品は予約できない | `ReservationService.reserve` | `InvalidReservationException` |

### 設計上の決めごと
- 「期間が過ぎた予約」は状態を書き換えず、`Reservation.isExpired(today)` で毎回計算して「（期間終了）」と表示する。延滞を状態として持たないのと同じ理由（いつ切り替えるかという仕事が増える）。過ぎた予約は今日以降の期間と重ならないので、貸出や新しい予約のじゃまにはならない
- 貸出中の備品も、先の期間は予約できる。いまの貸出の返却期限と予約の期間が重なるかどうかは確かめない（早く返ることもあるため）。返っていなければ、予約した人が借りるときに「貸出中」で止まる
- ログインがまだ無いので、予約する人と「自分の履歴」の対象は `select` で選ぶ。第17回でログインした本人に置き換える
- 日付の検査（今日以降か）を Bean Validation の `@FutureOrPresent` ではなく Service に書いたのは、テストで「今日」を固定している `Clock` を使うため

### 確認手順
1. プロジェクターの詳細 →「予約する」→ 予約する人に田中、開始日と終了日を3日後〜5日後にして「予約する」→ 詳細の「予約状況」に出る
2. もう一度「予約する」→ 佐藤で、5日後〜8日後 →「この期間はすでに予約が入っています」（5日後が重なる）。6日後〜8日後なら予約できる
3. 詳細の「借りる」で、借りる人を佐藤、返却期限を既定（7日後）のまま「借りる」→「ほかの人の予約（…）と重なるため借りられません」
4. 返却期限を2日後にして「借りる」→ 借りられる（予約の前日までに返す）
5. 「返却する」のあと、借りる人を田中、返却期限を5日後にして「借りる」→ 借りられ、「予約状況」から田中の予約が消える。ナビの「自分の履歴」で田中を選ぶと、その予約が「貸出済み」
6. 「自分の履歴」で佐藤を選び、予約を「取り消す」→ 状態が「取消」
7. 何かを借りた状態で「編集する」→ 状態を「利用可能」にして更新 → 編集画面のまま「貸出中の備品の状態は、編集では変えられません（返却すると利用可能に戻ります）」
8. `.\mvnw.cmd test` が緑（テスト71件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 同じ日が重なっているのに予約できてしまう（3日後〜5日後の予約があるのに、5日後〜8日後が通る） | 検索の JPQL の比較を `>=`／`<=` ではなく `>`／`<` と書いた（「終了日を含まない」つもりで書いた） | 両端を含むなら `開始 <= 相手の終了 かつ 相手の開始 <= 終了`。`r.endDate >= :from` を `>` にすると、`ReservationServiceTest` と `ReservationControllerTest` の1本ずつが赤になる |
| 起動が止まり、ログに `Could not resolve root entity 'reservations'`／`Could not resolve attribute 'start_date' of '…Reservation'` | JPQL をテーブル名・列名で書いた | `Reservation`・`startDate` のように、Entity 名・フィールド名（Java 側の名前）で書く |
| 日付を入れたのに「開始日と終了日を入力してください」と出る | `input` の `name` が record の名前と違う（値が `null` のまま届く） | `name="startDate"`・`name="endDate"` と record の名前を揃える（`@DateTimeFormat(iso = ISO.DATE)` は、外しても `yyyy-MM-dd` の日付を受け取れた） |
| 編集で名前だけ変えたいのに「状態は変えられません」と出る | 状態の `select` を今の状態から動かしてしまった | 状態はそのままにして更新する（貸出中なら「貸出中」のまま） |
| 自分の予約があるのに借りられない | `borrow` に渡した `userId` と予約の `userId` が違う | 「借りる人」の `select` で予約した本人を選ぶ |
| 永続 DB で起動時に `reservations` の作成に失敗する | 古い定義のテーブルが残っている | ローカルは H2 なので再起動。Neon の開発ブランチなら `reservations` を消してから起動（`ddl-auto=update` が作り直す） |

---

## 第17回（j3-17）ログイン

「だれが操作しているか」をアプリが知るようにします。借りる人・予約する人を `select` で選ぶのをやめ、ログインした本人に置き換えます。

教材は前編・後編に分かれています。前編の終わりが `j3-17a` で、ログイン・ログアウトまでが入り、借りる人はまだ画面で選びます。タグの一覧に無ければ `git fetch --tags`。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-16` → `j3-17a` | ログインそのもの（`SecurityConfig`・`LoginUserDetailsService`・ハッシュ・`APP_PASSWORD`・ログイン画面・ログアウト） | 79件 |
| 後編 | `j3-17a` → `j3-17` | 本人にする（`Principal`。借りる人・予約する人の `select` をやめる）・CSRF | 80件 |

### この回で変えた箇所
- `pom.xml`: `spring-boot-starter-security`（とテスト用の `-security-test`）
- `config/SecurityConfig.java`: `SecurityFilterChain`（ログイン画面・CSS・`/actuator/health` 以外はログインが必要、ログイン画面は `/login`、ログアウト後は `/login?logout`）と `PasswordEncoder`（BCrypt）
- `service/LoginUserDetailsService.java`: `UserDetailsService` の実装。利用者名で `users` を探し、ハッシュと権限を Spring Security に渡す
- `domain/AppUser.java`: `passwordHash` 列（`password_hash`）。`repository/AppUserRepository.java`: `findByUsername`
- `service/AppUserService.java`: `getByUsername`（ログイン中の利用者名 → 利用者の記録）
- `config/DataInitializer.java`: 初期の利用者3人のパスワードを、環境変数 `APP_PASSWORD` から受け取ってハッシュで保存。未設定なら起動のたびにランダムな値を作り、端末に1回だけ表示する
- `application.properties`: `app.initial-password=${APP_PASSWORD:}`。`.env.example` に `APP_PASSWORD`
- `web/LoginController.java`・`templates/login.html`: ログイン画面
- `web/LoanController.java`・`ReservationController.java`・`MyController.java`・`HomeController.java`: 引数の `Principal`（ログイン中の利用者）から本人を決める。`LoanForm`・`ReservationForm` から `userId` を削除
- `templates/items/detail.html`・`reservations/form.html`・`my.html`: 利用者の `select` を削除。`templates/layout.html`: 「ログアウト」ボタン。`templates/index.html`: 「○○ さんとしてログインしています」
- テスト: 画面のテストに `@WithMockUser`（ログイン済みとして実行）と `.with(csrf())`（POST にトークンを付ける）。`LoginTest`（8本）、`LoanControllerTest` に1本

### ログインの流れ
1. ログインしていない人が `/items` を開く → Spring Security が `/login` へ送る
2. 利用者名とパスワードを `POST /login` → Spring Security が `LoginUserDetailsService.loadUserByUsername` を呼ぶ
3. 返ってきたハッシュと、入力されたパスワードを `PasswordEncoder` で照合する。合えばセッションに「この人はログイン済み」と記録
4. 以降のリクエストでは、Controller の引数 `Principal` で利用者名を受け取れる

照合もセッションの管理も Spring Security が行います。自分で書くのは「利用者をどこから探すか」（`UserDetailsService`）と「どの URL を守るか」（`SecurityFilterChain`）だけです。

### パスワードの扱い
- DB に保存するのは BCrypt の**ハッシュ**だけ。ハッシュから元のパスワードは求められない。同じパスワードでも、保存のたびに違うハッシュになる（ソルト）
- 初期のパスワードはコードにも設定ファイルにも書かない。起動時に環境変数 `APP_PASSWORD` で渡す

```
set APP_PASSWORD=自分で決めた値        （Windows のコマンドプロンプト）
$env:APP_PASSWORD="自分で決めた値"     （PowerShell）
export APP_PASSWORD=自分で決めた値     （Mac / Linux）
```

- 設定せずに起動すると、端末に「APP_PASSWORD が未設定のため、初期の利用者のパスワードを自動で作りました: …」と1回だけ出る。その値で `admin`・`sato`・`tanaka` のどれでもログインできる（3人とも同じ値。起動のたびに変わる）
- Render に置いている場合は、サービスの Environment → Add variable で `APP_PASSWORD` を足す（値は画面で入力）。足さなくても起動はするが、パスワードは再起動のたびに変わり、Logs から読むことになる

### CSRF
ログイン中の人に、別のサイトから勝手に POST を送らせる攻撃を防ぐ仕組みです。Spring Security は画面ごとにトークンを発行し、POST にそのトークンが無ければ 403 で止めます。
フォームを `th:action` で書いていれば、hidden の `_csrf` が自動で入ります（ブラウザで「ページのソースを表示」すると見える）。

### 学習用の最小構成で、足りないもの
- 利用者の登録画面・パスワードの変更や再設定が無い（初期の3人だけ。3人が同じ初期パスワード）
- ログインの試行回数の制限が無い
- 権限による出し分けはまだ無い（だれでも備品を編集・削除でき、他人の貸出を返却できる）。第18回で足す。第18回の権限の変更は、相手がログインし直すまで効かない
- `j3-17`〜`j4-04` の版を公開先（Render）に置き、`APP_PASSWORD` を設定しないと、初期パスワード（3人共通）が Logs に出る。**Logs の画面を録画・共有しない**。`APP_PASSWORD` を設定しておく
- ログイン画面へのリダイレクト先が `http://…/login` のような絶対 URL になり、Cookie に `Secure` が付かない（自分の PC で、`X-Forwarded-Proto: https` を付けた要求を送って確認）。Render のように手前で HTTPS を受ける構成では、いったん http の URL へ送られて1往復増える見込み。対策は `server.forward-headers-strategy` で、自分の PC では効くことを確かめた（下の表）。Render 上では、指定なしのままで `Location` が `https://…/login` になり、Cookie に `Secure` が付いた（2026-10-17 に `j3-22` を公開して確認）。だから配布コードには入れていない（`final` にも無い）

| `server.forward-headers-strategy` | `Location` | Cookie の `Secure` |
|---|---|---|
| 指定なし（既定） | `http://…/login` | 付かない |
| `framework` | `https://…/login` | 付かない |
| `native` | `https://…/login` | 付く |

### 確認手順
1. `APP_PASSWORD` を設定して起動（または、設定せずに起動して端末に出た値を控える）
2. http://localhost:8080/items を開く → ログイン画面へ送られる
3. `sato` と違うパスワード →「利用者名かパスワードが違います」
4. `sato` と正しいパスワード → 開こうとしていたページ（手順2のとおりなら備品一覧。アドレスは `/items?continue`）に戻る。トップを開くと「佐藤 さんとしてログインしています」
5. 備品の詳細で「借りる」→ 借りる人の選択が無く、佐藤として貸し出される。「自分の履歴」に出る
6. 「ログアウト」→ ログイン画面に「ログアウトしました」。`tanaka` でログインすると「自分の履歴」は空
7. http://localhost:8080/actuator/health はログインなしで見られる（Render の生存確認用）
8. `.\mvnw.cmd test` が緑（テスト80件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| ログインした後の POST（「借りる」など）がすべて 403。ログイン画面では、403 ではなく、正しいパスワードでもログイン画面に戻る | フォームを `action="..."` で書いた（トークンが入らない） | `th:action="@{...}"` にする |
| テストの POST が 403 | `.with(csrf())` が無い | `post(...).with(csrf())` |
| テストが `/login` へのリダイレクトで失敗 | ログインしていない状態で実行している | クラスかメソッドに `@WithMockUser(username = "sato")` |
| テストが `NoSuchElementException: No value present` のエラーで終わる | `@WithMockUser` の利用者名が `users` に無い（テストの中で起きる。画面では、`users` に無い利用者名ではログインできない） | `admin`・`sato`・`tanaka` のどれかにする |
| 正しいはずのパスワードで入れない | 起動し直してランダムな値が変わった／環境変数を設定した端末と起動した端末が違う | 端末の表示を見直す。`APP_PASSWORD` を設定した同じ端末で起動する |
| CSS が当たらないログイン画面 | `/css/**` を `permitAll` にしていない | `SecurityConfig` の `requestMatchers` を確認 |
| Render で Deploy failed（生存確認に失敗） | `/actuator/health` にログインが必要になっている | `permitAll` に `/actuator/health` を入れる |

---

## 第18回（j3-18）権限

ログイン（認証＝だれか）の次は、権限（認可＝その人に何を許すか）です。3つの層で守ります。

教材では、この回を前編と後編に分けています。前編の終わりの状態がタグ `j3-18a` です（後から足したタグなので、見つからないときは `git fetch --tags`）。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-17` → `j3-18a` | 画面の出し分けと URL の保護（`thymeleaf-extras-springsecurity6`、`SecurityConfig` の管理者だけの URL〔`/admin/**`・備品の登録・編集・削除〕、`layout.html`・`items/list.html`・`items/detail.html` の `sec:authorize` と右上の利用者名、`PermissionTest` の4件） | 84件 |
| 後編 | `j3-18a` → `j3-18` | メソッドの保護（`@EnableMethodSecurity`・`@PreAuthorize`）、返却と取消は本人か管理者、利用者管理（`/admin/users`） | 92件 |

`j3-18a` の時点では、ほかの人の貸出の返却と予約の取消が、だれでもできます。守りは URL の保護の1つだけです（`SecurityConfig` の行を書き漏らすと、利用者の登録・削除が通る）。管理者が `/admin/users` を開くと 404 です（画面は後編）。どれも後編で塞ぎます。

### この回で変えた箇所
- `pom.xml`: `thymeleaf-extras-springsecurity6`（テンプレートで `sec:authorize` を使うためのライブラリ。Spring Boot 4.1.1 でこの名前のまま動くことを確認済み）
- `config/SecurityConfig.java`: URL の保護（`/admin/**` と、備品の登録・編集・削除の URL は `hasRole("ADMIN")`）。`@EnableMethodSecurity`
- `service/ItemService.java`: `create`・`update`・`delete` に `@PreAuthorize("hasRole('ADMIN')")`
- `service/LoanService.java`: `giveBack(loanId, actor)`。借りた本人か管理者でなければ `AccessDeniedException`（→ 403）
- `service/ReservationService.java`: `cancel(reservationId, actor)`。予約した本人か管理者だけ
- `service/AppUserService.java`: `all`・`changeRole`（どちらも `@PreAuthorize`）。自分自身の権限は変えられない（`OwnRoleChangeException`）
- `domain/AppUser.java`: `isAdmin()`・`setRole`
- `web/AdminUserController.java`・`templates/admin/users.html`: 利用者管理（`GET /admin/users`、`POST /admin/users/{id}/role`）
- `templates/layout.html`: ナビの「利用者管理」を `sec:authorize="hasRole('ADMIN')"` で管理者にだけ出す。ログイン中の利用者名（`sec:authentication="name"`）
- `templates/items/list.html`・`detail.html`: 「新しい備品を登録する」「編集する」「削除する」は管理者だけ。「返却する」「取り消す」は本人か管理者だけ（`th:if="${me.admin or …}"`）
- `PermissionTest`（12本）。備品を登録・編集するテストは `@WithMockUser(username = "admin", roles = "ADMIN")` に変更

### 3つの層
| 層 | 書く場所 | 役割 |
|---|---|---|
| 画面の出し分け | テンプレートの `sec:authorize`・`th:if` | 使えないボタンを見せない（親切）。**守りにはならない**（URL を直接たたけば送れる） |
| URL の保護 | `SecurityConfig` の `requestMatchers(...).hasRole(...)` | その URL に来たリクエストを入口で止める |
| メソッドの保護 | Service の `@PreAuthorize`、または Service の中の `if` | URL の書き漏らしがあっても、業務の入口で止める。「本人か管理者」のようにデータを見ないと決まらない条件はここに書く |

`hasRole("ADMIN")` は、内部では `ROLE_ADMIN` という名前の権限を持っているかを見ます。`LoginUserDetailsService` の `.roles(user.getRole())` が `ROLE_` を付けて渡しています。

### 権限の表（設計メモ `docs/design.md` の 4）
| 操作 | 利用者（USER） | 管理者（ADMIN） |
|---|---|---|
| 備品を見る・借りる・予約する | ○ | ○ |
| 返す・予約を取り消す | 自分の分だけ | すべて |
| 備品の登録・編集・削除 | ×（403） | ○ |
| 利用者管理 | ×（403） | ○ |

### 確認手順
1. `sato` でログイン → 一覧に「新しい備品を登録する」が無い。詳細に「編集する」「削除する」が無い。ナビに「利用者管理」が無い
2. アドレスバーに `/items/new` や `/admin/users` を直接入れる → 403（この回の時点では白いエラー画面。第19回で整える）
3. `sato` で何か借りる → ログアウト → `tanaka` でログイン → その備品の詳細に「返却する」が出ない
4. `admin` でログイン → 同じ詳細に「返却する」が出て、返却できる
5. `admin` で「利用者管理」→ 佐藤の行の「管理者にする」→「佐藤 さんの権限を変更しました」。自分（admin）の行にはボタンが無い
6. `sato` でログインし直す →「新しい備品を登録する」が出る（権限の変更は次のログインから有効）。逆に、管理者から利用者に戻された人も、**ログアウトするまでは管理者の操作ができます**（`admin` で佐藤を利用者に戻しても、ログインしたままの佐藤は `/admin/users` を開ける。ログインし直すと 403）
7. `.\mvnw.cmd test` が緑（テスト92件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `sec:authorize` を書いたのに全員に見える | `thymeleaf-extras-springsecurity6` が依存に無い／`xmlns:sec` の書き間違い | `pom.xml` を確認。属性がそのまま HTML に出ていれば、ライブラリが効いていない |
| 起動しない。ログに `ROLE_ADMIN should not start with ROLE_ since ROLE_ is automatically prepended …` | `SecurityConfig` に `hasRole("ROLE_ADMIN")` と書いた（`ROLE_` は自動で付く） | `hasRole("ADMIN")`。テストは `@WithMockUser(roles = "ADMIN")` |
| `@PreAuthorize` が効かない | `@EnableMethodSecurity` が無い | `SecurityConfig` に付ける |
| 備品を登録するテストが `AccessDeniedException` | `@WithMockUser` の既定の権限は `USER` | `roles = "ADMIN"` を付ける |
| 起動しない。ログに `Can't configure requestMatchers after anyRequest` | `anyRequest()` を `requestMatchers` より先に書いた | 狭い条件を上に、`anyRequest()` は最後に |
| 実装の途中で、前回までのテストが赤になる（例: `SecurityConfig` に URL の保護を足した時点で、`ItemControllerTest` の7件が 403 で赤） | 前回までのテストは、利用者の佐藤として登録・編集・削除している。新しいコードの決まりと合わない | この回のタグのテストを取り込む（`git checkout j3-18 -- src/test`）。`clean` の直後は、テストのコンパイルで止まって起動もできないことがある |
| 権限を変えたのに画面が変わらない | ログイン時の権限をセッションが覚えている | ログインし直す |

---

## 第19回（j3-19）エラー画面と例外の扱い

教材では、この回を前編と後編に分けています。前編の終わりの状態がタグ `j3-19a` です（`j3-18` に `templates/error.html`・`web/GlobalExceptionHandler.java`・`ErrorPageTest` の3件を足したもの。後から足したタグなので、見つからないときは `git fetch --tags`）。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-18` → `j3-19a` | 共通のエラーの画面と 404（無い番号の 404、403・500 の画面） | 95件 |
| 後編 | `j3-19a` → `j3-19` | 例外の扱い（管理番号の重複を先に確かめる・貸出や予約の記録がある備品は削除できない） | 98件 |

ここまで「この回はそのまま」としてきた白いエラー画面（Whitelabel Error Page）と 500 を片付けます。考え方は2つです。**利用者が直せる失敗は、理由を添えて元の画面に戻す。直せない失敗は、利用者向けの文言のエラー画面を出し、内部の情報は見せない。**

### この回で変えた箇所
- `templates/error.html`: 共通のエラー画面。`${status}` で 404／403／それ以外の文言を出し分ける。Spring Boot は `templates/error.html` があると、白い画面の代わりにこれを使う
- `web/GlobalExceptionHandler.java`: `@ControllerAdvice`。無い id（`NoSuchElementException`）を 404 にする
- `service/DuplicateAssetCodeException.java`・`ItemInUseException.java`
- `service/ItemService.java`: `create`／`update` で管理番号の重複を先に確かめる。`delete` で貸出・予約の記録があれば止める
- `repository/ItemRepository.java`: `existsByAssetCode`・`existsByAssetCodeAndIdNot`。`LoanRepository`・`ReservationRepository`: `existsByItemId`
- `web/ItemController.java`: 重複は管理番号の欄のエラーとして登録・編集画面に出す。削除できないときは赤いフラッシュで詳細へ戻す
- `ErrorPageTest`（6本）

### 例外の3つの行き先
| 失敗の種類 | 例 | 行き先 |
|---|---|---|
| 利用者が入力を直せば済む | 管理番号の重複、状態の変更、予約の重なり | Controller で `catch` し、理由を付けて元の画面へ（`rejectValue`／フラッシュ） |
| その URL のものが無い | `/items/999`、存在しない URL | 404 のエラー画面（`@ControllerAdvice` と Spring Boot の既定の仕組み） |
| 権限が無い・想定外の不具合 | 利用者が `/admin/users` を開く、プログラムの誤り | 403／500 のエラー画面。原因は画面に出さず、サーバーのログで調べる（公開・運用 第7回・第11回） |

### 見せる文言と、見せない情報
エラー画面に出すのは「何が起きたか」と「次にどうすればよいか」だけです。例外のクラス名・メッセージ・スタックトレース・SQL は出しません（攻撃の手がかりになり、利用者には役に立たない）。Spring Boot は既定でこれらを画面に含めません（`spring.web.error.include-stacktrace=never`・`include-message=never`。Spring Boot 4 の名前。3 系の記事にある `server.error.include-*` は、4.0 で使えなくなった）。

### 確認手順
1. `admin` でログイン → アドレスバーに `/items/999` →「ページが見つかりません」（エラー番号: 404）
2. `/nope`（存在しない URL）→ 同じ 404 の画面
3. `sato` でログイン → `/admin/users` →「この操作はできません」（エラー番号: 403）
4. `admin` で、管理番号 `PJ-001` の備品をもう1つ登録 → 登録画面のまま「管理番号 PJ-001 はすでに使われています」
5. `admin` で、貸出の履歴がある備品を「削除する」→ 詳細に赤いフラッシュ「貸出や予約の記録がある備品は削除できません。…」
6. `.\mvnw.cmd test` が緑（テスト98件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 白いエラー画面のまま | `error.html` の置き場所が `templates/` の直下でない | `src/main/resources/templates/error.html` に置く |
| エラー画面がきちんと出ず、ログに `TemplateProcessingException: Exception evaluating SpringEL expression`（`EL1007E: Property or field 'displayName' cannot be found on null`） | `error.html` が、通常の画面でしか渡されない値（`me` など）を使っている | エラー画面は `status` だけで描けるようにする |
| 「ページが見つかりません」と出るのに、状態コードが 200 | `@ExceptionHandler` に `@ResponseStatus(HttpStatus.NOT_FOUND)` が無い（画面の文は `status` で決まるが、応答の状態コードは決まらない） | `@ResponseStatus` を付ける |
| 無い番号でも、白いエラーの画面のまま | `@ControllerAdvice` のクラスが `com.example.bihin` の外 | `com.example.bihin.web` に置く |
| テストで `/error` が JSON を返す | `Accept: text/html` を付けていない | `.accept(MediaType.TEXT_HTML)` |
| 重複の確認をしているのに、まれに 500 | 2人が同時に同じ管理番号で登録した（確認と保存の間に割り込まれた） | 最後の守りは DB の一意制約。同時の操作は第21回で扱う |

---

## 第20回（j3-20）自動テスト

教材は前編（`j3-19` → `j3-20a`）と後編（`j3-20a` → `j3-20`）に分かれています。`j3-20a` は前編の終わりの状態で、`j3-19` に `LoanServiceUnitTest`・`ItemControllerWebMvcTest` を足したものです（テスト105件。後から足したタグなので、見つからないときは `git fetch --tags`）。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-19` → `j3-20a` | 単体テスト（Mockito）・画面の層（`@WebMvcTest`）・テストでの `@Autowired`・`"-Dtest=…"` | 105件 |
| 後編 | `j3-20a` → `j3-20` | JPA の層（`@DataJpaTest`）・テスト用プロファイル（`application-test.properties`）・`FixedClockConfig` | 109件 |

ここまでのテストは、ほとんどが `@SpringBootTest`（アプリ全体を起動）でした。この回は「どの範囲を起動して確かめるか」を選べるようにします。**アプリのコードは変えていません。テストと、テスト用の設定だけを足しています。**

### この回で変えた箇所
- `src/test/java/.../web/ItemControllerWebMvcTest.java`: `@WebMvcTest(ItemController.class)`。画面の層だけを起動し、Service は `@MockitoBean` の偽物（5本）
- `src/test/java/.../repository/ReservationRepositoryTest.java`: `@DataJpaTest`。JPA の層だけを起動し、重なりの検索（JPQL）を DB で確かめる（4本）
- `src/test/java/.../service/LoanServiceUnitTest.java`: Spring を起動しない単体テスト。Repository は Mockito、時計は固定（2本）
- `src/test/resources/application-test.properties`: テスト用プロファイル `test`。`@ActiveProfiles("test")` を付けたテストの接続先を決める

### 3種類のテスト（Spring Boot 4 での名前）
| 種類 | 注釈（パッケージ） | 起動する範囲 | 向いている確認 | 速さの目安 |
|---|---|---|---|---|
| 単体テスト | 注釈なし（JUnit と Mockito だけ） | 何も起動しない | Service のルール、Entity のメソッド | 0.1秒 |
| 画面の層 | `@WebMvcTest`（`org.springframework.boot.webmvc.test.autoconfigure`） | Controller・テンプレート・Security | URL と画面、入力チェック、権限 | 1〜2秒 |
| JPA の層 | `@DataJpaTest`（`org.springframework.boot.data.jpa.test.autoconfigure`） | Entity・Repository・DB | `@Query`、派生クエリ、制約 | 1秒 |
| 全体 | `@SpringBootTest` | すべて | 層をまたぐ流れ（借りる→返す） | 起動に数秒（設定が同じなら使い回される） |

Service の偽物は `@MockitoBean`（`org.springframework.test.context.bean.override.mockito`）で用意します。Spring Boot 3 系の記事にある `@MockBean` は使いません。
`@WebMvcTest` は `SecurityConfig` を自動では読まないので、`@Import(SecurityConfig.class)` で明示しています（付けないと、権限のテストが本番と違う設定で動く）。

### テスト用プロファイルと接続先
`ReservationRepositoryTest` は `@ActiveProfiles("test")` と `@AutoConfigureTestDatabase(replace = Replace.NONE)` を付け、接続先を `application-test.properties` から取ります。
- 何も設定しなければ、メモリ内の H2（`.\mvnw.cmd test` はこれで通る）
- Neon の `test` ブランチで確かめたいときは、環境変数 `TEST_DB_URL`・`TEST_DB_USER`・`TEST_DB_PASSWORD` を渡してから `.\mvnw.cmd test "-Dtest=ReservationRepositoryTest"`

```
$env:TEST_DB_URL="jdbc:postgresql://<testブランチのホスト名>/<データベース名>?sslmode=require"   （PowerShell）
$env:TEST_DB_USER="<ユーザー名>"
$env:TEST_DB_PASSWORD="<パスワード>"

set TEST_DB_URL=jdbc:postgresql://<testブランチのホスト名>/<データベース名>?sslmode=require    （コマンドプロンプト）

export TEST_DB_URL='jdbc:postgresql://<testブランチのホスト名>/<データベース名>?sslmode=require'   （Mac / Linux）
```
（`TEST_DB_USER`・`TEST_DB_PASSWORD` も同じ形で設定します）

`test` プロファイルは `ddl-auto=create-drop`（テストのたびに作り、終わったら消す）です。**本番や開発のブランチの接続先を `TEST_DB_URL` に入れないでください。テーブルが消えます。**
`@SpringBootTest` のテストは今までどおり組み込みの H2 で動かします（初期データや管理番号が残り続ける DB では、2回目に失敗するテストがあるため）。
Neon の `test` ブランチでの実行は、制作時には確かめていません（未検証）。

### 確認手順
1. `.\mvnw.cmd test` が緑（テスト109件）
2. `.\mvnw.cmd test "-Dtest=LoanServiceUnitTest"` → Spring のロゴが出ずにすぐ終わる
3. `.\mvnw.cmd test "-Dtest=ItemControllerWebMvcTest"` → 起動ログに JPA（Hibernate）の行が出ない
4. `LoanService.borrow` の `if (item.getStatus() != ItemStatus.AVAILABLE)` を `==` に書き換えて `.\mvnw.cmd test` → 赤くなるテストの名前を読み、どのルールが壊れたか分かることを確かめて、元に戻す

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `package org.springframework.boot.test.autoconfigure.web.servlet does not exist` | Spring Boot 3 系の import を写した | 上の表のパッケージにする |
| `@WebMvcTest` で `No qualifying bean of type '…Service'` | Controller が使う Service を `@MockitoBean` にしていない | Controller のコンストラクタ引数をすべて `@MockitoBean` で用意 |
| `@WebMvcTest` の「利用者の登録は403」が `Status expected:<403> but was:<302>` で赤 | `SecurityConfig` を読んでいない（Spring Boot の既定の設定で動き、本番と違う決まりになる） | `@Import(SecurityConfig.class)` |
| 偽物の Service が `null` を返し、テストが `TemplateProcessingException: Exception evaluating SpringEL expression: "page.isEmpty()"` のエラーで終わる | `when(...).thenReturn(...)` を書いていない | その画面が使う戻り値だけ用意する |
| `application-test.properties` の名前や場所が違うのに、テストは通る（出力に `jdbc:h2:mem:bihin-test` が出ない） | 読まれないと、既定の組み込みの H2 で動くため。`@ActiveProfiles("test")` を外しても、同じく通る | 名前（`application-test.properties`）と場所（`src/test/resources`）を確かめる。外の DB で確かめたいときに初めて違いが出る |

---

## 第21回（j3-21）トランザクションと同時更新

「2人が同時に同じ備品を借りようとしたら、片方は失敗して画面にその旨が出る」（設計メモの業務ルール5）を作ります。

教材は前編（`j3-20` → `j3-21a`）と後編（`j3-21a` → `j3-21`）の2本です。`j3-21a` は前編の終わりの状態です（後から足したタグ。古い複製では `git fetch --tags`）。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-20` → `j3-21a` | トランザクションと版番号（`@Version`）。`ConcurrencyTest` は貸出の側の4件 | 113件 |
| 後編 | `j3-21a` → `j3-21` | 負けた側の画面（Controller の `catch`・409 の画面）と予約（`@Lock`） | 115件 |

`j3-21a` の時点では、同時に借りて負けた側は 500 のエラーの画面になり、予約の同時実行には対応していません。前編のテストだけを動かすときは `.\mvnw.cmd test "-Dtest=ConcurrencyTest"`（Mac / Linux は `./mvnw test "-Dtest=ConcurrencyTest"`）。

### なぜ今までのコードでは守れないか
`borrow` は「状態を確かめてから変える」順番で書いてあります。それでも、2人の操作がほぼ同時に来ると次のようになります。

```
佐藤: 備品を読む（利用可能）
田中: 備品を読む（利用可能）      ← 佐藤がまだ確定していないので、利用可能に見える
佐藤: 貸出中にして、貸出を保存 → 確定
田中: 貸出中にして、貸出を保存 → 確定    ← 貸出が2件できてしまう
```

`if` の確認は「読んだ時点」のことしか保証しません。「確かめてから確定するまでの間に、ほかの人が変えていないこと」を保証する仕組みが要ります。

### この回で変えた箇所
- `domain/Item.java`: `@Version private Long version;`（`items.version` 列）。UPDATE のたびに JPA が版番号を1進め、`UPDATE … WHERE id = ? AND version = ?` で「読んだときの版のままか」を確かめる。違っていれば1行も更新されず、`ObjectOptimisticLockingFailureException` になる（楽観ロック）
- `repository/ItemRepository.java`: `findByIdForReservation`（`@Lock(LockModeType.OPTIMISTIC_FORCE_INCREMENT)`）。予約は備品の行を書き換えないので、版番号だけを進めて、同時の予約・貸出とぶつかるようにする
- `service/ReservationService.java`: `reserve` が `findByIdForReservation` で備品を読む
- `web/LoanController.java`・`ReservationController.java`: `ObjectOptimisticLockingFailureException` を受けて「ほかの人が先にこの備品を更新しました。いまの状態を確かめてから、もう一度お試しください」を出す
- `web/GlobalExceptionHandler.java`・`templates/error.html`: ほかの場面の競合は 409 のエラー画面
- `repository/LoanRepository.java`: 「現在の貸出」は `findFirstByItemIdAndReturnedAtIsNullOrderByIdDesc`（万一未返却の貸出が2件あっても、詳細画面が 500 にならない読み方）。`countByItemIdAndReturnedAtIsNull`
- `ConcurrencyTest`（5本）・`ConflictScreenTest`（1本）

### `@Transactional` がしていること
`LoanService` のメソッドは、入るときにトランザクションを始め、正常に抜けるときに確定（コミット）し、例外で抜けるときに巻き戻し（ロールバック）ます。
- `borrow` の途中で例外が出れば、「貸出中にした」変更も無かったことになる（`ConcurrencyTest` の「途中で例外が出たら状態の変更も巻き戻る」）
- 楽観ロックの失敗は**確定のとき**に起きる。だから例外は `borrow` の中ではなく、呼び出した Controller に届く。負けた側の「貸出を保存」も一緒に巻き戻る

### 楽観ロックと悲観ロック
| 方式 | やり方 | 向いている場面 |
|---|---|---|
| 楽観ロック（この回） | 版番号を付け、確定のときに「変わっていないか」を確かめる。ぶつかったら負けた側がやり直す | ぶつかることが少ない（備品を同時に借りることはまれ） |
| 悲観ロック | 読むときに行をロックし、相手を待たせる（`SELECT … FOR UPDATE`） | ぶつかることが多く、やり直しが高くつく |

### 第15回の「Entity に持たせる案」について
第15回では状態の変更を `Service` に書き、「`Item.lend()` のように Entity に持たせる案は第21回で」としました。`item.lend()` の中で「利用可能でなければ例外」を確かめる形にすると、状態を変える入口が1つになり、`setStatus` の呼び忘れ・確かめ忘れが起きにくくなります。ただしそれでも同時更新は防げません（2人とも「利用可能」を読むため）。確認の置き場所（Service か Entity か）と、同時更新の守り（`@Version`）は別の話です。この教材は第15回の形（Service が守る）のまま進めます。

### 確認手順
1. ブラウザのウィンドウを2つ開き（片方はシークレットウィンドウ）、`sato` と `tanaka` でログインして、同じ備品（利用可能）の詳細を両方で開く
2. `sato` の画面で「借りる」→「貸し出しました」
3. `tanaka` の画面は古いまま（「借りる」フォームが残っている）。そのまま「借りる」→「この備品は貸出中のため借りられません」（佐藤の確定後に読むので、こちらは `if` で止まる）
4. 本当に「同時」の場合は手では再現しにくいので、テストで確かめる: `.\mvnw.cmd test "-Dtest=ConcurrencyTest"` → 「十二人が同時に借りても貸出は一件だけ」が緑
5. `Item.java` の `@Version` をコメントにして同じテスト → 赤（貸出が複数できる）。元に戻す
6. `.\mvnw.cmd test` が緑（テスト115件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| データが残る DB（ファイルに保存する H2 で確認。Neon の開発ブランチも同じ見込み）で、`j3-20` までに作った DB のまま起動すると、ログに `Error executing DDL "alter table if exists items add column version bigint not null"`（`VERSION` に null は許されない）。起動はするが、備品の詳細などが 500 | 前からある行があるので、空を許さない列を足せない（`ddl-auto=update` は列を足すだけ） | DB を作り直す（ローカルはファイルを消す。Neon は開発ブランチを作り直す）。列が足されていないので、`update … set version = 0` の SQL では直らない |
| 同時更新のテストが、5件とも赤（`@Version` があっても） | テストクラスに `@Transactional` を付けた（全体が1つのトランザクションになり、「別々の人の操作」にならない） | 付けない。データが残るので、テストごとに違う管理番号を使う |
| `try / catch` を `LoanService.borrow` の中に書いたが捕まらない | 楽観ロックの失敗は、メソッドを抜けて確定するときに起きる | Controller（Service を呼ぶ側）で捕まえる |
| 負けた側に、理由のフラッシュではなく 409 のエラーの画面が出る（`ConflictScreenTest` が `Range for response status value 409 expected:<REDIRECTION>` で赤） | Controller で `ObjectOptimisticLockingFailureException` を捕まえていない（捕まえていない場面は `GlobalExceptionHandler` が 409 の画面にする） | `catch` を足す。500 の画面になるのは、`GlobalExceptionHandler` の 409 の扱いも無いとき |

---

## 第22回（j3-22）REST API と設定の切り替え

教材では第22回を前編（REST API）と後編（設定の切り替えと、開発編のまとめ）に分けています。前編の終わりの状態がタグ `j3-22a` です（`ItemResponse.java`・`ItemApiController.java`・`ItemApiTest.java`・`SecurityConfig.java`。後から足したタグなので、見つからないときは `git fetch --tags`）。

| | 範囲 | 内容 | テスト |
|---|---|---|---|
| 前編 | `j3-21` → `j3-22a` | REST API（`@RestController`・`ItemResponse`・未ログインの `/api/**` は 401） | 119件 |
| 後編 | `j3-22a` → `j3-22` | プロファイル（`dev`・`prod`）・環境変数での上書き・「アプリ開発」の講座の振り返り | 123件 |

「アプリ開発」の講座の最後です。2つのことをします。画面とは別の入口（JSON を返す API）を1つ足すことと、設定を「どの環境でも共通」「開発用」「本番用」に分けることです。

### この回で変えた箇所
- `web/ItemApiController.java`: `@RestController`。`GET /api/items`（`q`・`status` で絞り込み）が備品の一覧を JSON で返す
- `web/ItemResponse.java`: API で返す1件の形（`record`）。`id`・`name`・`assetCode`・`category`・`status`・`statusLabel`
- `config/SecurityConfig.java`: ログインしていないとき、`/api/**` は 401 を返し、画面はログイン画面へ送る
- `application.properties`: 共通の設定だけにし、`spring.profiles.default=dev` を追加
- `application-dev.properties`（新規）: 開発用。`app.dev-banner=true`、`spring.thymeleaf.cache=false`
- `application-prod.properties`: `app.dev-banner=false` を追加
- `templates/layout.html`: `app.dev-banner` が `true` のとき、ヘッダーに黄色い「開発用（データは再起動で消えます）」
- `ItemApiTest`（4本）・`ProfileTest`（3本）、`HomeControllerTest` に1本

### `@Controller` と `@RestController`
| | `@Controller`（画面） | `@RestController`（API） |
|---|---|---|
| 戻り値 | テンプレート名（`"items/list"`） | 返すデータそのもの（`List<ItemResponse>`） |
| 応答 | HTML | JSON（Spring が変換する） |
| 使う人 | ブラウザで見る人 | ほかのプログラム（別のアプリ、スマホアプリ、JavaScript） |

どちらも同じ `ItemService.search` を呼びます。3層に分けてあるので、入口が増えても業務のルールは1か所のままです。
Entity（`Item`）をそのまま返さず `ItemResponse` に詰め替えるのは、外に見せる項目を自分で決めるためです（備考や版番号、あとから足す列が、知らないうちに外へ出ない）。

### プロファイルと設定ファイル
| ファイル | 読まれるとき | 入れるもの |
|---|---|---|
| `application.properties` | いつも | どの環境でも同じ設定 |
| `application-dev.properties` | プロファイルが `dev` のとき（何も指定しないとき） | 開発用の設定。データベースは指定なし＝組み込みの H2 |
| `application-prod.properties` | `SPRING_PROFILES_ACTIVE=prod` のとき | 本番用。接続先は環境変数から組み立てる |

同じ名前の設定が両方にあれば、プロファイル側が勝ちます。さらに**環境変数はファイルより優先**されます。Spring Boot は環境変数の名前を「大文字・`_` 区切り」から設定の名前に読み替えるので、ファイルを書き換えずに上書きできます。

| 設定の名前 | 上書きする環境変数 |
|---|---|
| `server.port` | `SERVER_PORT`（このアプリは `PORT` も読む。`server.port=${PORT:8080}`） |
| `app.dev-banner` | `APP_DEV_BANNER` |
| `spring.profiles.active` | `SPRING_PROFILES_ACTIVE` |

秘密の値（パスワード）は、どのファイルにも書きません。環境変数だけで渡します（公開・運用 第2回で詳しく扱います）。

### 確認手順
1. 起動してログイン → ヘッダーに黄色い「開発用（データは再起動で消えます）」
2. ログインしたブラウザで http://localhost:8080/api/items → JSON の一覧。`?q=カメラ`、`?status=AVAILABLE` で絞れる
3. シークレットウィンドウ（ログインしていない）で同じ URL → 401（ログイン画面へは送られない）
4. 環境変数で上書き: `$env:APP_DEV_BANNER="false"`（PowerShell）／`set APP_DEV_BANNER=false`（コマンドプロンプト）／`export APP_DEV_BANNER=false`（Mac / Linux）を設定して起動し直す → 目印が消える。確かめたら消す（`Remove-Item Env:APP_DEV_BANNER`／`set APP_DEV_BANNER=`／`unset APP_DEV_BANNER`）
5. 同じ形で `SERVER_PORT` を `8081` にして起動 → http://localhost:8081 で開ける。確かめたら消す
6. `.\mvnw.cmd test` が緑（テスト123件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `application-dev.properties` に書いた日本語が画面で文字化けする | `.properties` の**値**は UTF-8 として読まれない（コメントは問題ない） | 値には日本語を書かない。この教材は「出す／出さない」を `true`／`false` で持ち、文言はテンプレートに書いている |
| API の JSON に、備考（`note`）・版番号（`version`）・登録日時など、外に見せるつもりの無い項目まで出る（エラーにはならず 200） | Entity（`Item`）をそのまま返した | `ItemResponse` に詰め替える。外に見せる項目は自分で決める |
| API にログインなしでアクセスすると HTML（ログイン画面）が返る | `exceptionHandling` の設定が無い | `SecurityConfig` の `defaultAuthenticationEntryPointFor` を確認 |
| `prod` で起動したら止まり、ログに `UnknownHostException: ${DB_HOST}` | `DB_HOST` などの環境変数が無い（`${DB_HOST}` が、そのまま接続先の名前になる） | ローカルでは `dev` のまま使う。`prod` は公開・運用 第1回から |
| `application-dev.properties` の `spring.thymeleaf.cache=false` を書いたのに、テンプレートを保存しても画面が変わらない | 端末から `spring-boot:run` で起動しているとき、読まれるのは `target/classes` に写したファイル。`src` を保存しただけでは写されない | 起動し直す |

---

# 公開・運用

ここからは「公開・運用」の講座（タグ `j4-01` 〜）です。第6回と第12回はコードを変えない回なので、タグはありません。
**2026-10-17・20・21 に、Render（無料・シンガポール）と Neon（無料・シンガポール・PostgreSQL 18）で実際に動かして確かめました**（`j3-01`・`j3-22`・`j4-04`・`j4-05`・`j4-09`・`j4-10`・`final`・`final-2`・`final-3`）。確かめた点は各回の節に書き、確かめていない手順には今も「未検証」と書いています。

## 公開・運用 第1回（j4-01）Neon の本番ブランチにつなぐ

「アプリ開発」の講座の間、Render のアプリは組み込みの H2 で動いていました（再起動でデータが消える）。本格的な公開では、データを Neon の本番ブランチ（Neon の既定の名前は `production`。2026-10-17 の画面で確認）に置きます。この回は接続に必要な値をそろえ、`render.yaml` を自分の値に書き換えるところまでです（コミットまで。自分の GitHub への push と Render への適用は第4回）。

### この回で変えた箇所
- `render.yaml`: `DB_HOST`・`DB_NAME`・`DB_USER` を、置き換えが必要と分かる印（`REPLACE-WITH-YOUR-NEON-HOST` など）にした。制作時の接続先は入れない
- `application-prod.properties`: `DB_PARAMS`（`?sslmode=require`）についてのコメント
- `RenderYamlTest`（1本。パスワードを書いていないことの確認）、`ProfileTest` に1本

### 接続文字列を5つに分ける
Neon の画面（Connect）に出る接続文字列は、次の形です。

```
postgresql://<ユーザー名>:<パスワード>@<ホスト名>/<データベース名>?sslmode=require
```

このアプリは、これを分けて環境変数で受け取ります（`application-prod.properties`）。

| 環境変数 | 入れる値 | どこに書くか |
|---|---|---|
| `DB_HOST` | `<ホスト名>`（`ep-…neon.tech`）。**本番ブランチ（`production`）のもの**。ブランチごとに違う。Connect の窓の Connection pooling は既定でオンなので、オフにした表示にし、名前に `-pooler` が**付かない**ほうを使う（Neon の公式ページでは、表の形を変える作業と `pg_dump` には直接の入口を使う。`-pooler` の付いたほうで失敗するかは試していない） | `render.yaml` |
| `DB_PORT` | `5432` | `render.yaml` |
| `DB_NAME` | `<データベース名>` | `render.yaml` |
| `DB_USER` | `<ユーザー名>` | `render.yaml` |
| `DB_PARAMS` | `?sslmode=require` | `render.yaml` |
| `DB_PASSWORD` | `<パスワード>` | **どのファイルにも書かない**。Render の画面で入力（第4回） |

`sslmode=require` は「暗号化した接続でなければつながない」という指定です。Neon は暗号化した接続だけを受け付けます。

### 手順
1. Neon の画面で、アプリ開発 第8回で作ったプロジェクトの Connect を開き、Branch を**本番ブランチ（`production`）**にし、Connection pooling をオフにして、ホスト名・データベース名（既定は `neondb`）・ユーザー名（制作時は `neondb_owner`）を控える。**パスワードは控えない**（第4回で、この窓からコピーして Render の画面に入れる。ファイルに書かない）
2. 接続を確かめる。Neon の画面の SQL Editor（右上でブランチとデータベースを選ぶ）で `select 1;` が返ればよい（`select 1;` の表示は制作時に撮っていない）。`psql` での確かめ（`psql "postgresql://<ユーザー名>@<ホスト名>/<データベース名>?sslmode=require"`。パスワードは聞かれてから入力する）は**未検証**（制作時の PC に `psql` が無い）
3. `render.yaml` の3か所を書き換える

```yaml
      - key: DB_HOST
        value: REPLACE-WITH-YOUR-NEON-HOST     ← 自分のホスト名に
      - key: DB_NAME
        value: REPLACE-WITH-YOUR-DB-NAME       ← 自分のデータベース名に
      - key: DB_USER
        value: REPLACE-WITH-YOUR-DB-USER       ← 自分のユーザー名に
```

4. 確かめる: `grep "value: REPLACE" render.yaml`（PowerShell は `Select-String "value: REPLACE" render.yaml`）で何も出ない（`grep REPLACE-WITH` では2行目のコメントが必ず1行出るので確かめにならない）。`git diff --stat` が `1 file changed, 3 insertions(+), 3 deletions(-)`
5. 書き換えた `render.yaml` をコミットする（教材では作業用のブランチ `work-01`）。**自分の GitHub への push は第4回**（ホスト名・データベース名・ユーザー名は秘密ではない。パスワードが無ければつながらない）

### 3つのブランチの使い分け
| ブランチ | 使う場面 | つなぐもの |
|---|---|---|
| `production`（本番。既定のブランチ） | 公開したアプリ | Render のアプリだけ |
| `dev`（開発） | 自分の PC で `prod` プロファイルを試すとき | 自分の PC |
| `test`（テスト） | `ReservationRepositoryTest` を PostgreSQL で動かすとき（第20回） | 自分の PC のテスト |

`dev`・`test` を作るときは、Auto-delete の既定が After 1 day（翌日に消える）なので **Never** を選ぶ（2026-10-17 の画面で確認）。
無料プランの上限（ブランチ数・容量・計算時間）は変わることがあるので、Neon の公式ページで確かめてください。

### 確認手順
1. `.\mvnw.cmd test` が緑（テスト125件）
2. `ProfileTest` の「prodでは接続先を環境変数から組み立て…」を読み、5つの値から `jdbc:postgresql://…?sslmode=require` が組み立てられることを確かめる
3. （任意）自分の PC から開発ブランチにつなぐ: `DB_HOST` などを**開発ブランチの値**で環境変数に設定し、`SPRING_PROFILES_ACTIVE=prod` で起動 → 起動ログに `HikariPool-1 - Start completed.`。**手元から Neon につなぐことは未検証**（公開先〔Render〕から `?sslmode=require` で本番ブランチにつながることは、2026-10-20 の実機検証で確認済み）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `UnknownHostException: REPLACE-WITH-YOUR-NEON-HOST` | `render.yaml` を書き換えずに公開した（実機検証で確認。一度公開できたサービスでは、失敗しても前の版が動き続けるので気づきにくい） | 手順3〜5 |
| `password authentication failed for user '…'` | パスワードが違う／入れていない／ほかのブランチのパスワード | Neon の画面で、つなぐブランチのパスワードを確かめる |
| `connection is insecure`／SSL に関するエラー（未検証。制作時に起こしていない） | `DB_PARAMS` が無い | `?sslmode=require` |
| 最初の応答に時間がかかる | Neon の無料プランは、接続が切れて約5分で休止し、次の接続で起きる。制作時は Render と Neon の両方が止まった状態から、最初の応答まで約83秒 | 1分半ほど待つ（第6回で扱う） |
| 本番ブランチのテーブルが消えた | `test` プロファイルの接続先（`TEST_DB_URL`）に本番の値を入れた | 入れない。Neon の画面の復元機能を使う（第10回） |

---

## 公開・運用 第2回（j4-02）環境変数と秘密情報

設定のうち「人に知られてはいけない値」をどこに置くかを決めます。答えは1つで、**リポジトリの外**です。

### この回で変えた箇所
- `.env.example`: 環境変数の名前の一覧に整理（コメントは行の先頭、値は空）。`APP_PASSWORD` を含む
- `application.properties`: `spring.config.import=optional:file:.env[.properties]`。自分の PC では、プロジェクト直下の `.env` があれば読む
- `.dockerignore`: `.env` を追加（自分の PC で Docker のイメージを作っても、`.env` が中に入らない）
- `SecretFilesTest`（3本）: `.env.example` に値が無い／`.env` が Git と Docker から除外されている／設定ファイルのパスワードが `${…}` の形

### 設定の3つの置き場所
| 置き場所 | 入れるもの | 例 |
|---|---|---|
| リポジトリの中（`application*.properties`・`render.yaml`） | 秘密でない設定。だれが見てもよいもの | ポート、プロファイル名、DB のホスト名 |
| 公開先の画面（Render の Environment） | 本番の秘密 | `DB_PASSWORD`、`APP_PASSWORD` |
| 自分の PC の `.env`（Git に入れない） | 自分の PC で使う秘密 | 開発ブランチのパスワード、手元用の `APP_PASSWORD` |

### 自分の PC での切り替え
`.env.example` を `.env` という名前でコピーし、`=` の右に値を書きます。

```
APP_PASSWORD=自分で決めた値
```

これで、起動のたびに環境変数を設定しなくても同じパスワードでログインできます。`git status` に `.env` が出ないことを確かめてください（`.gitignore` に入っているので出ません）。
開発ブランチの PostgreSQL につなぐときは、`.env` に `DB_HOST` などを**開発ブランチの値**で書き、`.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=prod"` で起動します（未検証）。
OS の環境変数と `.env` の両方に同じ名前があれば、OS の環境変数が勝ちます。Render には `.env` が無いので、この行は何もしません（`optional:`）。

### 漏らしてしまったら
コミットした秘密は、あとのコミットで消しても**履歴に残ります**。push していれば、読める人全員の手元にもあります。次の順で対処します。
1. **その値を無効にする**（最優先）。Neon の画面でパスワードを作り直す（Reset password）。`APP_PASSWORD` なら値を変えて再起動する
2. 新しい値を、Render の Environment と自分の `.env` に入れ直す
3. アプリが新しい値で動いていることを確かめる
4. どこから漏れたかを確かめ、同じことが起きないようにする（`.gitignore`、`git add .` の前の `git status`）

履歴から消す作業（履歴の書き換え）は、値を無効にしたあとの後始末です。無効にしない限り、消しても安全にはなりません。

### 確認手順
1. `.env` を作って `APP_PASSWORD=…` を書き、環境変数を設定せずに起動 → 端末に「自動で作りました」の行が出ず、書いた値でログインできる
2. `git status` に `.env` が出ない
3. `.\mvnw.cmd test` が緑（テスト128件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `.env` に書いたのに反映されない | ファイル名が `.env.txt` になっている／置き場所がプロジェクトの直下でない／起動した場所（カレントフォルダ）が違う | エクスプローラーで拡張子を表示して確かめる。`pom.xml` と同じフォルダに置き、そこで起動する |
| パスワードの末尾に余計な文字が付く | `APP_PASSWORD=値  # コメント` と書いた | コメントは別の行に。値の後ろの空白も消す |
| `.env` が `git status` に出る | `.gitignore` に `.env` が無い／すでに `git add` してしまった | `.gitignore` を確認。追加済みなら `git rm --cached .env`（push 済みなら「漏らしてしまったら」へ） |
| `SecretFilesTest` が赤 | `.env.example` に値を書いた／設定ファイルにパスワードを直接書いた | 値を消し、環境変数で渡す |

---

## 公開・運用 第3回（j4-03）Dockerfile を読む

アプリ開発 第1回から「中を見ずに使ってきた」`Dockerfile` を読みます。**命令は1つも変えていません。説明のコメントを足しただけです**（動きも、ビルドログに出る段の番号 `[build 1/6]`〜`[build 6/6]` も同じ）。

### この回で変えた箇所
- `Dockerfile`: 各段の説明のコメント

### 2段に分かれている理由（マルチステージビルド）
| 段 | 元になるイメージ | すること | 最後に残るか |
|---|---|---|---|
| 1段目 `build` | `eclipse-temurin:21-jdk`（コンパイラ入り） | ソースをコピー → `mvnw package` で jar → jar を展開 → 一度起動してクラスの一覧を記録 | 残らない |
| 2段目 | `eclipse-temurin:21-jre`（実行に要るものだけ） | 1段目の `out/` だけをコピーして起動 | これが公開される |

ビルドに使った JDK・Maven・ソースコードは、公開されるイメージに入りません。小さく、余計なものが無いイメージになります。

### 起動を速くする2つの工夫
無料プランは15分アクセスが無いと停止し、次のアクセスで起動し直します。起動の速さが、そのまま待ち時間になります。
| 設定 | していること |
|---|---|
| CDS（`-XX:ArchiveClassesAtExit=app.jsa` で記録 → `-XX:SharedArchiveFile=app.jsa` で使う） | 起動時に読み込むクラスを、ビルドのときに一度起動して記録しておき、本番の起動で使い回す |
| `-XX:TieredStopAtLevel=1` | 起動直後の最適化を軽くする。立ち上がりは速くなり、長時間動かしたときの速さは少し落ちる |

制作時の実測（2026-10-07、Render 無料プラン、実機検証用の小さなアプリ）: 工夫なし 108秒 → この2つで 44秒。

**アプリ開発 第1回の `j3-01` から `final-3` までの Dockerfile では、CDS の記録が公開先で使われていません**（命令は `j3-01` から `final-3` まで同じ。`j4-03` で足したのは説明のコメントだけ。2026-10-17 に Render の起動ログ〔`j3-01` を公開したサービス〕で、2026-10-21 に自分の PC の Docker で確認）。記録を1段目の JDK で作り、2段目の JRE で使っているため、Java の中身が違うと判断されて、起動時に `[warning][cds] Dynamic archive cannot be used: static archive header checksum verification failed.` と出ます（起動は止まらず、記録なしで起動する）。直し方は、記録を2段目（使うのと同じ JRE）で作ることです。`final-4` で直しました（README の最後の節）。自分の PC の Docker で CPU を 0.1 個に絞って測ると、`Started BihinApplication` が 49.9秒 → 33.5秒になりました

### `PORT` と待ち受け
Render は「このポートで待ち受けてほしい」という番号を環境変数 `PORT` で渡します。`application.properties` の `server.port=${PORT:8080}` がそれを受け取ります（無ければ 8080）。Spring Boot は既定ですべてのアドレス（`0.0.0.0`）で待ち受けるので、コンテナの外から届きます。

### ビルドのときの起動について
1段目の最後の `RUN` はアプリを一度起動します。このときはプロファイルの指定も環境変数も無いので、`dev`（組み込みの H2）で起動し、本番の DB にはつなぎません。起動の準備が終わったところで止める指定（`-Dspring.context.exit=onRefresh`）なので、初期データの投入（`DataInitializer`）までは進まず、ビルドログに初期パスワードが出ることもありません（制作時に同じ命令で確認）。

### 確認手順
1. `Dockerfile` を上から読み、コメントと命令を対応させる
2. Docker が入っていれば（無くてもよい）: `docker build -t bihin .` → `docker run --rm -e PORT=8080 -e APP_PASSWORD=<自分で決めた値> -p 8080:8080 bihin` → http://localhost:8080 。**制作時は Docker でのビルドを実行していない（未検証）**。同じ命令（jar の展開・クラスの記録・`PORT` だけを渡した起動）を Docker なしで順に実行し、動くことは確かめた。`APP_PASSWORD` を渡さずに起動すると、初期の利用者のパスワードを自動で作り、`APP_PASSWORD が未設定のため、初期の利用者のパスワードを自動で作りました: …` の行がコンテナのログに出る（渡したときは出ない。`APP_PASSWORD` を設定して Docker なしで起動し、出ないことを確かめた）
3. `.\mvnw.cmd test` が緑（テスト128件。この回はテストを足していない）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| ビルドログの `[build 6/6]` で止まる | アプリが `dev` プロファイルで起動できない（設定の誤り、起動時に必ず外部へつなぐ処理を足した） | 自分の PC で、環境変数なしで `.\mvnw.cmd spring-boot:run` が起動するか確かめる |
| `[build 1/6]` で止まる | `FROM` のイメージ名・タグの誤り | `eclipse-temurin:21-jdk` |
| 起動後に Render の生存確認が通らない | `PORT` を読んでいない／`/actuator/health` にログインが必要 | `server.port=${PORT:8080}`、`SecurityConfig` の `permitAll` |
| メモリ不足で再起動を繰り返す | `JAVA_TOOL_OPTIONS` のメモリの設定を消した | 元に戻す |

---

## 公開・運用 第4回（j4-04）GitHub から Render へ

本格的な公開です。「アプリ開発」の講座の間は Render の画面で作った Web Service（H2）でしたが、ここからは `render.yaml`（Blueprint）で、Neon につながるサービスを作ります。**この回はコードを変えていません**（`render.yaml` は第1回で置き換えの印にしたもの）。

### この回で変えた箇所
- なし（README とメモだけ）。`render.yaml` の中身は第1回（`j4-01`）と同じ

### `render.yaml` の読み方
| 行 | 意味 |
|---|---|
| `type: web` | 外から HTTP で呼ばれるサービス |
| `runtime: docker` | リポジトリの `Dockerfile` でビルドする（第3回） |
| `plan: free` | 無料プラン |
| `region: singapore` | 置く場所。Neon のデータベースと近い地域を選ぶ |
| `healthCheckPath: /actuator/health` | ここに応答があれば「起動した」とみなす |
| `SPRING_PROFILES_ACTIVE: prod` | 本番用の設定（`application-prod.properties`）を使う |
| `DB_HOST`・`DB_PORT`・`DB_NAME`・`DB_USER`・`DB_PARAMS` | 接続先。秘密ではないのでファイルに書く（第1回で自分の値に書き換えたもの） |
| `DB_PASSWORD` の `sync: false` | 値はファイルに書かず、Render の画面で入力する |

`APP_PASSWORD`（初期の利用者のパスワード）は `render.yaml` に入れていません。この回（`j4-04`）で公開した時点では、初期の利用者のパスワードは、起動のたびにアプリが自動で作った値で、その値が Logs に出ます（**Logs を録画・共有しない**）。自分で決めたパスワードにするのは第5回で、Render の Environment に `APP_PASSWORD` を手で足します。

生存確認についての注意（未検証）: `/actuator/health` は DB につながるかどうかも含めて答えます。Neon は使わないと休止するので、その間の生存確認が遅れたり失敗したりして、デプロイの失敗や再起動につながる可能性があります。`/actuator/health/liveness`（アプリ自身が動いているかだけを答える）に変える方法は、**この回のタグ（`j4-04`）では使えません**。`j4-04` では、`/actuator/health/liveness` をログインなしで開くと 302（ログイン画面へ）になります（自分の PC で確認）。ログインなしで `{"status":"UP"}` が返るのは、第8回（`j4-08`）で `SecurityConfig` に `/actuator/health/**` を足してからです。Render の公式ページには、ヘルスチェックは 2xx と 3xx の応答を成功と数えるとあるので、302 でも生存確認は通る見込みですが、アプリが動いているかは確かめていないのと同じになります（Render 上では未検証）。この教材の `render.yaml` は、撮影済みの手順に合わせて `/actuator/health` のままにしています。

### 手順
0. 先に、「アプリ開発」の講座の間に使っていた Web Service（H2 で動いていたもの）は、混同しないよう Render の画面で停止（Suspend）か削除する（自分のリポジトリの `main` へ push すると、自動デプロイが有効な「アプリ開発」の講座のサービスにも新しい版が届くため。push での自動デプロイは 2026-10-20 に確認）
1. **`render.yaml` の `REPLACE-WITH-YOUR-…` の3か所を、自分の Neon の本番ブランチの値に書き換えたコミットが、自分の GitHub のリポジトリの `main` に push してあること**を確かめる（書き換えとコミットは第1回の手順3〜5。自分のリポジトリへの置き方と push の手順は教材の第4回の資料）。書き換えずに進めると、起動の段階で失敗する
2. Render の画面で New → Blueprint → 自分のリポジトリを Connect → 読み取り結果を確認
3. `DB_PASSWORD` の入力欄に、Neon の本番ブランチのパスワードを入れる → Deploy Blueprint
4. Build logs を読む。番号の付いた段（`[build 1/6]`〜`[build 6/6]`）が Dockerfile の1段目。`[build 6/6]` まで進めばビルドは終わり、続けてアプリの起動ログ（`Started BihinApplication in … seconds`）が出る
5. 状態が Live になったら、公開 URL の `/actuator/health` を開く。応答は `{"groups":["liveness","readiness"],"status":"UP"}`（2026-10-20 に公開先で確認。`status` が `UP` ならよい）

「アプリ開発」の講座の間の Web Service をそのまま使い続けたい場合は、Blueprint を使わず、その Web Service の Environment に `render.yaml` と同じ7つの環境変数を手で足す方法もあります。この教材は Blueprint で作り直す手順で進めます。

### 自動デプロイ
Blueprint で作ったサービスは、接続したブランチ（`main`）に push があるたびに、ビルドと公開をやり直します。止めたいときはサービスの設定で切り替えます。

### 確認手順（自分の PC）
1. `.\mvnw.cmd test` が緑（テスト128件）
2. `render.yaml` の値に置き換えの印が残っていないこと（自分のリポジトリで）: `findstr /C:"value: REPLACE" render.yaml` が何も出さない（Mac / Linux は `grep "value: REPLACE" render.yaml`）。`REPLACE-WITH` だけで探すと、2行目のコメントにも同じ語があるので、書き換えた後でも必ず1行出る

この版を Render に Blueprint で公開し、Neon につないで起動することは 2026-10-20 に確かめました（`DB_PASSWORD` を空のまま適用すると、その行そのものが作られず、起動は `password authentication failed` で止まる。Environment の Edit → Add variable で足して「Save, rebuild, and deploy」を押すと、そのまま作り直しと公開が始まる。Events の表示は「Manually triggered by you via Dashboard」。起動ログの `Started BihinApplication` は約57秒）。止まった後の最初の応答は 73〜83 秒かかりました（最初の1回は1分半ほど待つ）。

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 起動ログに `UnknownHostException: REPLACE-WITH-YOUR-NEON-HOST`、状態は Deploy failed | `render.yaml` を書き換えていない | 第1回の手順3〜5。push すれば自動デプロイでやり直される |
| 一度は公開できたのに、その後の自動デプロイがすべて Deploy failed（ログは上と同じ `UnknownHostException: REPLACE-WITH-YOUR-NEON-HOST`）。画面の状態は Live のまま | 印のままの `render.yaml`（配布リポジトリの `main` をそのまま取り込んだ、など）を push した。Blueprint の同期で、Environment の `DB_HOST` などが `render.yaml` の値（印）に戻る。失敗したデプロイは公開中の版を置き換えないので、アプリは前の版のまま動き続け、気づきにくい（制作に使った Render のサービスで実際に起きていた。2026-10-17 に確認） | `render.yaml` を自分の値に書き換えて push し直す（第1回の手順3〜5）。push のたびに、サービスの画面で最新のデプロイが Deploy failed になっていないか（状態の表示が Live でも、`Failed` の帯が出ていないか）を見る |
| ビルドは `[build 6/6]` まで進み、そのあと `password authentication failed` → `Exited with status 1` | `DB_PASSWORD` が違う／入力せずに適用した（その場合、変数そのものが作られない。2026-10-20 に確認） | Environment → Edit → Add variable で `DB_PASSWORD` を足し、Save, rebuild, and deploy |
| Build failed | Dockerfile か依存の問題 | Build logs の最後に止まった段（`[build n/6]`）を見る |
| Live だが、自分で決めたパスワードでログインできない | `APP_PASSWORD` を入れていない（初期パスワードは起動のたびに自動で作られる） | 第5回 |

---

## 公開・運用 第5回（j4-05）公開後の確認

公開できたら終わりではなく、「本番で一通り動くこと」を自分で確かめます。そのために、本番の最初の利用者（管理者）を用意します。

### この回で変えた箇所
- `config/DataInitializer.java`: `prod` プロファイルで `APP_PASSWORD` が無いときは、パスワードを自動で作らず、ログにも出さず、利用者に触らない（設定を促す1行だけ出す）。`dev` では今までどおり（ランダムな値を作って1回表示）
- `application.properties`: `ddl-auto` のコメント（`create`／`create-drop` を本番で使わない理由）
- `DataInitializerTest`（3本）、`ProfileTest` に1本

### 初期データ（管理者）の投入手順
初期の利用者3人（`admin`・`sato`・`tanaka`）は、起動時に `DataInitializer` が用意します。パスワードは環境変数 `APP_PASSWORD` の値です。
1. 推測されにくい値を自分で決める（パスワード管理ソフトで作るのがよい）。**チャットやメールに貼らない・画面を録画しながら入力しない**
2. Render のサービス → Environment → Edit → Add variable。Key に `APP_PASSWORD`、Value に決めた値 → Save, rebuild, and deploy
3. 状態が Live になったら、公開 URL を開いて `admin` とその値でログインする
4. 3人とも同じ初期パスワードになる。学習用の割り切りなので、**知らない人に URL を教える前に、使わない利用者でログインされないよう値を自分だけのものにしておく**（このアプリにはパスワードを変える画面が無い。変えるときは `APP_PASSWORD` を変えて再起動する。起動のたびに、3人のパスワードはその値に入れ直される）

| 状況 | 起動時の動き |
|---|---|
| `APP_PASSWORD` あり（本番・開発とも） | 3人を（いなければ作り）その値にそろえる。値はログに出さない |
| `APP_PASSWORD` なし・`dev` | ランダムな値を作ってそろえ、端末に1回だけ表示 |
| `APP_PASSWORD` なし・`prod` | 利用者に触らない。「APP_PASSWORD が設定されていません。…」と出すだけ |

第4回の時点（`j4-04`）のまま本番に置いた場合、初回の起動でランダムな初期パスワードが Render の Logs に1回出ています。この回の版に上げて `APP_PASSWORD` を設定すれば、その値は上書きされて使えなくなります。

### 本番で一周する（チェックリスト）
- [ ] 公開 URL が `https://` で開く（Render が証明書を用意する）
- [ ] ヘッダーに「開発用」の黄色い目印が**出ていない**（`prod` で動いている）
- [ ] `admin` でログインできる。違うパスワードでは入れない
- [ ] 備品一覧に初期の4件がある
- [ ] 借りる → 「自分の履歴」に出る → 返す
- [ ] 予約する → 取り消す
- [ ] ログアウト → `sato` でログイン → 管理者用のリンクが出ない
- [ ] 作り直し（push・環境変数の保存）の後も、備品の登録日時や借りた記録が残っている（データが Neon にある。制作時は作り直し8回の後も初期の4件が同じ登録日時で残った。Manual Deploy の Restart service は押していない）
- [ ] Neon の画面（Tables）に `items`・`users`・`loans`・`reservations`・`categories` がある

Render・Neon で、`APP_PASSWORD` を足して公開し、`admin` と `sato` でログインして上の手順を一周することは、2026-10-21 に `final`・`final-3` で確かめました（https で開く・目印が出ない・4件・借りる「貸し出しました」・返却期限の既定は今日＋7日・自分の履歴・返す「返却しました」・予約・取り消す「予約を取り消しました」・`sato` には「利用者管理」が無く `/admin/users` は 403）。この版 `j4-05` を公開したときは、`APP_PASSWORD` が無いときの Logs の行「APP_PASSWORD が設定されていません。初期の利用者は作成・更新しません。…」（1行）まで確かめました。`APP_PASSWORD` を足して「Save, rebuild, and deploy」を押すと、そのまま作り直しが始まります（Events は「Manually triggered by you via Dashboard」。3回とも同じ）。`j4-05` そのものに値を入れてログインする操作は、Render の上では行っていません（同じ分岐を、手元の `prod` で確かめた）。

### やってはいけないこと: `ddl-auto=create`
| 値 | 起動時にすること | 本番で |
|---|---|---|
| `create`・`create-drop` | 全テーブルを消して作り直す | **使わない。起動するたびにデータが全部消える** |
| `update`（今の設定） | 無いテーブル・無い列を足す。列の削除や型の変更はしない | 学習中は使う。「いつ・何を変えたか」が残らないのが弱点 |
| `validate` | Entity とテーブルが合っているか確かめるだけ。合わなければ起動しない | 第10回でこれに切り替え、変更は Flyway のファイルで管理する |
| `none` | 何もしない | — |

環境変数 `SPRING_JPA_HIBERNATE_DDL_AUTO` でも上書きできてしまうので、Render の Environment にこの名前を足さないこと。

### 確認手順（自分の PC）
1. `.\mvnw.cmd test` が緑（テスト132件）
2. `DataInitializerTest` を読み、3つの状況と上の表を対応させる

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| 本番でだれもログインできない。Logs に「APP_PASSWORD が設定されていません」 | `APP_PASSWORD` を足していない | 手順2 |
| `APP_PASSWORD` を足したのにログインできない | 値の前後に空白が入った／保存後の再デプロイが終わっていない | Environment で値を入れ直す。Live になってから試す |
| 再起動したらデータが消えた | `prod` で動いていない（H2 のまま）／`ddl-auto` が `create` | ヘッダーの目印と、Environment の `SPRING_PROFILES_ACTIVE`・`SPRING_JPA_HIBERNATE_DDL_AUTO` を確かめる |
| 備品が8件ある（初期の4件が2組） | 起こらない想定（備品が1件でもあれば投入しない）。起きたら、空の DB に2つのアプリが同時に起動した可能性 | Neon の画面で重複を消す |

---

## 公開・運用 第7回（j4-07）ログを読む

（第6回「無料枠の制約と付き合う」はコードを変えない回なので、タグはありません。）

本番で何が起きたかを後から知る手がかりはログだけです。「何を残し、何を残さないか」を決めて、業務の出来事をログに書きます。

### この回で変えた箇所
- `service/LoanService.java`: `Logger`。貸出・返却を `INFO`、断った貸出を `WARN` で記録
- `service/ReservationService.java`: 予約・予約取消を `INFO` で記録
- `service/ItemService.java`: 検索を `DEBUG` で記録（開発用）
- `web/LoanController.java`: 同時更新で負けた貸出を `WARN` で記録
- `config/DataInitializer.java`: `System.out.println` を `Logger` に置き換え
- `application.properties`: `logging.level.com.example.bihin=INFO`。`application-dev.properties`: `DEBUG`
- `BusinessLogTest`（3本）

### 書き方
```java
private static final Logger log = LoggerFactory.getLogger(LoanService.class);

log.info("貸出: loanId={} itemId={} assetCode={} userId={} dueDate={}",
        loan.getId(), itemId, item.getAssetCode(), userId, due);
```
`{}` に、後ろの引数が順に入ります。文字列を `+` でつなげずにこう書くと、そのレベルのログを出さない設定のときに、文字列を組み立てる手間もかかりません。
`Logger`（SLF4J）は窓口で、実際に出力しているのは Logback です。どちらも Spring Boot に最初から入っています。

出力はこうなります（日時・レベル・クラス名は Spring Boot が付ける）。
```
2026-10-13T10:15:02.123+09:00  INFO 1234 --- [bihin] [nio-8080-exec-3] c.example.bihin.service.LoanService : 貸出: loanId=5 itemId=1 assetCode=PJ-001 userId=2 dueDate=2026-10-20
```

### レベル
| レベル | 使いどころ | このアプリの例 |
|---|---|---|
| `ERROR` | 処理が失敗し、人が調べる必要がある | 想定外の例外（Spring が自動で出す） |
| `WARN` | 失敗ではないが、気にとめたい | 断った貸出、同時更新の負け、`APP_PASSWORD` の未設定 |
| `INFO` | 業務の出来事 | 貸出、返却、予約、予約取消 |
| `DEBUG` | 開発中に流れを追う | 検索の条件 |

`logging.level.com.example.bihin=INFO` は「このパッケージのログは INFO 以上を出す」という意味です。本番（`prod`）は INFO、開発（`dev`）は DEBUG にしています。環境変数 `LOGGING_LEVEL_COM_EXAMPLE_BIHIN=DEBUG` で、ファイルを変えずに一時的に上げられます。

### 出すもの・出さないもの
| 出す | 出さない |
|---|---|
| 何が起きたか（貸出・返却）、どの記録か（id）、いつ（日時は自動） | **パスワード**（ハッシュも）、接続文字列 |
| 人を表すのは内部の id（`userId=2`） | 氏名・表示名・利用者名・メールアドレスなどの個人情報 |
| 業務上の値（管理番号、返却期限） | フォームの入力をまるごと、セッション ID、CSRF トークン |

ログは、DB より広い範囲の人が見て、長く残り、外部のサービスに送られることもあります。「DB に入っているから出してよい」にはなりません。`userId` から名前を知りたいときは、権限のある人が DB で調べます。
例外として、開発用（`dev`）で `APP_PASSWORD` が無いときだけ、自動で作った初期パスワードを1回出しています。本番（`prod`）ではこの行に到達しません（第5回）。

### Render でログを見る
サービスの Logs を開き、`貸出:` や `WARN` で検索します。無料プランで保持される期間は限られるので、公式ページで確かめてください。日時は `+09:00` のような時刻帯つきで出ます。Render のコンテナの時刻帯は UTC なので、本番のログは `Z`（UTC）で出ます（第11回の題材。第4回の収録で撮った Render の画面で確認済み）。Render 上で確かめた結果（2026-10-21・`final`）: 検索欄に日本語の「貸出」を入れても1行も出ず（「返却」では出た。理由は不明）、`LoanService` で絞ると `貸出:`・`貸出を断りました:`（WARN）・`返却:` の3行が出ました。英字（クラス名や `loanId=`）で絞ってください。Logs 画面の左の列（Render が付ける時刻）は日本時間、アプリの行の中は UTC（`Z`）です。

### 確認手順
1. 起動してログインし、借りて返す → 端末に `貸出: loanId=…` と `返却: loanId=…`
2. 貸出中の備品を、別のウィンドウの古い画面からもう一度借りる → `WARN … 貸出を断りました`
3. 一覧で検索 → `DEBUG … 検索: q=…`（`dev` だから出る）
4. 環境変数 `LOGGING_LEVEL_COM_EXAMPLE_BIHIN` を `WARN` にして起動し直して借りる（`$env:LOGGING_LEVEL_COM_EXAMPLE_BIHIN="WARN"`〔PowerShell〕／`set LOGGING_LEVEL_COM_EXAMPLE_BIHIN=WARN`〔コマンドプロンプト〕／`export LOGGING_LEVEL_COM_EXAMPLE_BIHIN=WARN`〔Mac / Linux〕）→ `貸出:` の行が出なくなる。確かめたら設定を消す
5. `.\mvnw.cmd test` が緑（テスト135件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| `log.info` を書いたのに出ない | レベルの設定が `WARN` 以上 | `logging.level` と、環境変数 `LOGGING_LEVEL_COM_EXAMPLE_BIHIN` を確認 |
| コンパイルエラー `不適合な型: org.slf4j.Loggerをjava.util.logging.Loggerに変換できません` | `Logger` の import が `java.util.logging.Logger` になっている（入力補完で選び間違えやすい） | `org.slf4j.Logger` と `org.slf4j.LoggerFactory` を import する |
| `{}` がそのまま出る | 引数の数が `{}` より少ない | 数を合わせる |
| 端末の日本語が文字化けする（Windows） | 端末の文字コード | 動作には影響しない。`chcp 65001` か、VS Code の端末を使う |
| `BusinessLogTest` の「名前が出ない」が赤 | ログに `user.getDisplayName()` や `principal.getName()` を足した | id に置き換える |

---

## 公開・運用 第8回（j4-08）Actuator で状態を見る

Actuator は、動いているアプリの状態を URL で見せる仕組みです。アプリ開発 第1回から `/actuator/health` だけを使ってきました。見られるものを少し増やし、**だれに見せるか**を決めます。

### この回で変えた箇所
- `application.properties`: 公開する Actuator の URL を `health,info,metrics` に。`health` の内訳は管理者だけ（`show-details=when-authorized`・`roles=ADMIN`）。`info` に出す内容（`info.app.*`）
- `config/SecurityConfig.java`: `/actuator/health`・`/actuator/info` はだれでも、それ以外の `/actuator/**` は管理者だけ
- `ActuatorTest`（7本）

### 3つの URL と公開範囲
| URL | 何が見えるか | だれに見せるか | 理由 |
|---|---|---|---|
| `/actuator/health` | `{"status":"UP"}`（と `groups`） | だれでも | Render が生存確認に使う。ログインできない相手なので、開けておく必要がある |
| `/actuator/health`（管理者でログイン中） | 内訳（`components.db` ＝ DB につながっているか、ディスク 等） | 管理者だけ | 内部の構成が分かる情報は、外に出さない |
| `/actuator/info` | アプリの名前と説明（自分で書いたものだけ） | だれでも | 出してよいと自分で決めた内容しか入れない |
| `/actuator/metrics`・`/actuator/metrics/<名前>` | メモリ、リクエスト数、DB 接続数などの数値 | 管理者だけ | 攻撃の手がかりになりうる |
| それ以外（`/actuator/env` など） | — | 出さない（404） | `exposure.include` に書いたものだけが公開される |

守りは2段です。`exposure.include` で「そもそも公開する URL」を絞り、`SecurityConfig` で「だれが開けるか」を絞ります。

### よく見る metrics
| 名前 | 意味 |
|---|---|
| `jvm.memory.used` | 使っているメモリ（無料プランの上限 512MB と比べる） |
| `http.server.requests` | リクエストの回数と所要時間（`?tag=uri:/items` のように絞れる） |
| `hikaricp.connections.active` | 使用中の DB 接続の数（上限は `application-prod.properties` の 3） |
| `process.uptime` | 起動してからの時間 |

### 確認手順
1. ログインしていないブラウザで http://localhost:8080/actuator/health → `status` が `UP`。内訳（`components`）は無い
2. `admin` でログインして同じ URL → `components` の中に `db` が出る
3. `admin` で http://localhost:8080/actuator/metrics → 名前の一覧。http://localhost:8080/actuator/metrics/jvm.memory.used → 数値
4. `sato` で `/actuator/metrics` → 403 のエラー画面。ログインしていなければログイン画面へ
5. http://localhost:8080/actuator/info → `{"app":{"name":"bihin","description":"…"}}`
6. `.\mvnw.cmd test` が緑（テスト142件）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| Render で Deploy failed（生存確認が通らない） | `/actuator/health` を `permitAll` から外した／`hasRole` の行より下に書いた | `SecurityConfig` の順番。`health` の `permitAll` を `/actuator/**` より上に |
| `/actuator/metrics` が 404 | `exposure.include` に `metrics` が無い | 設定を確認 |
| `info` が空（`{}`） | `management.info.env.enabled=true` が無い | 足す |
| `info` の日本語が文字化けする | `.properties` の値に日本語を書いた | 英字で書く（第22回と同じ理由） |
| 全部の Actuator を公開したくなった（`include=*`） | — | しない。`env`（環境変数の一覧）や `heapdump` には秘密が含まれうる |

---

## 公開・運用 第9回（j4-09）変更を安全に出す流れ

いまは `main` に push すると、そのまま本番に出ます（Render の自動デプロイ）。テストを走らせ忘れた変更も出てしまいます。**「テストが通ったものだけが `main` に入る」**流れを作ります。

### この回で変えた箇所
- `.github/workflows/test.yml`: GitHub Actions のワークフロー。`main` への push と Pull Request のたびに `./mvnw test` を走らせる
- `mvnw`: Git に「実行できるファイル」として記録し直した（中身は同じ）。GitHub Actions の機械（Linux）で `./mvnw` を実行するために必要

### 流れ
```
1. ブランチを作る          git switch -c fix-message
2. 変更してコミット・push   git push -u origin fix-message
3. GitHub で Pull Request を作る
4. GitHub Actions がテストを走らせる（緑のチェック／赤の ×）
5. 緑なら main へマージ
6. Render が main の変更を検知して、自動でデプロイ
```

| しくみ | 役割 |
|---|---|
| ブランチ | 本番（`main`）に触れずに変更を作る場所 |
| Pull Request | 変更の差分を見て、テストの結果を確かめてから取り込む場所 |
| GitHub Actions | push や Pull Request をきっかけに、決めたコマンド（ここでは `./mvnw test`）を GitHub の機械で実行する |
| 自動デプロイ | `main` が変わったら Render がビルドし直す（第4回） |

### 小さく出す
1回の Pull Request は、1つの目的に絞ります。変更が小さければ、差分を読める・テストが落ちたときに原因が絞れる・問題が出たときに戻しやすい、の3つが成り立ちます。

### 問題が出たら戻す
- Render の画面: Deploys の一覧から、前に成功したデプロイを選んで戻す（Rollback）。**コードは戻らない**ので、あとで `main` も直す
- Git: 問題のコミットを打ち消すコミットを作る（`git revert <コミット>`）→ Pull Request → マージ。履歴は書き換えない
- DB の形を変えた変更は、コードを戻すだけでは戻らない（第10回）。**Render のロールバックが戻すのはアプリだけで、DB（Neon）は戻らない**

Render のロールバックは、無料のまま使えることを 2026-10-20 に確かめました: Deploys の一覧の各行の「Rollback」→「Confirm Rollback」→「Rollback to this deploy」。確認の画面に **「Auto-Deploy will be disabled for this service to prevent accidental deploys.」** と出て、戻した後は Settings → Deploy の Auto-Deploy が **Off** になります（Edit → On Commit → Save changes で戻す。戻しただけでは公開し直さない）。**DB は戻りません**（Flyway の履歴と足した列は残る）。

### 使ううえでの注意
- この教材では、GitHub Actions を「自分のリポジトリのテスト」にだけ使う。デプロイは Render の自動デプロイに任せ、ワークフローに秘密（パスワードなど）を渡さない
- GitHub Actions には無料で使える時間の上限がある（公開リポジトリと非公開リポジトリで扱いが違う）。GitHub の公式ページで確かめる
- テストは外部の DB につながない（組み込みの H2）。だから GitHub の機械でもそのまま通る
- 「テストが赤なら `main` にマージできない」ようにするには、GitHub のリポジトリの設定（ブランチの保護）で、このワークフローを必須にする

### 確認手順
1. 自分の GitHub リポジトリに push → Actions のタブに `test` の実行が出て、緑になる
2. ブランチを作り、テストが落ちる変更（例: `LoanService.DEFAULT_LOAN_DAYS` を 7 から 8 に）を push して Pull Request を作る → 赤い × と、失敗したテストの名前がログに出る → 元に戻すコミットを push → 緑
3. 緑になった Pull Request をマージ → Render の Deploys に新しいデプロイが出る（push での自動デプロイは 2026-10-20 に確認。Events の表示は「New commit via Auto-Deploy」。Pull Request のマージからの流れは未検証）
4. `.\mvnw.cmd test` が緑（テスト142件。この回はテストを足していない）

### 想定失敗と復帰
| 症状 | 原因 | 復帰 |
|---|---|---|
| Actions で `./mvnw: Permission denied` | `mvnw` に実行の許可が記録されていない | `git update-index --chmod=+x mvnw` → コミット（このタグでは対応済み） |
| ワークフローの push が拒否される（`refusing to allow … to create or update workflow`） | HTTPS のトークンに `workflow` の権限が無い | トークンの権限を足すか、SSH で push する |
| Actions が動かない | ファイルの置き場所が `.github/workflows/` でない／YAML の字下げ | 場所と字下げ（スペース2つ）を確認 |
| 自分の PC では緑、Actions では赤 | 自分の PC にだけある前提（`.env`、時刻帯、OS の違い）に頼ったテスト | テストの中で前提を固定する（時計は `FixedClockConfig`） |
| テストが赤なのにマージできてしまう | ブランチの保護を設定していない | リポジトリの設定で、`test` を必須のチェックにする |

---

## 公開・運用 第10回（j4-10）Flyway とバックアップ

ここまで、テーブルは `ddl-auto=update`（Entity を見て自動で足す）に任せてきました。便利ですが、「いつ・何を・どう変えたか」が残らず、列の削除や既存データの埋め直しはできません。テーブルの変更を **番号を付けた SQL ファイル**として残し、順番に適用する仕組み（Flyway）に切り替えます。

### この回で変えた箇所
- `pom.xml`: `spring-boot-starter-flyway`、`flyway-database-postgresql`（runtime）、テスト用 `spring-boot-starter-flyway-test`（Spring Boot 4.1.1 でこの名前。Flyway 12.4.0）
- `src/main/resources/db/migration/V1__create_tables.sql`: いまのテーブル5つを SQL に書き起こしたもの
- `src/main/resources/db/migration/V2__add_users_created_at.sql`: 列の追加の例。`users` に `created_at` を足す
- `domain/AppUser.java`: `createdAt`（`@PrePersist` で設定）。`templates/admin/users.html`: 「登録日」の列
- `application.properties`: `spring.jpa.hibernate.ddl-auto=validate`、`spring.flyway.baseline-on-migrate=true`・`baseline-version=1`
- `src/test/resources/application-test.properties`: `ddl-auto=create-drop` をやめた（テストでも Flyway がテーブルを作る）
- `MigrationTest`（2本）

### Flyway のしくみ
- 起動のたびに、`db/migration` の `V<番号>__<説明>.sql` を番号順に見て、まだ適用していないものだけを実行する
- 適用した記録は、DB の中の `flyway_schema_history` テーブルに残る（番号・ファイル名・日時・内容のチェックサム）
- **一度適用したファイルは書き換えない**。直したいときは、次の番号のファイルを足す（書き換えると、チェックサムが合わず起動が止まる）
- `ddl-auto=validate` は、Flyway が作ったテーブルと Entity が合っているかを起動時に確かめる。合わなければ起動しない（本番で気づく前に、自分の PC とテストで気づける）

### 列の追加を本番に出す手順（`created_at` の例）
1. ブランチを作る
2. `V2__add_users_created_at.sql` を書く。すでに行があるテーブルに「空を許さない列」を足すので、3段に分ける（空を許して足す → 既存の行に値を入れる → 空を許さないようにする）
3. Entity に `createdAt` を足す
4. `.\mvnw.cmd test`。SQL と Entity が合っていなければ、`validate` が起動を止めてテストが赤になる
5. Pull Request → Actions が緑 → マージ → Render が自動でデプロイ。起動時に Flyway が V2 を本番の DB に適用する
6. Neon の画面で、`users` に列が増え、`flyway_schema_history` に行が増えたことを確かめる

### すでに動いている本番 DB への入れ方
第9回までの版で動いていた本番の DB には、テーブルはあるが `flyway_schema_history` がありません。そのまま V1 を実行すると「テーブルはすでにある」で失敗します。
`spring.flyway.baseline-on-migrate=true` と `baseline-version=1` は、「テーブルがすでにある DB は、V1 まで適用済みとみなして V2 から始める」という指定です。空の DB（自分の PC の H2、新しく作ったブランチ）では V1 から実行されます。

ここに落とし穴があります。**「V1 まで適用済みとみなす」だけで、本番のテーブルが V1 の SQL と同じ形かどうかは、だれも確かめません。** `ddl-auto=validate` が比べるのは「Entity と、いま実際にあるテーブル」で、V1 の SQL とは比べません。つまり、`ddl-auto=update` が作った本番のテーブルと、V1 から作った DB（自分の PC、新しいブランチ）の形が、黙ってずれたままになりえます。ずれは、あとのマイグレーション（片方でだけ失敗する）や、本番でだけ起きる不具合として現れます。

注意（PostgreSQL と Render で起きる・起きそうな点。2026-10-20 に Neon と Render で確かめたものは、そう書いています）:
- `ddl-auto=update` が PostgreSQL に作ったテーブルには、`status` の列に「決まった値だけを許す」check 制約が付く（2026-10-20 に Neon で確認。`items` と `reservations`。ほかに制約の名前と `items.version` の NOT NULL も V1 と違う）。V1 には書いていないので、本番（制約あり）と V1 から作った DB（制約なし）で形が違う。`ReservationStatus` などに値を足すと、本番でだけ保存に失敗しうる
- Neon へは `-pooler` の付かないホスト名でつなぐ（第1回）
- `baseline-on-migrate=true` は、本番に1回適用できたら設定から外す。付けたままだと、まちがって別の（テーブルのある）DB につないだときにも、黙って「適用済み」にしてしまう
- Render のロールバックは DB を戻さない（2026-10-20 に確認。`j4-10` から `j4-09` へ戻しても、`flyway_schema_history` と `users.created_at` は残り、`j4-09` はそのまま起動した）。**ロールバックすると Auto-Deploy が Off に切り替わる**（確認の画面に「Auto-Deploy will be disabled for this service to prevent accidental deploys.」。Settings → Deploy → Auto-Deploy の Edit → On Commit → Save changes で戻す。戻すまでは `main` に push しても公開先は変わらない）。マイグレーションを含むデプロイを戻すと、「新しい形の DB に、古いアプリ」がつながる。`validate` は列が増えただけなら通るが、列を消す・名前を変える変更では起動しなくなる
- 本番に出す前に、Neon で本番ブランチから新しいブランチを作り（Auto-delete は Never）、そこに自分の PC からつないで起動して確かめる。そのとき `pg_dump --schema-only` の結果を、V1 から作った DB のものと見比べる（**手元から Neon につなぐこと・`pg_dump` は未検証**）
- baseline した DB（本番）では、**V1 を書き換えても起動は止まらない**（V1 は流していないので、検査の値〔チェックサム〕が記録に無い）。書き換えで止まるのは、そこで流した V2 から。V1 を書き換えて `Migration checksum mismatch for migration version 1` で止まるのは、V1 から流した DB（自分の PC・新しいブランチ）だけ（手元の H2 で確認）
- 公開先（Neon）で `j4-09` までに表ができていた DB に `j4-10` を出すと、ログは `Successfully baselined schema with version: 1` → `Migrating schema "public" to version "2 - add users created at"` → `Successfully applied 1 migration`（2026-10-20 に確認）。`flyway_schema_history` は2行（1行目が `<< Flyway Baseline >>`）。すでにいた3人の `created_at` には、V2 を流した時刻が入る

### バックアップと復元
スキーマを変える前に、戻せる状態を作ります。
| 方法 | すること | 向いている場面 |
|---|---|---|
| Neon のブランチ | 本番ブランチの「今」から新しいブランチを作る（Auto-delete の既定は After 1 day なので Never を選ぶ）。データごとコピーされる | 変更の前に取っておく／変更を試す場所にする |
| Neon の復元（過去の時点に戻す） | 画面から、ブランチを過去の時点に戻す。戻せる期間はプランによる | 変更に失敗した直後 |
| `pg_dump` | `pg_dump "postgresql://<ユーザー名>@<ホスト名>/<データベース名>?sslmode=require" > backup.sql`（パスワードは聞かれてから入力）。SQL のファイルとして手元に残す | Neon の外にも控えを持ちたいとき |

`backup.sql` には利用者のデータ（パスワードのハッシュを含む）が入ります。リポジトリに入れない・共有しない。**Neon の復元と `pg_dump` は未検証**（ブランチを作る画面までは 2026-10-17 に確認。無料プランで戻せる期間は、公式ページで確かめてください）。

### 確認手順
1. 起動 → ログに `Migrating schema "PUBLIC" to version "1 - create tables"`、`"2 - add users created at"`、`Successfully applied 2 migrations`（空の DB〔メモリの H2〕のとき。`j4-09` で表を作った DB では、`Successfully baselined schema with version: 1` の後に V2 だけが流れ、`Successfully applied 1 migration`）
2. `admin` で「利用者管理」→「登録日」の列
3. `.\mvnw.cmd test` が緑（テスト144件）
4. `V2__add_users_created_at.sql` の `created_at` を4か所すべて（`where` の中を含む。3か所だけだと V2 そのものが `Column "CREATED_AT" not found` で失敗し、原因が変わる）`created` に書き換えて `.\mvnw.cmd test` → `Schema validation: missing column [created_at] in table [users]` で赤になる。元に戻す

### 想定失敗と復帰
制作時に実際に起こして確かめたものだけを載せています。
| 症状 | 原因 | 復帰 |
|---|---|---|
| 起動・テストが `Schema validation: missing column [created_at] in table [users]` で止まる | SQL と Entity が合っていない（SQL の列名の誤り、SQL を書かずに Entity だけ変えた） | まだどこにも適用していないファイルなら直す。適用済みなら、次の番号のファイルで直す |
| 起動が `Validate failed: Migrations have failed validation`／`Migration checksum mismatch for migration version …` で止まる | 適用済みのファイルを書き換えた（コメントを1行足しただけでも起きる。ファイルに残る DB で確認）。baseline した DB では V1 は「適用済み」でも流していないので、書き換えても止まらず、V2 から止まる | ファイルを元に戻す。変更は次の番号で |
| ファイル名を変えた（`V2_…` のように下線を1つにした）のに、テストが通ってしまう | `target` フォルダに元の名前のファイルが残っている（`clean` すると、`missing column [created_at]` で止まる。制作時に確認） | `.\mvnw.cmd clean` をしてから確かめる。名前は `V<番号>__<説明>.sql`（`_` は2つ） |

起こして確かめていない注意点: 置き場所は `src/main/resources/db/migration/`。PostgreSQL 用には `flyway-database-postgresql` が要る。H2 と PostgreSQL の片方にしか無い書き方を避ける。

---

## 公開・運用 第11回（j4-11-start）不具合に対応する — 開始状態

**このタグには、この回の教材用に意図的に入れた不具合があります。** 直した版はタグ `j4-11` です（`main` にも入っています）。実際に使うときは `j4-11` を使ってください。

### この回の教材用に意図的に入れた不具合
- `config/ClockConfig.java`: 時計を `Clock.systemDefaultZone()` から `Clock.systemUTC()` に変えてあります。アプリの「今日」が、日本時間ではなく協定世界時（UTC。日本より9時間遅い）で決まります
- その結果、**日本時間の 0:00〜8:59 の間**、アプリの「今日」が1日前の日付になります。トップの「今日は …」、貸出日、既定の返却期限（7日後）、そして**延滞の表示**がずれます（返却期限が昨日の貸出が、朝9時まで「延滞」と表示されない）
- `j4-10` までの `Clock.systemDefaultZone()` は「動かしている機械の時刻帯」を使います。自分の PC（日本時間）では正しく動きますが、Render のコンテナは UTC なので、**本番では `j4-10` までの版でも同じずれが起きます**。このタグは、自分の PC でも同じ現象を確かめられるよう、UTC に固定したものです

### 届いた報告（想定）
> 朝8時ごろに見たら、昨日が返却期限の備品に「延滞」が付いていませんでした。トップの「今日は」の日付も昨日になっていました。10時に見直したら直っていました。

### 進め方（この回でやること）
1. **切り分ける**: 「いつも起きるか／時間帯で起きるか」「どの画面か」。Render の Logs の日時（`Z` で終わる＝UTC）と、報告の時刻（日本時間）を並べる
2. **自分の PC で再現する**: 時刻に左右される不具合は、待って再現するのではなく、**テストで時刻を固定**して再現する。下のテストを `src/test/java/com/example/bihin/config/ClockZoneTest.java` として足し、`.\mvnw.cmd test "-Dtest=ClockZoneTest"` → 赤になることを確かめる
3. **直す**: 原因は「業務の『今日』を決める時刻帯を、どこにも書いていない」こと。時刻帯を `ClockConfig` の定数（`BUSINESS_ZONE`）として書き、その時刻帯の時計を返す
4. **テストが緑になることを確かめ**、Pull Request → Actions → マージ → デプロイ（第9回の流れ）
5. **連絡と記録**: 報告してくれた人に、原因・直した日時・影響（日付の表示がずれていた。ずれる時間帯の貸出は、貸出日・既定の返却期限・返した日も、1日早い日付で記録されている。記録そのものは消えていない）を伝える。何が起きて、どう直し、どう防ぐかを残す
6. **再発を防ぐ**: 再現に使ったテストを残す（同じ不具合が戻ってきたら赤になる）

### 再現用のテスト（このタグでは赤になる）
```java
package com.example.bihin.config;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class ClockZoneTest {

	@Test
	void 日本時間の深夜0時半は日本の日付で今日を決める() {
		// 日本時間 2026/10/08 00:30（＝ UTC では 2026/10/07 15:30）
		Instant at = Instant.parse("2026-10-07T15:30:00Z");
		Clock appClock = new ClockConfig().clock();

		LocalDate today = LocalDate.now(Clock.fixed(at, appClock.getZone()));

		assertThat(today).isEqualTo(LocalDate.of(2026, 10, 8));
	}

}
```
このタグでは `expected: 2026-10-08 … but was: 2026-10-07` で失敗します（制作時に確認）。

### 確認手順
1. `.\mvnw.cmd test` が緑（テスト144件。**不具合があるのに緑**であることが、この回の出発点。日付を確かめる既存のテストは、どれもアプリの時計を日本時間の止まった時計に差し替えている（`FixedClockConfig` の `@Primary`、`TodayServiceTest` の `new TodayService(fixed)` など。`Clock.fixed(…, ZoneId.of("Asia/Tokyo"))`）。そのため、`ClockConfig` が返す時計の時刻帯を確かめるテストが1件も無かった。下の再現用のテストは、`ClockConfig` の時計の時刻帯を使う）
2. 日本時間の 0:00〜8:59 に起動してトップを開くと、「今日は」の日付が昨日になる（それ以外の時間帯では正しく見える）
3. 上の再現用のテストを足すと赤になる

---

## 公開・運用 第11回（j4-11）不具合に対応する — 直した状態

`j4-11-start` に入れてあった不具合を直した版です。この直しは、`main` にも入っています。

### この回で変えた箇所
- `config/ClockConfig.java`: 業務の「今日」を決める時刻帯を `BUSINESS_ZONE = ZoneId.of("Asia/Tokyo")` として決め、`Clock.system(BUSINESS_ZONE)` を返す。動かしている機械の時刻帯（自分の PC は日本時間、Render は UTC）に左右されなくなる
- `ClockZoneTest`（3本）: 再現に使ったテストを残した。日本時間の 0:30 に「今日」が日本の日付になること、返却期限が昨日の貸出がその時点で延滞になること、時刻帯が `Asia/Tokyo` であること

### 原因と直し方
| | 時計 | 自分の PC（日本時間） | Render（UTC） |
|---|---|---|---|
| `j4-10` まで | `Clock.systemDefaultZone()`（機械の時刻帯） | 正しい | 0:00〜8:59 に1日ずれる |
| `j4-11-start`（不具合入り） | `Clock.systemUTC()` | 0:00〜8:59 に1日ずれる | 0:00〜8:59 に1日ずれる |
| `j4-11`（直した版） | `Clock.system(ZoneId.of("Asia/Tokyo"))` | 正しい | 正しい |

「自分の PC では動く」は、自分の PC の設定にたまたま合っていただけ、ということがあります。環境によって変わるもの（時刻帯・言語・文字コード）に頼る箇所は、コードか設定に書いて固定します。

### 直っていないもの（同じ原因の残り）
備品・予約・利用者の「登録日時」「更新日時」（`createdAt`・`updatedAt`）は、Entity の中で `LocalDateTime.now()`（機械の時刻帯）を使っています。Render では UTC の時刻で記録され、画面には9時間前の時刻が出ます。この回の題材（「今日」と延滞の表示）とは別の箇所なので、直していません。直すなら、記録を時刻帯つきの型（`Instant` など）に変え、表示のときに日本時間へ変換します（列の型を変えるので、第10回のマイグレーションが要ります）。

### 確認手順
1. `.\mvnw.cmd test` が緑（テスト147件）
2. `git diff j4-11-start j4-11 -- src/main` → 変わったのは `ClockConfig.java` だけ
3. `ClockConfig.java` の `Clock.system(BUSINESS_ZONE)` を `Clock.systemUTC()` に戻して `.\mvnw.cmd test "-Dtest=ClockZoneTest"` → 3本とも赤。元に戻す

### 想定失敗と復帰
制作時に実際に起こして確かめたものだけを載せています。
| 症状 | 原因 | 復帰 |
|---|---|---|
| `ClockZoneTest` が `expected: 2026-10-08 … but was: 2026-10-07` で赤 | 時計が UTC（`j4-11-start` の状態、または `Clock.systemUTC()` に戻した） | `Clock.system(BUSINESS_ZONE)` にする |

---

## 完成形（final）最終回の後に見つかった穴を塞いだ状態

タグ `final` は、`j4-11` のあとにレビューで見つかった穴を塞いだ完成形です。各回のタグ（`j3-01`〜`j4-11`）は動かしていません。このあと教材の制作で見つかった残りの穴を塞いだものが、次の節の `final-2` です。教材が完成見本として指しているのは `final-4` です（返却期限に過去の日を入れる穴は、この節の `final` で塞いだもの。`final-2`・`final-3`・`final-4` はその続き）。

### `j4-11` から変えた箇所
- `service/LoanService.java`: `borrow` で「返却期限は今日以降」を確かめる。違反は `InvalidDueDateException`「返却期限は今日以降にしてください」（画面には赤いフラッシュ）
- `service/InvalidDueDateException.java`、`web/LoanController.java`（`catch` に追加）、`templates/items/detail.html`（返却期限の入力に `min`＝今日）
- `LoanServiceTest` に3本、`LoanControllerTest` に1本。`LoanControllerTest` の「今日」を固定（日付を直接書いたテストが、実際の日付が進むと失敗するのを防ぐ）
- README・`docs/design.md`・`docs/lesson-notes.md` を、実際に動かして分かった事実に合わせた

### 塞いだ穴
`j3-16`〜`j4-11` では、返却期限に過去の日を指定すると、**ほかの人の予約があっても借りられました**（業務ルール2の抜け）。`borrow` は「今日〜返却期限」と重なる予約を探しますが、返却期限が今日より前だと期間が逆転し、どの予約とも重ならない扱いになるためです。
再現（`j3-17`〜`j4-11`）: `tanaka` が明日〜3日後を予約 → `sato` が返却期限を過去の日（`2020-01-01` など）にして借りる →「貸し出しました」。`final` では「返却期限は今日以降にしてください」で止まります。

### 延滞の確かめ方（`final`）
第15回の確認手順1は、延滞の赤いバッジを見せるために、わざと過去の日を返却期限にして借りています。`final` ではこの借り方ができません。
- 延滞の判定そのものは、テストで確かめます: `.\mvnw.cmd test "-Dtest=LoanServiceTest"`（Mac / Linux は `./mvnw test "-Dtest=LoanServiceTest"`。「延滞は期限の翌日からで返却済みなら延滞ではない」）、`"-Dtest=ClockZoneTest"`（「返却期限が昨日の貸出は日付が変わった直後から延滞になる」）
- 画面で赤いバッジを見たいときは、返却期限を今日にして借り、翌日に開く。待てないときは、タグ `j3-15`〜`j4-11` で第15回の手順（過去の日で借りる）をそのまま使う

### 確認手順
1. `.\mvnw.cmd clean` のあと `.\mvnw.cmd test`（Mac / Linux は `./mvnw clean`・`./mvnw test`）が緑（テスト151件）
2. 詳細で、返却期限を昨日にして「借りる」（ブラウザが止める場合は、開発者ツールで `min` を消して送る）→「返却期限は今日以降にしてください」
3. 返却期限を今日にして「借りる」→ 借りられる

### 想定失敗と復帰
制作時に実際に起こして確かめたものだけを載せています。
| 症状 | 原因 | 復帰 |
|---|---|---|
| 返却期限に過去の日を送ると「返却期限は今日以降にしてください」 | `final` で足した検査 | 今日以降の日にする |

---

## 完成形（final-2）教材の制作で見つかった残りの穴を塞いだ状態

タグ `final-2` は、`final` のあと、教材を1回ずつ書きながら実際に動かして見つかった穴を塞いだ完成形です。`final` と各回のタグ（途中のタグを含む）は動かしていません。
**各回の節に書いてある画面・ログ・「残っている穴」は、その回のタグの時点のものです。** `final-2` で変わる所は、下の「各回の節と違ってくる所」にまとめています。

### `final` から変えた箇所
どの行も、まず `final` で実際に起こして確かめ、直したあとに起きないことを、テストと、起動したアプリの両方で確かめています（データベースは H2。PostgreSQL では未検証）。

| # | `final` で起きること | `final-2` | 変えたファイル |
|---|---|---|---|
| 1 | データが残る DB（ファイルに保存する H2）で、備品を全部削除して起動し直すと、起動が止まる（残っているカテゴリと同じ名前を入れようとして、一意制約に当たる） | 止まらない。カテゴリは名前ごとに「無ければ作る」、備品は1件も無いときだけ入れる（初期の4件が入り直る） | `config/DataInitializer`・`CategoryRepository`（`findByName`） |
| 2 | 一覧の「前へ」「次へ」が、並べ替え（`sort`）と1ページの件数（`size`）を引き継がない。`/items?size=2` で「次へ」→「該当する備品はありません。」。並べ替えた後の「次へ」で同じ備品が2回出る | 引き継ぐ（`sort=${param.sort}, size=${param.size}`）。列見出しのリンクも `size` を引き継ぐ | `templates/items/list.html` |
| 3 | 備考を空のまま保存すると、詳細の備考が「（なし）」ではなく空になる | 「（なし）」と出る。保存のときに空を `null` にそろえ、表示も `#strings.isEmpty` で確かめる | `ItemService`・`templates/items/detail.html` |
| 4 | 利用者管理で、権限に決めた値以外（`role=X`）を直接送ると 500 | 赤いフラッシュ「権限は USER か ADMIN のどちらかです」を出して利用者管理へ戻る | `InvalidRoleException`・`AppUserService`・`AdminUserController` |
| 5 | (a) 登録・編集で無い番号のカテゴリを直接送ると「ページが見つかりません」（404）の画面　(b) 無い番号の備品の削除が「削除しました」になる　(c) `/error` をアドレス欄から直接開くと「エラー番号: 999」（状態コードは 500） | (a) 登録・編集画面のカテゴリの欄に「選んだカテゴリが見つかりません。カテゴリを選び直してください」　(b) 404 の画面　(c) 404 の画面 | `CategoryNotFoundException`・`ItemService`・`ItemController`・`web/DirectErrorPathFilter` |
| 6 | `APP_PASSWORD` を設定せずにテストを回すと、出力に「…初期の利用者のパスワードを自動で作りました: （値）」が5行、`@WebMvcTest` で `Using generated security password: （値）` が2行出る（GitHub Actions のログにも残る） | どちらも出ない（テストのときだけ読む設定で、2つのパスワードを実行のたびのランダムな値にする） | `src/test/resources/config/application.properties`・`DataInitializerTest`・`SecretFilesTest` |
| 7 | 404・403・ログインの失敗が、ログに何も残らない | 1行ずつ残る（下の「ログに足した行」） | `web/AccessLog`・`web/NotFoundLogFilter`・`config/SecurityConfig`・`AppUserService`（`findIdByUsername`） |
| 8 | 検索のログ（`DEBUG`）が、打たれた検索語をそのまま出す（`検索: q=…`） | 長さだけ出す（`検索: qLength=5 …`） | `ItemService` |
| 9 | 予約を重なりや廃棄で断るたびに、Hibernate の警告 `HHH90010101: Closing shared session with unprocessed transaction completion actions` が1行出る | 出ない（下の「予約の版番号の付け方」） | `ReservationService`・`ItemRepository`（`findByIdForReservation` を削除） |
| 10 | 409（競合）のエラーの画面を確かめるテストが無い | 足した | `ConflictScreenTest` |
| 11 | 管理者2人が同じ備品の編集画面を開いて順に保存すると、後から保存した側が、先の変更を黙って消す | 後から保存した側は保存されず、詳細に「ほかの人が先にこの備品を更新しました。入力した内容は保存していません。…」（下の「編集の上書きを防ぐ」） | `ItemForm`・`templates/items/form.html`・`ItemService`・`ItemController` |

テストは 151件 → 178件（`InitialDataTest` 2本、`AccessLogTest` 6本、`ItemControllerTest` に8本、`ErrorPageTest` に4本、`ConcurrencyTest` に2本、`PermissionTest`・`SecretFilesTest`・`BusinessLogTest`・`ConflictScreenTest`・`ItemServiceUpdateTest` に1本ずつ）。

### ログに足した行（7）
```
INFO  … c.example.bihin.web.AccessLog : 見つかりません: status=404 method=GET path=/items/999 userId=1
WARN  … c.example.bihin.web.AccessLog : 権限がありません: status=403 method=GET path=/admin/users userId=2 reason=denied
WARN  … c.example.bihin.web.AccessLog : 権限がありません: status=403 method=POST path=/items/1/loans userId=2 reason=csrf
WARN  … c.example.bihin.web.AccessLog : ログインに失敗しました（利用者名とパスワードは記録しません）
```
- 人を表すのは内部の番号（`userId`）だけです。利用者名・パスワード・URL の `?` の後ろ（検索語など）は出しません。ログインの失敗では、だれとして入ろうとしたかも残しません（利用者名の欄にパスワードを打ってしまうことがあるため）
- `reason=csrf` は、CSRF 対策の印が無い・合わない POST（画面を開いたまま時間がたった場合など）、`reason=denied` は、その操作の権限が無い場合です
- 404 は、無い番号の備品も、存在しない URL も残ります（ログイン後にブラウザが自動で取りに行く `/favicon.ico` も、このアプリには無いので残ります）。ログインしていない人の要求は、404 になる前にログイン画面へ送られるので、残りません
- 画面・状態コード・API の JSON は変えていません。ログの行を足しただけです

### 編集の上書きを防ぐ（11）
`@Version`（第21回）が止めるのは「同じ瞬間の確定」です。編集画面を開いてから保存するまでの間は守っていませんでした（保存のときに読み直した版と比べるため）。`final-2` では、編集画面が、開いたときの版番号を隠し項目 `version` で送り返し、`ItemService.update` が、いまの版と違えば楽観ロックの失敗として断ります。
- 版番号は、編集のほか、貸出・返却・予約でも進みます。編集画面を開いている間にそれらがあった場合も、保存は断られます（詳細を開き直して、もう一度編集する）
- 版番号を付けずに直接送った更新も断ります

### 予約の版番号の付け方（9）
`final` までの `reserve` は、最初に `findByIdForReservation`（`@Lock(OPTIMISTIC_FORCE_INCREMENT)`）で備品を読んでいました。この読み方をすると、その時点で「確定のときに版番号を1進める」処理が Hibernate に予約されます。そのあと重なりなどで断って巻き戻すと、予約された処理が実行されないままになり、警告が出ていました。
`final-2` は、備品を印なしで読み、断る理由が無いと分かってから、同じ印を `EntityManager.lock(item, LockModeType.OPTIMISTIC_FORCE_INCREMENT)` で付けます。比べる版は最初に読んだときの版のままなので、「同時の予約・貸出は片方が失敗する」は変わりません（`ConcurrencyTest` の「十二人が同時に同じ期間を予約しても予約は一件だけ」。印を外すと赤になることを確認）。第21回の節にある `findByIdForReservation` は、`final-2` にはありません。

### 各回の節と違ってくる所
| 回 | その回の節（タグの時点）に書いてあること | `final-2` |
|---|---|---|
| 第11・12回 | 空の備考は `${item.note} ?: '（なし）'` | 空の文字でも「（なし）」（3） |
| 第13回 | 「前へ」「次へ」は `q`・`status`・`page` だけを付ける。`/items?size=2` の2ページ目は、アドレス欄に URL を入れて開く | 「次へ」で開ける（2） |
| 第14回 | 想定失敗「起動時に `categories` の一意制約違反」 | 起きない（1） |
| 第17回・第20回 | `APP_PASSWORD` を設定せずにテストを回すと、初期パスワードの行が出力に出る | 出ない（6）。アプリを起動したとき（`dev`・未設定）に1回出すのは、今までどおり |
| 第18回・第19回 | `role=X` は 500。無いカテゴリ番号は 404 の画面、無い番号の削除は「削除しました」、`/error` を直接開くと「エラー番号: 999」 | 4・5 のとおり |
| 第21回 | `findByIdForReservation`。409 の画面のテストは無い。編集画面は他人の変更を上書きしうる | 9・10・11 のとおり |
| 公開・運用 第7回 | 検索のログは `検索: q=…`。404・403・ログインの失敗はログに残らない。予約を断ると Hibernate の警告が出る | 7・8・9 のとおり |

### 確認手順
1. `.\mvnw.cmd clean` のあと `.\mvnw.cmd test`（Mac / Linux は `./mvnw clean`・`./mvnw test`）が緑（テスト178件）。`APP_PASSWORD` を設定していなくても、出力に「自動で作りました」「Using generated security password」の行が出ない
2. `admin` でログインし、http://localhost:8080/items?size=2 →「次へ」→「2 / 2 ページ（全 4 件）」。列見出し「名前」を押してから「次へ」→ 名前の順の続きが出る
3. 編集で備考を空にして更新 → 詳細の備考が「（なし）」
4. ブラウザのウィンドウを2つ開き、両方 `admin` でログインして、同じ備品の編集画面を開く。片方で名前を変えて「更新」→ もう片方（古い画面のまま）で備考を変えて「更新」→ 詳細に「ほかの人が先にこの備品を更新しました。入力した内容は保存していません。…」。名前は先に保存したもののまま
5. アドレス欄に `/error` → 「ページが見つかりません」（エラー番号: 404）
6. `/items/999` を開く・`sato` で `/admin/users` を開く・違うパスワードでログインする → 端末に「ログに足した行」の形の行が出る
7. `sato` で予約し、`tanaka` で同じ期間を予約 →「この期間はすでに予約が入っています」。端末に `HHH90010101` の行が出ない

### `final-2` でも残っているもの
- （`final-2` を作った時点では）Render・Neon・PostgreSQL・Docker での動作は未検証だった（上の1〜11も、確かめたのは H2 だけ）。その後、Render と Neon での起動と一周は確かめた（次の「完成形（final-3）」の節）。Docker でのビルドは `final-4` の節
- 一覧の検索フォームで検索し直すと、並べ替えと1ページの件数は引き継がれない（1ページ目・決めておいた並びに戻る）。`sort=nam` は 500、`status=XYZ` は 400 のまま
- 文字コードが UTF-8 でない検索語を直接送ると 400 になり、ログに `ERROR` とスタックトレースが出る（ブラウザからは起きない）
- API のエラーの JSON は、Spring Boot の既定の形のまま（形を決めていない）
- 登録日時・更新日時は、動かしている機械の時刻帯で記録される（公開・運用 第11回の「直っていないもの」）
- 初期の3人が同じパスワード／パスワードを変える画面が無い／ログインの試行回数の制限が無い／権限の変更は、相手がログインし直すまで効かない
- 未返却の貸出が1件であること・予約の期間が重ならないことを、DB の制約では守っていない（Service と版番号で守っている）
- `server.forward-headers-strategy` は設定していない（Render 上では、設定しなくても https の転送先と `Secure` になることを確かめた。第17回の節）
- ログのレベルを Spring Security まで `DEBUG` に上げると、利用者名とセッションの番号がログに出る（教材の制作で確認。このアプリの設定では上げていない）
- カテゴリを足す・消す画面は無い

## 完成形（final-3）公開先で見つかった時刻帯のずれを直した状態

タグ `final-3` は、`final-2` を Render（無料・シンガポール）と Neon（PostgreSQL 18）で実際に動かして見つかったずれを直した完成形です。`final`・`final-2` と各回のタグは動かしていません。

### `final-2` から変えた箇所

| # | `final-2` で起きること | `final-3` | 変えたファイル |
|---|---|---|---|
| 1 | 公開先（Render の機械は UTC）で、備品の登録日時・更新日時と、利用者・予約の登録日時が、日本時間より9時間前で記録される。日本時間 10/21 04:27 に借りた備品の更新日時が「2026/10/20 19:27」と出る（2026-10-21 に Render で確認）。「今日」と貸出日・返却期限は、第11回で直した `Clock` を使うので正しい | 日本時間で記録する（`LocalDateTime.now(ClockConfig.BUSINESS_ZONE)`）。動かす機械の時刻帯が UTC でも変わらない | `domain/Item`・`domain/AppUser`・`domain/Reservation`・`TimestampZoneTest` |

テストは 178件 → 180件（`TimestampZoneTest` 2本。テストの中で機械の時刻帯を UTC にして確かめる）。

### 気をつけること
- 直す前に記録した日時（`final-2` までで公開先に入れたデータ）は、9時間前のまま残ります。表示だけ直すのではなく記録のしかたを直したので、古い行は自動では変わりません。教材の演習では、公開先の DB を作り直すか、そのままにして新しく登録した分から正しくなることを確かめてください
- 第10回の `V2__add_users_created_at.sql` が既存の利用者に入れる日時（`current_timestamp`）は、移行を流した接続の時刻帯で入ります（PostgreSQL の JDBC ドライバは、つなぐときに Java の既定の時刻帯を渡します。Render 上では UTC、自分の PC から流せば日本時間）。これが効くのは、第10回より前から使っていて利用者が既にいる DB を移行したときだけです（新しく作った DB では、V2 が流れる時点で利用者はまだいません。初期の3人はそのあと日本時間で作られます）。Render で移行した場合、日本時間の朝9時より前だと「登録日」が1日前になります
- 日時を時刻帯つきで持つ（`OffsetDateTime`・`timestamp with time zone`）形には変えていません（表の形を変えずに直すため）

### 確認手順
1. `./mvnw test` → `Tests run: 180, Failures: 0`（`TimestampZoneTest` は、テストの中で機械の時刻帯を UTC にして確かめる。直す前のコードでは2件とも赤になる）
2. 公開先で備品を1つ借りる → 詳細の「更新日時」が、いまの日本時間になっている（`final-2` では9時間前）
3. Render の Logs 画面の左の列（Render が付ける時刻）は日本時間、アプリが出した行の中の時刻は UTC（`Z`）のまま（公開・運用 第7回の節。ログの時刻帯は直していない）

### `final-3` でも残っているもの
- PostgreSQL（Neon）と Render で動かしたのは `final`・`final-2`・`final-3` の起動、ログイン、借りる・返す・予約、エラーの画面、Flyway の移行（2026-10-20〜21）。Docker を自分の PC で動かすことは未検証
- 一覧の検索フォームで検索し直すと、並べ替えと1ページの件数は引き継がれない（1ページ目・決めておいた並びに戻る）。`sort=nam` は 500（Render で確認。ログは `UnknownPathException: Could not resolve attribute 'nam'`）、`status=XYZ` は 400 のまま
- 文字コードが UTF-8 でない検索語を直接送ると 400 になり、ログに `ERROR` とスタックトレースが出る（ブラウザからは起きない）
- API のエラーの JSON は、Spring Boot の既定の形のまま（形を決めていない）
- 初期の3人が同じパスワード／パスワードを変える画面が無い／ログインの試行回数の制限が無い／権限の変更は、相手がログインし直すまで効かない
- 未返却の貸出が1件であること・予約の期間が重ならないことを、DB の制約では守っていない（Service と版番号で守っている）
- `server.forward-headers-strategy` は設定していない（Render 上では、設定しなくてもログイン画面への転送先が `https://` の絶対 URL になり、Cookie に `Secure` が付くことを確かめた。2026-10-17。要らない）
- ログのレベルを Spring Security まで `DEBUG` に上げると、利用者名とセッションの番号がログに出る（教材の制作で確認。このアプリの設定では上げていない）
- カテゴリを足す・消す画面は無い

## 完成形（final-4）Dockerfile のクラスの記録（CDS）を直した状態

タグ `final-4` は、`final-3` の Dockerfile だけを直した完成形です。`final`〜`final-3` と各回のタグは動かしていません。

### `final-3` から変えた箇所

| # | `final-3` で起きること | `final-4` | 変えたファイル |
|---|---|---|---|
| 1 | 公開先の起動ログに `[warning][cds] Dynamic archive cannot be used: static archive header checksum verification failed.` と出て、起動を速くするためのクラスの記録（`app.jsa`）が使われない。記録を1段目（JDK のイメージ）で作り、2段目（JRE のイメージ）で使っているので、Java の中身が違うと判断される（2026-10-17 に Render、2026-10-21 に自分の PC の Docker で確認） | 記録を2段目で、使うのと同じ JRE で作る。警告は出ない | `Dockerfile` |

テストは 180件のまま（Dockerfile はテストの対象外）。

### 確認手順
1. 自分の PC に Docker があれば: `docker build -t bihin .` → `docker run --rm -e PORT=8080 -e APP_PASSWORD=<自分で決めた値> --cpus=0.1 -p 8080:8080 bihin`。起動ログの先頭近くに `[warning][cds]` の行が出ないこと。制作時（2026-10-21・Windows 11・Docker 29.6）は `Started BihinApplication` が `final-3` で 49.9秒、`final-4` で 33.5秒（CPU を 0.1 個に絞った測り方。Render の時間とは違う）
2. 公開先では、起動ログを `cds` で絞って何も出ないこと（**Render 上では未検証**。検証用のサービスは片付けたあとに見つかったため）

### 気をつけること
- 2段目の `RUN` でアプリを一度起動するので、イメージを作る時間は少し延びる。この起動はプロファイルの指定なし＝組み込みの H2 で、本番の DB にはつながない（`final-3` までと同じ）
