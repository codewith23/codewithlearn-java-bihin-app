# 原稿用メモ（Java基礎編 第16〜18回の中心コード・操作・出力）

動画のコード画面と資料を作る人のためのメモです。受講者向けの説明は `README.md` にあります。

- 行番号は**その回のタグの時点**のものです（例: 第17回の行番号は `git checkout j2-17` した状態）
- 各項目は「ファイル　開始行〜終了行: その範囲にある目印の文字列 — 何を見せるか」の順に書いています
- 字下げは半角空白4つです（Java基礎編の付録と同じ。アプリ開発の配布コードはタブ）
- 出力とエラーの文は、制作時に実際に出したものです（Windows 11・JDK 21.0.11・Maven 3.9.16・日本語環境）。コンパイルエラーの文は、英語の環境では英語になります
- ファイルのパスは環境で変わります。メモでは `…/src/main/java/…` と略しています
- このブランチ（`j2-model`）は、アプリ開発の配布リポジトリの中の、履歴がつながっていない別ブランチです。`main`（アプリ開発）とは別物で、マージしません

## タグの一覧と、各回の開始タグ・終了タグ

| 回 | 題 | 開始タグ | 終了タグ |
|---|---|---|---|
| Java基礎編 第16回（前編） | Maven とプロジェクト構成 — プロジェクトの形を作る | （なし。何も無いフォルダから） | `j2-16a`（テスト0件） |
| Java基礎編 第16回（後編） | Maven とプロジェクト構成 — jar を作って実行する | `j2-16a` | `j2-16`（テスト0件） |
| Java基礎編 第17回（前編） | JUnit で確かめる — 依存を足して、最初のテストを書く | `j2-16` | `j2-17a`（テスト5件） |
| Java基礎編 第17回（後編） | JUnit で確かめる — 例外を確かめ、失敗の表示を読む | `j2-17a` | `j2-17`（テスト8件） |
| Java基礎編 第18回（前編） | 備品モデル — 予約と、期間の重なり | `j2-17` | `j2-18a`（テスト11件） |
| Java基礎編 第18回（後編） | 備品モデル — 業務ルールを Service で守る | `j2-18a` | `j2-18`（テスト31件） |

すべてのタグで `./mvnw -q test`（`j2-16` は `./mvnw -q package`、`j2-16a` は `./mvnw -q compile`）が通ります。件数は、2026-10-14 に各タグで実際に実行して確かめたものです（`j2-17a` は 2026-10-15）。
教材では、第16回・第17回・第18回を前編・後編に分けています。中間のタグ `j2-16a`・`j2-17a`・`j2-18a` は後から足したもので、その時点の `README.md`・`docs/lesson-notes.md` は、それぞれ `j2-16`・`j2-17`・`j2-17` と同じ内容です（前後編の説明は、ブランチ `j2-model` の先頭にだけあります）。古い複製では `git fetch --tags`。
コマンドは、Windows は `.\mvnw.cmd <引数>`、Mac / Linux は `./mvnw <引数>` と書きます。PowerShell では `-D` で始まる引数を引用符で囲みます（`java "-Dstdout.encoding=UTF-8" -jar …`）。

---

## 第16回（j2-16）Maven とプロジェクト構成

開始: 何も無い状態（第6回の付録の `Main.java` 1ファイルを手元に持っている想定）→ 終了タグ `j2-16`。テスト 0件（`src/test/java` は空。`.gitkeep` だけ）。

前編の終了状態 `j2-16a`: `pom.xml` は19行（名前の3点・Java の版・文字コードまで。`<build>` なし）。`mvnw compile` で `Compiling 6 source files`、`java -cp target/classes com.example.bihin.Main` で5行。テスト0件。`j2-16a` と `j2-16` の違いは、`pom.xml` の `<build>`〜`</build>` の27行（と空行1行）だけ。`j2-16a` は親の無いコミット（`j2-16` に親が無いため）で、ブランチ `j2-model` の履歴にはつながっていない。

### 中心になるコード
- `pom.xml` 7〜9行: `<groupId>com.example</groupId>` — プロジェクトの名前の3点（`groupId`・`artifactId`・`version`）。jar の名前 `bihin-model-0.0.1-SNAPSHOT.jar` はここから決まる
- `pom.xml` 13〜17行: `<maven.compiler.release>21` — Java 21 と UTF-8
- `pom.xml` 32〜43行: `maven-jar-plugin` — `<mainClass>com.example.bihin.Main</mainClass>`。これが無いと `java -jar` で動かない（下の「わざと失敗させる」2）
- `src/main/java/com/example/bihin/domain/Item.java` 1〜17行: `package com.example.bihin.domain;` — 1行目の `package`、クラスとコンストラクタの `public`。中身は第6回の付録と同じ
- `src/main/java/com/example/bihin/Main.java` 1〜6行: `import com.example.bihin.domain.Item;` — 別のパッケージのクラスを使う側の `import`
- `src/main/java/com/example/bihin/Main.java` 10〜21行: `List.of(` — 備品4件を作って表示。第13回の `List.of`
- `src/main/java/com/example/bihin/Main.java` 23〜29行: `return switch (status) {` — 第13回の switch 式。文言は第6回の `textOf` と同じ（利用可能・貸出中・廃棄済み）

