# 備品モデル（Java実践編 Java 編 第16〜18回の段階別コード）

備品（プロジェクター・カメラ・工具など）の貸出を、Java だけで表す小さなプロジェクトです。
Java 21 と Maven で作ります。画面もデータベースもありません。Java 編 第16〜18回の各回の終了状態を、git のタグで残しています。

| タグ | 回 | 内容 |
|---|---|---|
| `j2-16` | 第16回 Maven とプロジェクト構成 | 第5〜6回のクラスを複数のファイルとパッケージに分け、jar にして実行する |
| `j2-17` | 第17回 JUnit で確かめる | JUnit を足し、`Item` と「借りる」のルールをテストで確かめる |

## 必要なもの

- JDK 21（準備編 第2回で入れたもの）
- Maven は入れなくて構いません。同梱の `mvnw`（Maven ラッパー）が、初回に Maven 本体をダウンロードします

## コマンド

プロジェクトのフォルダ（`pom.xml` がある場所）で実行します。

| やりたいこと | Windows | Mac / Linux |
|---|---|---|
| コンパイルして jar を作る | `mvnw.cmd package` | `./mvnw package` |
| テストを実行する | `mvnw.cmd test` | `./mvnw test` |
| 作った jar を実行する | `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar` | 同じ |
| 作ったものを消す | `mvnw.cmd clean` | `./mvnw clean` |

- PowerShell では `.\mvnw.cmd package` と、先頭に `.\` を付けます
- 初回は Maven 本体とプラグインをダウンロードするので、時間がかかります

## 回の切り替え

```
git checkout j2-16      ← 第16回の終了状態（＝第17回の開始状態）
git checkout j2-17      ← 第17回の終了状態（＝第18回の開始状態）
```

自分で手を入れたあとに別の回へ移るときは、先に `git stash` か別ブランチへのコミットで退避してください。

## フォルダの構成

```
pom.xml                          プロジェクトの設定（名前・Java の版・jar の作り方）
mvnw / mvnw.cmd / .mvn/          Maven ラッパー
src/main/java/                   アプリのコード
  com/example/bihin/Main.java
  com/example/bihin/domain/      備品・利用者などの「もの」を表すクラス
  com/example/bihin/service/     業務のルール（借りる など）と、その例外
