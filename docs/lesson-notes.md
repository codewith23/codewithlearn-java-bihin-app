# 原稿用メモ（Java 編 第16〜18回の中心コード・操作・出力）

動画のコード画面と資料を作る人のためのメモです。受講者向けの説明は `README.md` にあります。

- 行番号は**その回のタグの時点**のものです（例: 第17回の行番号は `git checkout j2-17` した状態）
- 各項目は「ファイル　開始行〜終了行: その範囲にある目印の文字列 — 何を見せるか」の順に書いています
- 字下げは半角空白4つです（Java 編の付録と同じ。開発編の配布コードはタブ）
- 出力とエラーの文は、制作時に実際に出したものです（Windows 11・JDK 21.0.11・Maven 3.9.16・日本語環境）。コンパイルエラーの文は、英語の環境では英語になります
- ファイルのパスは環境で変わります。メモでは `…/src/main/java/…` と略しています
- このブランチ（`j2-model`）は、開発編の配布リポジトリの中の、履歴がつながっていない別ブランチです。`main`（開発編）とは別物で、マージしません

## タグの一覧と、各回の開始タグ・終了タグ

| 回 | 題 | 開始タグ | 終了タグ |
|---|---|---|---|
| Java 編 第16回 | Maven とプロジェクト構成 | （なし。何も無いフォルダから） | `j2-16` |
| Java 編 第17回 | JUnit で確かめる | `j2-16` | `j2-17` |

---

## 第16回（j2-16）Maven とプロジェクト構成

開始: 何も無い状態（第6回の付録の `Main.java` 1ファイルを手元に持っている想定）→ 終了タグ `j2-16`。テスト 0件（`src/test/java` は空。`.gitkeep` だけ）。

### 中心になるコード
- `pom.xml` 7〜9行: `<groupId>com.example</groupId>` — プロジェクトの名前の3点（`groupId`・`artifactId`・`version`）。jar の名前 `bihin-model-0.0.1-SNAPSHOT.jar` はここから決まる
- `pom.xml` 13〜17行: `<maven.compiler.release>21` — Java 21 と UTF-8
- `pom.xml` 32〜43行: `maven-jar-plugin` — `<mainClass>com.example.bihin.Main</mainClass>`。これが無いと `java -jar` で動かない（下の「わざと失敗させる」2）
- `src/main/java/com/example/bihin/domain/Item.java` 1〜17行: `package com.example.bihin.domain;` — 1行目の `package`、クラスとコンストラクタの `public`。中身は第6回の付録と同じ
- `src/main/java/com/example/bihin/Main.java` 1〜6行: `import com.example.bihin.domain.Item;` — 別のパッケージのクラスを使う側の `import`
- `src/main/java/com/example/bihin/Main.java` 10〜21行: `List.of(` — 備品4件を作って表示。第13回の `List.of`
- `src/main/java/com/example/bihin/Main.java` 23〜29行: `return switch (status) {` — 第13回の switch 式。文言は第6回の `textOf` と同じ（利用可能・貸出中・廃棄済み）

`pom.xml` に `<dependencies>` はまだありません（第17回で JUnit を足すときに初めて書く）。プラグインの版（compiler 3.15.0・surefire 3.5.6・jar 3.5.1）は、開発編（Spring Boot 4.1.1）が使っている版に合わせています。

### 第6回の付録から変えた点（クラスの中身は同じ）
- 1クラス1ファイルにし、`com.example.bihin.domain` パッケージに置いた（`Main` だけ `com.example.bihin`）
- `domain` の型（`Item`・`ItemStatus`・`Labeled`・`User`・`AdminUser`）とコンストラクタ・メソッドに `public` を付けた
- `Main` は作り直した（第6回の `main` は15行を出す例。ここでは備品4件の表示だけ）

### 確かめる操作と出力
1. `mvnw.cmd package`（Mac / Linux は `./mvnw package`）。出力の終わりは次のとおり（`-q` を付けると、成功時は何も出ない）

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

5. `mvnw.cmd clean` のあと、`package` せずに `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar`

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
- **日本語の表示（Windows）**: `java -jar` の出力をパイプで受けると、文字コードは MS932（Shift_JIS）だった。UTF-8 として読むと `���i�ꗗ�i4���j` のように崩れ、`-Dstdout.encoding=UTF-8` を付けると正しく読めた（Git Bash 経由と、PowerShell 7 のパイプ経由の両方）。ここまでが確かめたこと。PowerShell・コマンドプロンプト・VS Code の端末の**画面に直接出したときの表示は、制作環境（画面の無い実行）では確かめられていない**。録画の前に、実際の端末で確かめる
- Mac / Linux では実行していない（`mvnw` には実行権限を付けてある: git のモード 100755）
- VS Code からの操作（設計書の「VS Code からの操作」）は、このリポジトリの側では何も用意していない。`.vscode/` は `.gitignore` に入れてある

---

## 第17回（j2-17）JUnit で確かめる

開始タグ `j2-16` → 終了タグ `j2-17`。テスト 8件（`ItemTest` 4・`UserTest` 1・`LoanServiceTest` 3）。