`pom.xml` に `<dependencies>` はまだありません（第17回で JUnit を足すときに初めて書く）。プラグインの版（compiler 3.15.0・surefire 3.5.6・jar 3.5.1）は、アプリ開発（Spring Boot 4.1.1）が使っている版に合わせています。

### 第6回の付録から変えた点（クラスの中身は同じ）
- 1クラス1ファイルにし、`com.example.bihin.domain` パッケージに置いた（`Main` だけ `com.example.bihin`）
- `domain` の型（`Item`・`ItemStatus`・`Labeled`・`User`・`AdminUser`）とコンストラクタ・メソッドに `public` を付けた
- `Main` は作り直した（第6回の `main` は15行を出す例。ここでは備品4件の表示だけ）

### 確かめる操作と出力
1. `.\mvnw.cmd package`（Mac / Linux は `./mvnw package`）。出力の終わりは次のとおり（`-q` を付けると、成功時は何も出ない）

```
[INFO] --- compiler:3.15.0:compile (default-compile) @ bihin-model ---
[INFO] --- surefire:3.5.6:test (default-test) @ bihin-model ---
[INFO] --- jar:3.5.1:jar (default-jar) @ bihin-model ---
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
```

2. `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar`

```
備品一覧（4件）
プロジェクター（映像機器）48000円：貸出中
デジタルカメラ（撮影機材）65000円：貸出中
電動ドライバー（工具）12000円：利用可能
三脚（撮影機材）8000円：利用可能
```

3. jar の中の `META-INF/MANIFEST.MF` に `Main-Class: com.example.bihin.Main` の行がある（`pom.xml` の `mainClass` が書き込まれたもの）

### わざと失敗させる操作と、実際のメッセージ
1. `Main.java` の5行目 `import com.example.bihin.domain.Item;` を消して `package`

```
[ERROR] …/src/main/java/com/example/bihin/Main.java:[10,14] シンボルを見つけられません
  シンボル:   クラス Item
  場所: クラス com.example.bihin.Main
```

（同じエラーが、`Item` を使っている行の数だけ並ぶ）

2. `pom.xml` の36〜42行（`<configuration>`〜`</configuration>`）を消して `package` → 成功する。そのあと `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar`

```
target/bihin-model-0.0.1-SNAPSHOT.jarにメイン・マニフェスト属性がありません
```

3. `Item.java` の11行目のコンストラクタから `public` を消して `package`

```
[ERROR] …/src/main/java/com/example/bihin/Main.java:[12,17] com.example.bihin.domain.ItemのItem(java.lang.String,java.lang.String,int,com.example.bihin.domain.ItemStatus)はpublicではありません。パッケージ外からはアクセスできません
```

4. `ItemStatus.java` の1行目を `package com.example.bihin.model;` に変えて `package`

```
[ERROR] …/src/main/java/com/example/bihin/domain/ItemStatus.java:[4,8] クラスcom.example.bihin.model.ItemStatusが重複しています
[ERROR] …/src/main/java/com/example/bihin/Main.java:[6,32] com.example.bihin.domain.ItemStatusにアクセスできません
  ソース・ファイル…\src\main\java\com\example\bihin\domain\ItemStatus.javaは不正です
    ファイルにクラスcom.example.bihin.domain.ItemStatusが含まれていません
    削除するか、ソース・パスの正しいサブディレクトリにあるかを確認してください。
```

5. `.\mvnw.cmd clean` のあと、`package` せずに `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar`

```
Error: Unable to access jarfile target/bihin-model-0.0.1-SNAPSHOT.jar
```

6. `src` フォルダの中で `mvnw` を実行（`..\mvnw.cmd package`）

```
[ERROR] The goal you specified requires a project to execute but there is no POM in this directory (…\src). Please verify you invoked Maven from the correct directory. -> [Help 1]
```