src/test/java/                   テストのコード。確かめる相手と同じパッケージに置く
target/                          Maven が作るフォルダ（.class と jar）。git には入れない
```

- フォルダの並びとパッケージ名は同じにします。`com/example/bihin/domain/Item.java` の1行目は `package com.example.bihin.domain;` です
- `src/main/java`・`src/test/java` という置き場所は Maven の決まりです。この場所に置けば、設定を書かなくても Maven が見つけます

---

## 第16回（j2-16）Maven とプロジェクト構成

開始状態: 何も無いフォルダ（第6回の付録の `Main.java` 1ファイルが手元にある状態）。

### この回で変えた箇所

第6回までは、すべてのクラスを `Main.java` 1ファイルに書いていました。この回で、1クラス1ファイルに分けます。クラスの中身は第6回の付録と同じです。

| ファイル | 内容 |
|---|---|
| `pom.xml` | `groupId`（`com.example`）・`artifactId`（`bihin-model`）・Java 21・文字コード UTF-8・jar の起動クラス（`com.example.bihin.Main`） |
| `domain/Item.java` | 備品。第6回の `Item` |
| `domain/ItemStatus.java` | 備品の状態。`AVAILABLE`・`ON_LOAN`・`RETIRED` |
| `domain/Labeled.java` | `label()` を持つ、という約束（インターフェース） |
| `domain/User.java`・`domain/AdminUser.java` | 利用者と管理者。第6回の形 |
| `Main.java` | 備品4件を作って表示する |
| `.gitignore` | `target/` を git に入れない |

1ファイルのときと違う点は3つです。

1. 各ファイルの1行目に `package` を書く（第15回）
2. 別のパッケージから使うクラス・コンストラクタ・メソッドに `public` を付ける。第6回までは付けていなかったので、`domain` の中のクラスに足しています
3. 別のパッケージのクラスを使う側（`Main.java`）に `import` を書く

`Main.java` では、第13回の書き方（`List.of` と switch 式）を使っています。演習エリア（Java 8）では書けなかったものです。

### 確認手順

1. `mvnw.cmd package`（Mac / Linux は `./mvnw package`）を実行する。最後のほうに `BUILD SUCCESS` と出る
2. `target/` に `bihin-model-0.0.1-SNAPSHOT.jar` ができている。名前は `pom.xml` の `artifactId` と `version` をつないだもの
3. `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar` を実行すると、次の5行が出る

```
備品一覧（4件）
プロジェクター（映像機器）48000円：貸出中
デジタルカメラ（撮影機材）65000円：貸出中
電動ドライバー（工具）12000円：利用可能
三脚（撮影機材）8000円：利用可能
```

### 想定失敗と復帰

どれも、制作時に実際に起こして確かめたものです（Windows 11・JDK 21・日本語環境）。コンパイルエラーの文は、英語の環境では英語で出ます（例: `cannot find symbol`）。`[10,14]` は「10行目の14文字目」です。

| 症状 | 原因 | 復帰 |
|---|---|---|
| `Main.java:[10,14] シンボルを見つけられません`／`シンボル: クラス Item` | `Main.java` に `import com.example.bihin.domain.Item;` が無い | `import` を足す |
| `…ItemのItem(…)はpublicではありません。パッケージ外からはアクセスできません` | `Item` のコンストラクタ（またはメソッド）に `public` が無い | 別のパッケージから呼ぶものに `public` を付ける |
| `ItemStatus.java:[4,8] クラスcom.example.bihin.model.ItemStatusが重複しています`／`ファイルにクラスcom.example.bihin.domain.ItemStatusが含まれていません` | ファイルの1行目の `package` が、置いてあるフォルダと合っていない（例は `domain` フォルダのファイルに `package com.example.bihin.model;` と書いた場合） | 1行目をフォルダの並びに合わせる |
| `target/bihin-model-0.0.1-SNAPSHOT.jarにメイン・マニフェスト属性がありません` | `pom.xml` の `maven-jar-plugin` に `mainClass` の設定が無い | `pom.xml` の `<configuration>`〜`</configuration>` を戻して、もう一度 `package` |
| `Error: Unable to access jarfile target/bihin-model-0.0.1-SNAPSHOT.jar` | まだ `package` していない（または `clean` した直後）。あるいは、別のフォルダで実行している | 先に `mvnw.cmd package`。`pom.xml` があるフォルダで実行する |
| PowerShell で `mvnw.cmd package` と打つと、`用語 'mvnw.cmd' は、コマンドレット、関数、スクリプト ファイル、または実行可能プログラムの名前として認識されません。` | PowerShell は、今いるフォルダのファイルを、名前だけでは実行しない | `.\mvnw.cmd package` と、先頭に `.\` を付ける。コマンドプロンプトでは `mvnw.cmd package` のままで動く |
| `The goal you specified requires a project to execute but there is no POM in this directory` | `pom.xml` が無いフォルダ（`src` の中など）で `mvnw` を実行した | `pom.xml` があるフォルダへ移動する |
| 実行結果の日本語が `���i�ꗗ�i4���j` のように崩れる | Windows で、出力を UTF-8 として読む端末（Git Bash など）を使っている。Java は Windows の文字コードで出力している | `java -Dstdout.encoding=UTF-8 -jar target/bihin-model-0.0.1-SNAPSHOT.jar` と、出力の文字コードを指定する |
| 動画と自分のコードが違う | 手入力や AI の出力のずれ | `git checkout j2-16` で、この回の終了状態に戻せる |

---

## 第17回（j2-17）JUnit で確かめる

開始状態: `j2-16`。

### この回で変えた箇所

| ファイル | 内容 |
|---|---|
| `pom.xml` | `<dependencies>` に JUnit（`junit-jupiter` 6.0.3）を足した。`<scope>test</scope>` なので、テストのときだけ使われる |
| `domain/Item.java` | 状態を変える `setStatus` を足した（第9回で足したもの） |
| `service/ItemNotAvailableException.java` | 利用可能でない備品を借りようとしたときの例外。第9回のもの |
| `service/LoanService.java` | `borrow(Item item)`。第9回で `Main` に書いた `borrow` を、クラスに移した |
| `src/test/java/…/domain/ItemTest.java` | `Item` のテスト4件 |
| `src/test/java/…/domain/UserTest.java` | 利用者のテスト1件 |
| `src/test/java/…/service/LoanServiceTest.java` | 「借りる」のテスト3件。例外を `assertThrows` で確かめる |

- JUnit の版は 6.0.3 です。開発編（Spring Boot 4.1）が使う版に合わせています。`@Test`・`assertEquals`・`assertThrows` の書き方は JUnit 5 と同じです
- テストのコードは `src/test/java` に、確かめる相手と同じパッケージで置きます（`domain/Item.java` のテストは `src/test/java/com/example/bihin/domain/ItemTest.java`）

### テストの書き方の決まり（このプロジェクトの方針）

- クラスの名前は「確かめる相手 + `Test`」（`ItemTest`）。Maven は、名前が `Test` で終わるクラスをテストとして探します
- メソッドの名前は、日本語で「何をしたら、どうなるか」を書く（`貸出中の備品は借りられない`）。失敗したときに、この名前がそのまま表示されます。開発編の配布コードも同じ方針です
- 中身は、準備 → 実行 → 検証 の3段に分け、空行で区切る
- `assertEquals(期待する値, 実際の値)` の順で書く。逆にしても合否は同じですが、失敗したときの表示（`expected`／`but was`）が逆になります

### 確認手順

1. `mvnw.cmd test`（Mac / Linux は `./mvnw test`）を実行する。終わりのほうに次のように出る

```
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] BUILD SUCCESS
```

2. `mvnw.cmd package` でも、jar を作る前にテストが動く。テストが1件でも失敗すると、jar は作られない
3. `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar` の表示は、第16回と同じ5行

### わざと失敗させて読む

`ItemTest.java` の20行目の期待する値を、`"三脚（撮影機材）8000 円"`（`円` の前に空白）に変えて、`mvnw.cmd test` を実行します。

```
[ERROR] Tests run: 4, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 0.113 s <<< FAILURE! -- in com.example.bihin.domain.ItemTest
[ERROR] com.example.bihin.domain.ItemTest.文字列にすると名前とカテゴリと価格が並ぶ -- Time elapsed: 0.062 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <三脚（撮影機材）8000 円> but was: <三脚（撮影機材）8000円>
	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:158)
	（中略）
	at com.example.bihin.domain.ItemTest.文字列にすると名前とカテゴリと価格が並ぶ(ItemTest.java:20)