### 中心になるコード
- `pom.xml` 19〜27行: `<dependencies>` — 最初の依存。`junit-jupiter` 6.0.3、`<scope>test</scope>`
- `src/test/java/com/example/bihin/domain/ItemTest.java` 3〜7行: `import static org.junit.jupiter.api.Assertions.assertEquals;` — `static import`（第15回）と `@Test` の `import`
- `src/test/java/com/example/bihin/domain/ItemTest.java` 11〜21行: `void 文字列にすると名前とカテゴリと価格が並ぶ()` — 準備・実行・検証の3段（コメントつき）。`assertEquals(期待, 実際)`
- `src/test/java/com/example/bihin/service/LoanServiceTest.java` 15〜25行: `void 利用可能な備品を借りると貸出中になる()` — 状態が変わることを確かめる。3段のコメントつき
- `src/test/java/com/example/bihin/service/LoanServiceTest.java` 27〜36行: `assertThrows(` — 例外の型を確かめ、戻り値の例外からメッセージも確かめる。ラムダ式（第10回）で「あとで実行する処理」を渡している
- `src/main/java/com/example/bihin/service/LoanService.java` 9〜15行: `public void borrow(Item item)` — 確かめられる側。第9回の付録の `static void borrow(Item item)` と同じ中身
- `src/main/java/com/example/bihin/service/ItemNotAvailableException.java` 全体 — 第9回の付録と同じ（`public` を付けただけ）。メッセージ2種は開発編 `j3-15` と同じ文

3段のコメント（`// 準備`・`// 実行`・`// 検証`）を付けているのは、`ItemTest` の1件目と `LoanServiceTest` の1件目だけです。ほかは空行で区切っています。

### 設計書に無いが、この回で足したもの（理由）
- `LoanService.borrow(Item)`・`ItemNotAvailableException`・`Item.setStatus`: `assertThrows` で確かめる「自分のコードが投げる例外」が、第6回の形の `Item` には無いため。第9回で受講者が書いたものをそのまま持ってきた。**`borrow` の引数は第18回で変わる**（`borrow(Long itemId, Long userId, LocalDate dueDate)`）ので、`LoanServiceTest` は第18回で書き直しになる。`ItemTest`・`UserTest` は第18回でもそのまま通る
- JUnit は 6.0.3（設計書は「JUnit 5」）。開発編が Spring Boot 4.1.1 経由で使っている版。この回で使う `@Test`・`assertEquals`・`assertTrue`・`assertFalse`・`assertThrows` は、パッケージ名（`org.junit.jupiter.api`）も書き方も JUnit 5 と同じ。原稿では「JUnit」または「JUnit（Jupiter）」と呼ぶのが安全

### 確かめる操作と出力
1. `mvnw.cmd test`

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

2. `mvnw.cmd -q test` は、成功時は何も表示しない（失敗時だけ `[ERROR]` の行が出る）
3. `mvnw.cmd package` → `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar` の表示は第16回と同じ5行。jar の中に、テストのクラスと JUnit は入っていない（確認済み）

### わざと失敗させる操作と、実際のメッセージ
1. **期待する値を変える**: `ItemTest.java` 20行目を `assertEquals("三脚（撮影機材）8000 円", text);` にして `mvnw.cmd test`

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

この状態で `mvnw.cmd clean package` をすると、`target/` に jar ができない（確認済み）。

2. **例外を投げないようにする**: `LoanService.java` の11〜13行（`if`〜`}`）を消して `mvnw.cmd test` → `LoanServiceTest` の2件が失敗（1件目の「借りると貸出中になる」は通る）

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

3. **`@Test` を消す**: `ItemTest.java` の `ラベルは名前とカテゴリ` の上の `@Test` を消して `mvnw.cmd test` → 失敗しない。数だけが減る

```
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.111 s -- in com.example.bihin.domain.ItemTest
[INFO] Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

4. **クラスの名前を `Test` で終わらせない**: `UserTest` を `UserCheck` に変える（ファイル名も）→ `Running …UserTest` の行が出ず、`Tests run: 7`、`BUILD SUCCESS`
5. **依存を消す**: `pom.xml` の19〜27行を消して `mvnw.cmd test`

```
[ERROR] …/src/test/java/com/example/bihin/domain/ItemTest.java:[3,36] パッケージorg.junit.jupiter.apiは存在しません
[ERROR] …/src/test/java/com/example/bihin/domain/ItemTest.java:[3,1] static importはクラスとインタフェースからのみとなります
```

6. **テストを `src/main/java` に置く**: `UserTest.java` を `src/main/java/com/example/bihin/domain/` へ移して `mvnw.cmd test`

```
[ERROR] …/src/main/java/com/example/bihin/domain/UserTest.java:[3,36] パッケージorg.junit.jupiter.apiは存在しません
```

### 確かめていないこと・注意
- テストの名前（日本語）の表示は、Maven の出力をパイプで受けて確かめた。実際の端末の画面での表示は、第16回と同じ理由で確かめられていない
- VS Code のテスト用の画面（テストの横の実行ボタン）からの実行は確かめていない
- `Time elapsed` の秒数は、実行のたびに変わる