7. PowerShell（7 系）で、先頭の `.\` を付けずに `mvnw.cmd package`

```
用語 'mvnw.cmd' は、コマンドレット、関数、スクリプト ファイル、または実行可能プログラムの名前として認識されません。
名前のスペルを確認するか、パスが含まれている場合はパスが正しいことを確認してから、もう一度お試しください。
```

`.\mvnw.cmd package` なら動く。コマンドプロンプトでは `mvnw.cmd package` のままで動く（どちらも確認済み）。

### 確かめていないこと・注意
- **日本語の表示（Windows）**: `java -jar` の出力をパイプで受けると、文字コードは MS932（Shift_JIS）だった。UTF-8 として読むと `���i�ꗗ�i4���j` のように崩れ、`-Dstdout.encoding=UTF-8` を付けると正しく読めた（Git Bash 経由と、PowerShell 7 のパイプ経由の両方。PowerShell では `java "-Dstdout.encoding=UTF-8" -jar …` と引用符で囲む。囲まないと失敗する）。ここまでが確かめたこと。PowerShell・コマンドプロンプト・VS Code の端末の**画面に直接出したときの表示は、制作環境（画面の無い実行）では確かめられていない**。録画の前に、実際の端末で確かめる
- Mac / Linux では実行していない（`mvnw` には実行権限を付けてある: git のモード 100755）
- VS Code からの操作（設計書の「VS Code からの操作」）は、このリポジトリの側では何も用意していない。`.vscode/` は `.gitignore` に入れてある

---

## 第17回（j2-17）JUnit で確かめる

開始タグ `j2-16` → 終了タグ `j2-17`。テスト 8件（`ItemTest` 4・`UserTest` 1・`LoanServiceTest` 3）。

前編の終了状態 `j2-17a`: テスト 5件（`ItemTest` 4・`UserTest` 1）。`pom.xml` は `j2-17` と同じ（JUnit 6.0.3、`scope` は `test`）。`src/main` は `j2-16` のまま（`java -jar` は5行）。`j2-17a` と `j2-17` の違いは、`domain/Item.java` の `setStatus`（4行）、`service/ItemNotAvailableException.java`（20行）・`service/LoanService.java`（17行）・`src/test/java/…/service/LoanServiceTest.java`（49行）の追加だけ。`j2-17a` の親は `j2-16`（コミット `306ef7f`）で、ブランチ `j2-model` の履歴（`j2-17` の `bc3610b`）とは別の枝。前編で受講者が書くのは `pom.xml` の依存・`ItemTest.java`・`UserTest.java`、後編の中心は `LoanServiceTest.java` の `assertThrows`（31〜33行・42〜44行）と、わざと失敗させて読む（`ItemTest.java` 20行目）。

### 中心になるコード
- `pom.xml` 19〜27行: `<dependencies>` — 最初の依存。`junit-jupiter` 6.0.3、`<scope>test</scope>`
- `src/test/java/com/example/bihin/domain/ItemTest.java` 3〜7行: `import static org.junit.jupiter.api.Assertions.assertEquals;` — `static import`（第15回）と `@Test` の `import`
- `src/test/java/com/example/bihin/domain/ItemTest.java` 11〜21行: `void 文字列にすると名前とカテゴリと価格が並ぶ()` — 準備・実行・検証の3段（コメントつき）。`assertEquals(期待, 実際)`
- `src/test/java/com/example/bihin/service/LoanServiceTest.java` 15〜25行: `void 利用可能な備品を借りると貸出中になる()` — 状態が変わることを確かめる。3段のコメントつき
- `src/test/java/com/example/bihin/service/LoanServiceTest.java` 27〜36行: `assertThrows(` — 例外の型を確かめ、戻り値の例外からメッセージも確かめる。ラムダ式（第10回）で「あとで実行する処理」を渡している
- `src/main/java/com/example/bihin/service/LoanService.java` 9〜15行: `public void borrow(Item item)` — 確かめられる側。第9回の付録の `static void borrow(Item item)` と同じ中身
- `src/main/java/com/example/bihin/service/ItemNotAvailableException.java` 全体 — 第9回の付録と同じ（`public` を付けただけ）。メッセージ2種はアプリ開発 `j3-15` と同じ文

3段のコメント（`// 準備`・`// 実行`・`// 検証`）を付けているのは、`ItemTest` の1件目と `LoanServiceTest` の1件目だけです。ほかは空行で区切っています。

### 設計書に無いが、この回で足したもの（理由）
- `LoanService.borrow(Item)`・`ItemNotAvailableException`・`Item.setStatus`: `assertThrows` で確かめる「自分のコードが投げる例外」が、第6回の形の `Item` には無いため。第9回で受講者が書いたものをそのまま持ってきた。**`borrow` の引数は第18回で変わる**（`borrow(Long itemId, Long userId, LocalDate dueDate)`）ので、`LoanServiceTest` は第18回で書き直しになる。`ItemTest`・`UserTest` は第18回でもそのまま通る
- JUnit は 6.0.3（設計書は「JUnit 5」）。アプリ開発が Spring Boot 4.1.1 経由で使っている版。この回で使う `@Test`・`assertEquals`・`assertTrue`・`assertFalse`・`assertThrows` は、パッケージ名（`org.junit.jupiter.api`）も書き方も JUnit 5 と同じ。原稿では「JUnit」または「JUnit（Jupiter）」と呼ぶのが安全

### 確かめる操作と出力
1. `.\mvnw.cmd test`

```
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.example.bihin.domain.ItemTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.171 s -- in com.example.bihin.domain.ItemTest
[INFO] Running com.example.bihin.domain.UserTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.009 s -- in com.example.bihin.domain.UserTest
[INFO] Running com.example.bihin.service.LoanServiceTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.023 s -- in com.example.bihin.service.LoanServiceTest
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
```

2. `.\mvnw.cmd -q test` は、成功時は何も表示しない（失敗時だけ `[ERROR]` の行が出る）
3. `.\mvnw.cmd package` → `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar` の表示は第16回と同じ5行。jar の中に、テストのクラスと JUnit は入っていない（確認済み）

### わざと失敗させる操作と、実際のメッセージ
1. **期待する値を変える**: `ItemTest.java` 20行目を `assertEquals("三脚（撮影機材）8000 円", text);` にして `.\mvnw.cmd test`

```
[INFO] Running com.example.bihin.domain.ItemTest
[ERROR] Tests run: 4, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 0.113 s <<< FAILURE! -- in com.example.bihin.domain.ItemTest
[ERROR] com.example.bihin.domain.ItemTest.文字列にすると名前とカテゴリと価格が並ぶ -- Time elapsed: 0.062 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <三脚（撮影機材）8000 円> but was: <三脚（撮影機材）8000円>
	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:158)
	at org.junit.jupiter.api.AssertionFailureBuilder.buildAndThrow(AssertionFailureBuilder.java:139)
	at org.junit.jupiter.api.AssertEquals.failNotEqual(AssertEquals.java:201)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:184)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:179)
	at org.junit.jupiter.api.Assertions.assertEquals(Assertions.java:1188)
	at com.example.bihin.domain.ItemTest.文字列にすると名前とカテゴリと価格が並ぶ(ItemTest.java:20)

[INFO] Running com.example.bihin.domain.UserTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.003 s -- in com.example.bihin.domain.UserTest
[INFO] Running com.example.bihin.service.LoanServiceTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.014 s -- in com.example.bihin.service.LoanServiceTest
[INFO]
[INFO] Results:
[INFO]
[ERROR] Failures:
[ERROR]   ItemTest.文字列にすると名前とカテゴリと価格が並ぶ:20 expected: <三脚（撮影機材）8000 円> but was: <三脚（撮影機材）8000円>
[INFO]
[ERROR] Tests run: 8, Failures: 1, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
（中略）
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.5.6:test (default-test) on project bihin-model: There are test failures.
[ERROR]
[ERROR] See …\target\surefire-reports for the individual test results.
```

この状態で `.\mvnw.cmd clean package` をすると、`target/` に jar ができない（確認済み）。

2. **例外を投げないようにする**: `LoanService.java` の11〜13行（`if`〜`}`）を消して `.\mvnw.cmd test` → `LoanServiceTest` の2件が失敗（1件目の「借りると貸出中になる」は通る）

```
[ERROR] Tests run: 3, Failures: 2, Errors: 0, Skipped: 0, Time elapsed: 0.037 s <<< FAILURE! -- in com.example.bihin.service.LoanServiceTest
[ERROR] com.example.bihin.service.LoanServiceTest.廃棄済みの備品は借りられない -- Time elapsed: 0.016 s <<< FAILURE!
org.opentest4j.AssertionFailedError: Expected com.example.bihin.service.ItemNotAvailableException to be thrown, but nothing was thrown.
	（中略）
	at com.example.bihin.service.LoanServiceTest.廃棄済みの備品は借りられない(LoanServiceTest.java:42)
```

```
[ERROR] Failures:
[ERROR]   LoanServiceTest.廃棄済みの備品は借りられない:42 Expected com.example.bihin.service.ItemNotAvailableException to be thrown, but nothing was thrown.
[ERROR]   LoanServiceTest.貸出中の備品は借りられない:31 Expected com.example.bihin.service.ItemNotAvailableException to be thrown, but nothing was thrown.
[ERROR] Tests run: 8, Failures: 2, Errors: 0, Skipped: 0
```

「アプリのコードを壊すと、テストが知らせてくれる」例に使える（1 は「テストの側を変えた」例）。

3. **`@Test` を消す**: `ItemTest.java` の `ラベルは名前とカテゴリ` の上の `@Test` を消して `.\mvnw.cmd test` → 失敗しない。数だけが減る

```
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.111 s -- in com.example.bihin.domain.ItemTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

4. **クラスの名前を `Test` で終わらせない**: `UserTest` を `UserCheck` に変える（ファイル名も）→ `Running …UserTest` の行が出ず、`Tests run: 7`、`BUILD SUCCESS`
5. **依存を消す**: `pom.xml` の19〜27行を消して `.\mvnw.cmd test`

```
[ERROR] …/src/test/java/com/example/bihin/domain/ItemTest.java:[3,36] パッケージorg.junit.jupiter.apiは存在しません
[ERROR] …/src/test/java/com/example/bihin/domain/ItemTest.java:[3,1] static importはクラスとインタフェースからのみとなります
```

6. **テストを `src/main/java` に置く**: `UserTest.java` を `src/main/java/com/example/bihin/domain/` へ移して `.\mvnw.cmd test`

```
[ERROR] …/src/main/java/com/example/bihin/domain/UserTest.java:[3,36] パッケージorg.junit.jupiter.apiは存在しません
```

### 確かめていないこと・注意
- テストの名前（日本語）の表示は、Maven の出力をパイプで受けて確かめた。実際の端末の画面での表示は、第16回と同じ理由で確かめられていない
- VS Code のテスト用の画面（テストの横の実行ボタン）からの実行は確かめていない
- `Time elapsed` の秒数は、実行のたびに変わる

---

## 第18回（j2-18）まとめ — 備品モデルを Java だけで組む

開始タグ `j2-17` → 終了タグ `j2-18`。テスト 31件（`ItemTest` 4・`UserTest` 1・`LoanTest` 1・`ReservationTest` 3・`LoanServiceTest` 12・`ReservationServiceTest` 10）。

前編の終了状態 `j2-18a`: テスト 11件（`ItemTest` 4・`ReservationTest` 3・`UserTest` 1・`LoanServiceTest` 3〔第17回のまま〕）。`java -jar` は第17回と同じ5行。前編の中心は `domain/Reservation.java` 24〜32行（`overlaps`）と、テスト `domain/ReservationTest.java` 17〜33行（境目の検証は19・20行目と31・32行目）。わざと失敗させる: `endDate.isBefore(from)` を `!endDate.isAfter(from)` に → `ReservationTest.期間の一部が重なれば重なりと判定する:19 expected: <true> but was: <false>`（`Tests run: 11, Failures: 1`）。`startDate.isAfter(to)` を `!startDate.isBefore(to)` に → 同じテストの `:20`。前編で受講者が自分で書くのは `Reservation.java`・`ReservationTest.java`、後編の中心は `LoanService.java`。

コードの量: `src/main` 21ファイル・約760行、`src/test` 6ファイル・約480行。1回の動画で全部は読めないので、下の「中心になるコード」に絞り、残り（getter・置き場所の4クラス・例外）は「配布タグと同じ」と案内する想定です。

### 中心になるコード
- `src/main/java/com/example/bihin/service/LoanService.java` 37〜60行: `public Loan borrow(Long itemId, Long userId,` — この回の中心。①備品を探す ②状態を確かめる（ルール1）③返却期限を決める ④重なる予約を確かめる（ルール2。46〜52行）⑤状態を変える（53行）⑥自分の予約を `FULFILLED` に（54〜57行）⑦貸出の記録を保存（59行）
- `src/main/java/com/example/bihin/service/LoanService.java` 70〜84行: `public Loan giveBack(Long loanId, User actor, LocalDate today)` — ルール4。本人か管理者か（73〜76行）→ 二重返却（77〜79行）→ 返却日と状態
- `src/main/java/com/example/bihin/domain/Reservation.java` 23〜32行: `public boolean overlaps(LocalDate from, LocalDate to)` — 第14回の `overlaps(s1, e1, s2, e2)` と同じ形（2つの `if`）。期間1が自分のフィールド（`startDate`〜`endDate`）になった
- `src/main/java/com/example/bihin/service/ReservationService.java` 28〜43行: `public Reservation reserve(Long itemId, Long userId,` — ルール3。日付を確かめる → 備品を確かめる → 重なりを確かめる → 保存
- `src/main/java/com/example/bihin/repository/ReservationRepository.java` 25〜34行: `findActiveOverlapping(` — Stream（第11回）の `filter` を3つ。その備品の／予約中の／期間が重なる。`sorted` とメソッド参照（第10回）、`toList()`（第13回）
- `src/main/java/com/example/bihin/repository/ItemRepository.java` 12〜31行: `private Map<Long, Item> store` — 第12回の `ItemRepository` の続き。`save` が ID を付ける（16〜23行）、`findById` は `Optional`（25〜31行）
- `src/main/java/com/example/bihin/domain/Loan.java` 23〜31行: `isReturned()`・`isOverdue(LocalDate today)` — 延滞は状態として持たない。アプリ開発 `j3-15` の `Loan` と同じ
- `src/main/java/com/example/bihin/service/ItemReservedException.java` 14〜21行: `messageFor` — 日付を `yyyy/MM/dd` にしてメッセージを作る（第14回の `DateTimeFormatter`）
- `src/test/java/com/example/bihin/service/LoanServiceTest.java` 29〜50行: `static final LocalDate TODAY`・置き場所とサービスの組み立て・`@BeforeEach void setUp()` — テストの準備
- `src/test/java/com/example/bihin/service/LoanServiceTest.java` 97〜108行: `void 他人の予約と重なる期間は借りられない()` — 例外の型・メッセージ・「状態が変わっていないこと」の3つを確かめる
- `src/main/java/com/example/bihin/Main.java` 24〜32行: 置き場所とサービスを `new` で組み立てる（アプリ開発 第2回の「new しない」の前ふりに使える）。46〜83行: 予約 → 断られる貸出 → 貸出 → 断られる返却 → 返却

### 業務ルールとテストの対応
| ルール（設計書 §5-5） | コード | テスト |
|---|---|---|
| 1 貸出可否 | `LoanService.java` 40〜43行 | `LoanServiceTest` 54〜93行（4件） |
| 2 他人の予約との重なり／自分の予約は `FULFILLED` | `LoanService.java` 44〜57行 | `LoanServiceTest` 97〜138行（4件） |
| 3 予約どうしの重なり | `ReservationService.java` 36〜40行、`Reservation.java` 23〜32行 | `ReservationServiceTest` 56〜114行（5件）、`ReservationTest`（3件） |
| 4 返却は本人か管理者・二重返却不可 | `LoanService.java` 73〜79行 | `LoanServiceTest` 142〜186行（4件） |
| 5 同時更新 | 扱わない（アプリ開発 第21回） | ― |

ほかに、予約そのものが受け付けられない場合（終了日が開始日より前・開始日が過去・廃棄済みの備品）を `ReservationServiceTest` 118〜157行で、延滞の判定を `LoanTest` で確かめています。

### 確かめる操作と出力
1. `.\mvnw.cmd test`

```
[INFO] Running com.example.bihin.domain.ItemTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.153 s -- in com.example.bihin.domain.ItemTest
[INFO] Running com.example.bihin.domain.LoanTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.005 s -- in com.example.bihin.domain.LoanTest
[INFO] Running com.example.bihin.domain.ReservationTest
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.047 s -- in com.example.bihin.domain.ReservationTest
[INFO] Running com.example.bihin.domain.UserTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.002 s -- in com.example.bihin.domain.UserTest
[INFO] Running com.example.bihin.service.LoanServiceTest
[INFO] Tests run: 12, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.114 s -- in com.example.bihin.service.LoanServiceTest
[INFO] Running com.example.bihin.service.ReservationServiceTest
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.157 s -- in com.example.bihin.service.ReservationServiceTest
[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 31, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
```

2. `.\mvnw.cmd package` → `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar`（今日を 2026/10/07 に決めてあるので、いつ実行しても同じ11行）

```
備品一覧（4件）
1 プロジェクター（映像機器）48000円：貸出中
2 デジタルカメラ（撮影機材）65000円：貸出中
3 電動ドライバー（工具）12000円：利用可能
4 三脚（撮影機材）8000円：利用可能
田中さんが三脚を予約しました
佐藤さん：ほかの人の予約（2026/10/10〜2026/10/12）と重なるため借りられません
佐藤さんが三脚を借りました（三脚は貸出中）
田中さん：この備品は貸出中のため借りられません
田中さん：自分が借りた備品だけ返却できます
管理者が三脚の返却を受け付けました（三脚は利用可能）
```

三脚の予約 10/10〜10/12 と、今日 2026/10/07 は、第14回の原稿のデータと同じです。

### わざと失敗させる操作と、実際のメッセージ
1. **順番を崩す（確かめる前に状態を変える）**: `LoanService.java` 53行目 `item.setStatus(ItemStatus.ON_LOAN);` を、44行目 `LocalDate due = dueOrDefault(dueDate, today);` の前へ移して `.\mvnw.cmd test`

```
[ERROR] Failures:
[ERROR]   LoanServiceTest.他人の予約と重なる期間は借りられない:107 expected: <AVAILABLE> but was: <ON_LOAN>
[ERROR] Tests run: 31, Failures: 1, Errors: 0, Skipped: 0
```

例外は投げられる（`assertThrows` は通る）が、断ったのに備品が「貸出中」になる。README の「わざと失敗させて読む」はこの例。

2. **同じ日を「重ならない」にする**: `Reservation.java` 25行目 `if (endDate.isBefore(from)) {` を `if (!endDate.isAfter(from)) {` に変える

```
[ERROR] Failures:
[ERROR]   ReservationTest.期間の一部が重なれば重なりと判定する:19 expected: <true> but was: <false>
[ERROR]   ReservationServiceTest.期間が重なる予約はできない:62 Expected com.example.bihin.service.ReservationOverlapException to be thrown, but nothing was thrown.
[ERROR] Tests run: 31, Failures: 2, Errors: 0, Skipped: 0
```

小さなクラスのテスト（`ReservationTest`）と、それを使う側のテスト（`ReservationServiceTest`）の両方が知らせる例。

3. **他人の予約を確かめない**: `LoanService.java` 48〜52行（1つ目の `for`）を消す

```
[ERROR]   LoanServiceTest.他人の予約と重なる期間は借りられない:102 Expected com.example.bihin.service.ItemReservedException to be thrown, but nothing was thrown.
[ERROR] Tests run: 31, Failures: 1, Errors: 0, Skipped: 0
```

4. **本人か管理者かを確かめない**: `LoanService.java` 74〜76行を消す

```
[ERROR]   LoanServiceTest.他人が借りた備品は返却できない:169 Expected com.example.bihin.service.ReturnNotAllowedException to be thrown, but nothing was thrown.
[ERROR] Tests run: 31, Failures: 1, Errors: 0, Skipped: 0
```

5. **二重返却を確かめない**: `LoanService.java` 77〜79行を消す

```
[ERROR]   LoanServiceTest.二重に返却はできない:158 Expected com.example.bihin.service.LoanAlreadyReturnedException to be thrown, but nothing was thrown.
[ERROR] Tests run: 31, Failures: 1, Errors: 0, Skipped: 0
```

6. **`@BeforeEach` を消す**: `ReservationServiceTest.java` 36行目の `@BeforeEach` を消す → 10件すべてが失敗かエラー（`Failures` と `Errors` に分かれる）

```
[ERROR] com.example.bihin.service.ReservationServiceTest.予約すると予約中の記録が作られる -- Time elapsed: 0.002 s <<< ERROR!
java.lang.NullPointerException: Cannot invoke "com.example.bihin.domain.Item.getId()" because "this.item" is null
	at com.example.bihin.service.ReservationServiceTest.予約すると予約中の記録が作られる(ReservationServiceTest.java:44)
```

```
[ERROR]   ReservationServiceTest.終了日が開始日より前の予約はできない:119 Unexpected exception type thrown, expected: <com.example.bihin.service.InvalidReservationException> but was: <java.lang.NullPointerException>
```

`Failures`（検証が合わなかった）と `Errors`（検証の前に、思っていない例外で止まった）の違いを見せる例に使える。

7. **備品を保存しない**: `Main.java` 38行目を `Item tripod = new Item("三脚", "撮影機材", 8000, ItemStatus.AVAILABLE);` にして `package` → `java -jar`（テストは通る。`Main` はテストされていないため）

```
null 三脚（撮影機材）8000円：利用可能
Exception in thread "main" java.util.NoSuchElementException: No value present
	at java.base/java.util.Optional.orElseThrow(Optional.java:377)
	at com.example.bihin.service.ReservationService.reserve(ReservationService.java:32)
	at com.example.bihin.Main.main(Main.java:51)
```

8. **第17回のテストを残す**: `LoanServiceTest.java` を `j2-17` のままにして `.\mvnw.cmd test`

```
[ERROR] …/src/test/java/com/example/bihin/service/LoanServiceTest.java:[13,31] クラス com.example.bihin.service.LoanServiceのコンストラクタ LoanServiceは指定された型に適用できません。
  期待値: com.example.bihin.repository.LoanRepository,com.example.bihin.repository.ItemRepository,com.example.bihin.repository.UserRepository,com.example.bihin.repository.ReservationRepository
  検出値:    引数がありません
  理由: 実引数リストと仮引数リストの長さが異なります
```

前編のテストを一度動かした後（`target/test-classes` に第17回の `LoanServiceTest` が残っている状態）で `LoanService.java` を書き、`.\mvnw.cmd compile` を済ませてから `.\mvnw.cmd test` を実行すると、コンパイルエラーではなく、実行時エラー3件になる（2026-10-14 に `j2-18a` → `j2-18` の `src/main` で確認）。

```
[ERROR]   LoanServiceTest.<init>:13 NoSuchMethod com.example.bihin.service.LoanService: method 'void <init>()' not found
[ERROR] Tests run: 11, Failures: 0, Errors: 3, Skipped: 0
```

### 第17回から変えた点
- `LoanService`: `borrow(Item)` → `borrow(Long itemId, Long userId, LocalDate dueDate, LocalDate today)`。戻り値が `void` から `Loan` に。置き場所4つをコンストラクタで受け取る
- `LoanServiceTest`: 全面的に書き直し（3件 → 12件）。「貸出中の備品は借りられない」「廃棄済みの備品は借りられない」は、名前とメッセージの検証を引き継いでいる
- `Item`・`User`: `id`・`getId()`・`setId()` を足した。コンストラクタは変えていないので、`ItemTest`・`UserTest` はそのまま通る
- `Main`: 一覧の各行の先頭に ID を出すようにし、予約 → 貸出 → 返却の流れを足した

### 設計書に無いが、この回で決めたこと（理由）
- **「今日」は引数で受け取る**（`Clock` ではなく）。第14回の原稿が「今日は引数で受け取る」「`Clock` はアプリ開発の第2回で」と言っているため。アプリ開発の `borrow(Long itemId, Long userId, LocalDate dueDate)` とは、最後の引数 `today` の分だけ形が違う
- **`ReservationService`・置き場所4クラス・例外を足した**（設計書の列挙は `Item`・`ItemStatus`・`Loan`・`Reservation`・`LoanService`）。ルール3（予約どうしの重なり）には「予約する」操作が要り、アプリ開発はそれを `ReservationService.reserve` に置いているため。置き場所は、第12回の `ItemRepository`（`Map<Long, Item>`）の形を引き継いだ
- **利用者は `User`／`AdminUser` のまま**（AUTHORING §10）。管理者かどうかは `canManageItems()` で判定する
- **返却を断る例外は `ReturnNotAllowedException`**（自作）。メッセージ「自分が借りた備品だけ返却できます」
- **予約の取消（`cancel`）と「期間が過ぎた予約」は作っていない**。`CANCELLED` は、テストの中で `setStatus` で直接入れている。開始日・終了日が空（null）のときの確認も無い（画面のフォームの話なので）
- **`ItemStatus`・`ReservationStatus` に日本語のラベルを持たせていない**（第6回の形のまま）。日本語にするのは `Main.textOf` の switch 式

### アプリ開発の配布コードと同じところ・違うところ
表は、タグ `j3-15` と見比べた結果です。`j3-16`〜`j3-22` との違いは、表の下にまとめています（どちらも `git show <タグ>:<ファイル>` で照合）。

| 項目 | ここ（`j2-18`） | アプリ開発 `j3-15` |
|---|---|---|
| パッケージ | `domain`・`repository`・`service` | 同じ（ほかに `web`・`config`） |
| `ItemNotAvailableException`・`LoanAlreadyReturnedException` | クラス名・コンストラクタの引数・メッセージが同じ | ― |
| `Loan` | `Loan(item, user, loanedAt, dueDate)`・`isReturned()`・`isOverdue(today)`・getter・`setReturnedAt` が同じ。`setId` を足している | JPA の注釈つき。ID はデータベースが付ける |
| `LoanService.borrow` | `borrow(Long itemId, Long userId, LocalDate dueDate, LocalDate today)`。予約の確認あり | `borrow(Long itemId, Long userId, LocalDate dueDate)`。今日は `Clock` から。予約の確認はまだ無い |
| `LoanService.giveBack` | `giveBack(Long loanId, User actor, LocalDate today)`。本人か管理者かを確かめる | `giveBack(Long loanId)`。だれが返すかは確かめない |
| `DEFAULT_LOAN_DAYS`・`defaultDueDate` | `defaultDueDate(LocalDate today)` | `defaultDueDate()` |
| `Item` | `Item(name, category, price, status)`（Java基礎編の形）。`category` は文字列 | `Item(name, assetCode, category)`。購入価格は無い。`Category` はクラス |
| `ItemStatus` | 値だけ | `label()` つき（利用可能・貸出中・廃棄） |
| 利用者 | `User`・`AdminUser`、`canManageItems()` | `AppUser(username, displayName, role)` |
| テスト | JUnit の `assertEquals`・`assertThrows` | AssertJ の `assertThat`・`assertThatThrownBy`。テストの名前（日本語）と確かめる値は、重なる分は同じ |
| 字下げ | 半角空白4つ | タブ |

**`j3-16`〜`j3-22` との照合**（同じリポジトリの `main` のタグ。2026-10-13 に `git show` で確認）

- `j3-16` `LoanService.borrow`: 引数は `(Long itemId, Long userId, LocalDate dueDate)`。中身の順番は、ここと同じ（状態の確認 → 期限 → `findActiveOverlapping` → 他人の予約なら `ItemReservedException` → `ON_LOAN` → 自分の予約を `FULFILLED` → 利用者を取得 → 保存）。違いは、今日を `LocalDate.now(clock)` で取ることだけ
- `j3-16` `LoanService.giveBack`: 「貸出中のときだけ利用可能に戻す」ガードが入る。ここには無い（下の「残っている穴」）
- `j3-16` `Reservation`: コンストラクタ `(item, user, startDate, endDate)`・`overlaps(from, to)`・`isActive()`・getter・`setStatus` は同じ名前。`overlaps` の中身は1つの式（`!startDate.isAfter(to) && !from.isAfter(endDate)`）で、ここは第14回の形（`if` 2つ）。結果は同じ。アプリ開発には `isExpired(today)` と `createdAt` もある（ここには無い）
- `j3-16` `ReservationStatus`: 値は同じ3つ。アプリ開発は `label()` つき（予約中・貸出済み・取消）
- `j3-16` `ReservationService`: `reserve(Long itemId, Long userId, LocalDate start, LocalDate end)`。確かめる順番とメッセージは同じ。アプリ開発にだけあるもの: 日付が空のときの「開始日と終了日を入力してください」、`cancel`・`activeOf`・`reservationsOf`
- `j3-16` `ReservationRepository.findActiveOverlapping(itemId, from, to)`: 同じ名前・同じ引数。アプリ開発は JPQL で、開始日の順
- 例外3つ（`ItemReservedException`・`ReservationOverlapException`・`InvalidReservationException`）: クラス名・コンストラクタの引数・メッセージが同じ
- `j3-18` `LoanService.giveBack(Long loanId, AppUser actor)`: 本人か管理者か（`actor.isAdmin()`）を確かめ、だめなら Spring Security の `AccessDeniedException("自分が借りた備品だけ返却できます")`。**ここの `ReturnNotAllowedException` はアプリ開発には無い**（メッセージだけ同じ）。`AppUser.isAdmin()` は `"ADMIN".equals(role)`
- `j3-22`: `borrow`・`giveBack` は `j3-18` と同じ

README の第18回の冒頭は「アプリ開発のアプリに合わせてある。変えたところもある」とし、違いは「アプリ開発へのつながり」の2つ目の表に置いています。

### 残っている穴（この回の時点）
- 返却すると、備品の状態を確かめずに「利用可能」に戻す（`LoanService.java` 82行）。貸出中に `setStatus(RETIRED)` された備品も、返却で利用可能に戻る。アプリ開発 `j3-15` と同じ穴で、アプリ開発 第16回で塞ぐ約束（AUTHORING §12）
- `Main` にはテストが無い（上の「わざと失敗させる」7）
- **途中で失敗しても巻き戻らない**: `borrow` は、状態を `ON_LOAN` に変えた（53行）後で利用者を探す（58行）。存在しない利用者の ID（99）で呼ぶと `java.util.NoSuchElementException: No value present` になり、備品は `ON_LOAN` のまま残る（仮のテストで実際に起こして確認。テストはコミットしていない）。アプリ開発 `j3-15`〜`j3-22` の `borrow` も同じ順番だが、`LoanService` に `@Transactional` が付いている（`j3-15` の21行目）ので、例外でデータベースの変更が取り消される。**教材では、この違いをアプリ開発 第15回への橋渡しに使う**（Java だけのモデルでは巻き戻らない → `@Transactional` が巻き戻す）。コードは直していない
- **今日より前の返却期限を受け付ける**: `borrow` に 10/04（今日は 10/07）を渡すと、そのまま貸出が作られ、借りた時点で `isOverdue(today)` が `true` になる（実際に起こして確認）。アプリ開発 `j3-22` の `borrow` にも、この確認は無い
- 同時に2人が借りる場合は考えていない（ルール5。アプリ開発 第21回）

### 確かめていないこと・注意
- 実際の端末の画面での日本語の表示、Mac / Linux、VS Code からの実行は、第16回・第17回と同じく確かめていない
- **`〜`（U+301C）が `?` になる**: `-Dstdout.encoding` を付けずに `java -jar` を実行し、出力を MS932 として読むと、7行目は `佐藤さん：ほかの人の予約（2026/10/10?2026/10/12）と重なるため借りられません` だった（ほかの字は正しい）。Maven の失敗の表示（`but was: <ほかの人の予約（2026/10/10?2026/10/12）…>`）でも同じ。`-Dstdout.encoding=UTF-8` を付けると `〜` が出る。上の「確かめる操作と出力」の11行は、この指定を付けたときのもの。**録画では `"-Dstdout.encoding=UTF-8"`（PowerShell では引用符で囲む）を付けるか、7行目が `?` になる前提で作る**。字はアプリ開発（`j3-16` の `ItemReservedException`）と同じなので変えていない
- アプリ開発の `@Transactional` による巻き戻りそのものは、今回は実行して確かめていない（注釈が付いていることを `git show` で確認しただけ）。原稿で言い切る前に、アプリ開発の側で一度起こして確かめる
- 動画のコード画面の1行の幅（44〜46セル）に収まらない行がある（`Main.java` の `items.save(new Item(…))`、テストの長い行など）。抜粋のために整形が要るときは、動作を変えない整形を配布コード側に入れてタグを打ち直す