```

```
[ERROR] Failures:
[ERROR]   ItemTest.文字列にすると名前とカテゴリと価格が並ぶ:20 expected: <三脚（撮影機材）8000 円> but was: <三脚（撮影機材）8000円>
[ERROR] Tests run: 8, Failures: 1, Errors: 0, Skipped: 0
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
```

読む順番は次のとおりです。

1. 終わりのほうの `Failures:` の下の1行を見る。「どのテストの（`ItemTest.文字列にすると…`）、何行目で（`:20`）、何を期待して（`expected`）、実際は何だったか（`but was`）」が1行に入っています
2. `expected` と `but was` を見比べる。ここでは、`円` の前の空白だけが違います
3. 直すのがテストの側か、アプリのコードの側かを決める。今回はテストの期待する値を変えたので、テストを元に戻します

確かめたら、20行目を元に戻します（`git checkout j2-17 -- src/test` でも戻せます）。

### 想定失敗と復帰

どれも、制作時に実際に起こして確かめたものです。

| 症状 | 原因 | 復帰 |
|---|---|---|
| `Expected com.example.bihin.service.ItemNotAvailableException to be thrown, but nothing was thrown.` | `assertThrows` で確かめた処理が、例外を投げなかった（`LoanService.borrow` の `if`〜`throw` を消した場合） | アプリのコードの側で、例外を投げる条件を見直す |
| テストは通るのに、`Tests run:` の数が1つ少ない（8 → 7） | テストのメソッドに `@Test` が付いていない。付いていないメソッドは、エラーにならず、ただ実行されない | `@Test` を付ける。数が合っているかを毎回見る |
| テストは通るのに、あるクラスのテストが1件も実行されない（`Running …UserTest` の行が出ない） | テストのクラスの名前が `Test` で終わっていない（`UserCheck` など） | クラスとファイルの名前を `UserTest` のように直す |
| `ItemTest.java:[3,36] パッケージorg.junit.jupiter.apiは存在しません` | `pom.xml` に JUnit の `<dependency>` が無い | `<dependencies>` を戻す |
| `src/main/java/…/UserTest.java:[3,36] パッケージorg.junit.jupiter.apiは存在しません` | テストのファイルを `src/main/java` に置いた。JUnit は `scope` が `test` なので、`src/test/java` のコードからしか使えない | ファイルを `src/test/java` の同じパッケージへ移す |
| `mvnw.cmd package` をしたのに jar ができない | テストが失敗している（`BUILD FAILURE`）。`package` は、テストが通ってから jar を作る | 失敗したテストを直してから、もう一度 `package` |
| 動画と自分のコードが違う | 手入力や AI の出力のずれ | `git checkout j2-17` で、この回の終了状態に戻せる |
