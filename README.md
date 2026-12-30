# 備品モデル（「Java基礎編」第16〜18回の段階別コード）

備品（プロジェクター・カメラ・工具など）の貸出を、Java だけで表す小さなプロジェクトです。
Java 21 と Maven で作ります。画面もデータベースもありません。Java基礎編 第16〜18回の各回の終了状態を、git のタグで残しています。

教材の動画と、タグに切り替えたときの `README.md` では、講座を前の名前で呼んでいます。「準備編」は環境構築、「Java 編」は Java基礎編、「開発編」はアプリ開発のことです。回の番号は同じです。

**タグに切り替えたときの `README.md` は、そのタグを作った時点のままです（あとで分かった直しは入っていません）。この README（ブランチ `j2-model` の最新。切り替えたままなら `git show origin/j2-model:README.md`）と食い違うときは、教材（資料・動画）が正です。**
教材では、第16回・第17回・第18回を前編・後編に分けています。前編の終わりが、末尾に `a` の付くタグ（`j2-16a`・`j2-17a`・`j2-18a`）です。後から足したタグなので、見つからないとき（タグが足される前に複製したとき）は `git fetch --tags` を実行してください。

| タグ | 回 | 内容 |
|---|---|---|
| `j2-16a` | 第16回（前編）Maven とプロジェクト構成 — プロジェクトの形を作る | 第5〜6回のクラスを複数のファイルとパッケージに分け、`mvnw compile` でコンパイルして動かす。jar はまだ作らない |
| `j2-16` | 第16回（後編）Maven とプロジェクト構成 — jar を作って実行する | 第5〜6回のクラスを複数のファイルとパッケージに分け、jar にして実行する |
| `j2-17a` | 第17回（前編）JUnit で確かめる — 依存を足して、最初のテストを書く | JUnit を依存として足し、`Item` と利用者のテストを書く。テスト5件 |
| `j2-17` | 第17回（後編）JUnit で確かめる — 例外を確かめ、失敗の表示を読む | 「借りる」を `LoanService` に移し、例外を `assertThrows` で確かめる。テスト8件 |
| `j2-18a` | 第18回（前編）備品モデル — 予約と、期間の重なり | 貸出と予約の記録（`Loan`・`Reservation`）と、期間の重なり判定を足す。テスト11件 |
| `j2-18` | 第18回（後編）まとめ — 備品モデルを Java だけで組む | 貸出・予約のモデルとルールを作り、テストで確かめる。テスト31件 |

## 必要なもの

- JDK 21（環境構築 第3回で入れたもの）
- Maven は入れなくて構いません。同梱の `mvnw`（Maven ラッパー）が、初回に Maven 本体をダウンロードします

## コマンド

プロジェクトのフォルダ（`pom.xml` がある場所）で実行します。

| やりたいこと | Windows | Mac / Linux |
|---|---|---|
| コンパイルだけする | `.\mvnw.cmd compile` | `./mvnw compile` |
| コンパイルして jar を作る | `.\mvnw.cmd package` | `./mvnw package` |
| テストを実行する | `.\mvnw.cmd test` | `./mvnw test` |
| 作った jar を実行する | `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar` | 同じ |
| 作ったものを消す | `.\mvnw.cmd clean` | `./mvnw clean` |

- Windows は、PowerShell でもコマンドプロンプトでも `.\mvnw.cmd package` と、先頭に `.\` を付けて打ちます（PowerShell では、付けないと実行されない）
- 初回は Maven 本体とプラグインをダウンロードするので、時間がかかります

## 回の切り替え

```
git checkout j2-16a     ← 第16回 前編の終了状態（＝後編の開始状態）
git checkout j2-16      ← 第16回 後編の終了状態（＝第17回 前編の開始状態）
git checkout j2-17a     ← 第17回 前編の終了状態（＝後編の開始状態）
git checkout j2-17      ← 第17回 後編の終了状態（＝第18回 前編の開始状態）
git checkout j2-18a     ← 第18回 前編の終了状態（＝後編の開始状態）
git checkout j2-18      ← 第18回 後編の終了状態
```

自分で手を入れたあとに別の回へ移るときは、先に `git stash` か別ブランチへのコミットで退避してください。
`git checkout j2-16a` で「タグが見つからない」と出るときは、`git fetch --tags` を実行してからもう一度試します（`j2-16a`・`j2-17a`・`j2-18a` は後から足したタグ）。

## フォルダの構成

```
pom.xml                          プロジェクトの設定（名前・Java の版・jar の作り方）
mvnw / mvnw.cmd / .mvn/          Maven ラッパー
src/main/java/                   アプリのコード
  com/example/bihin/Main.java
  com/example/bihin/domain/      備品・利用者・貸出・予約などの「もの」を表すクラス
  com/example/bihin/repository/  置き場所（保存と取り出し）。第18回から
  com/example/bihin/service/     業務のルール（借りる・返す・予約する）と、その例外
src/test/java/                   テストのコード。確かめる相手と同じパッケージに置く
target/                          Maven が作るフォルダ（.class と jar）。git には入れない
```

- フォルダの並びとパッケージ名は同じにします。`com/example/bihin/domain/Item.java` の1行目は `package com.example.bihin.domain;` です
- `src/main/java`・`src/test/java` という置き場所は Maven の決まりです。この場所に置けば、設定を書かなくても Maven が見つけます

---

## 第16回（j2-16）Maven とプロジェクト構成

開始状態: 前編は何も無いフォルダ（第6回の付録の `Main.java` 1ファイルが手元にある状態）。後編は `j2-16a`（前編の終わり）。

教材では、第16回を前編（何も無いフォルダ → `j2-16a`）と後編（`j2-16a` → `j2-16`）の2回に分けています。`j2-16a` は、`j2-16` から `pom.xml` の `<build>`（プラグインの版と、jar の最初に動かすクラス）だけを除いた状態です。`.\mvnw.cmd compile`（Mac / Linux は `./mvnw compile`）が通り、`java -cp target/classes com.example.bihin.Main` で備品一覧の5行が出ます。`package` も成功しますが、`java -jar` は「メイン・マニフェスト属性がありません」になります（後編で `<build>` を足すと動きます）。テストは前編・後編とも0件。タグ `j2-16a` が見つからないとき（タグが足される前に複製したとき）は、`git fetch --tags` を実行します。タグ `j2-16a` の時点の README には、この説明がありません（先頭の README は `git show origin/j2-model:README.md` で読めます）。

### この回で変えた箇所

第6回までは、すべてのクラスを `Main.java` 1ファイルに書いていました。この回で、1クラス1ファイルに分けます。クラスの中身は第6回の付録と同じです。

| ファイル | 内容 |
|---|---|
| `pom.xml` | 前編（`j2-16a`）: `groupId`（`com.example`）・`artifactId`（`bihin-model`）・Java 21・文字コード UTF-8。後編（`j2-16`）: `<build>` を足す（プラグインの版と、jar の起動クラス `com.example.bihin.Main`） |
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

1. `.\mvnw.cmd package`（Mac / Linux は `./mvnw package`）を実行する。最後のほうに `BUILD SUCCESS` と出る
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
| `Error: Unable to access jarfile target/bihin-model-0.0.1-SNAPSHOT.jar` | まだ `package` していない（または `clean` した直後）。あるいは、別のフォルダで実行している | 先に `.\mvnw.cmd package`。`pom.xml` があるフォルダで実行する |
| PowerShell で、先頭の `.\` を付けずに `mvnw.cmd package` と打つと、`用語 'mvnw.cmd' は、コマンドレット、関数、スクリプト ファイル、または実行可能プログラムの名前として認識されません。`（PowerShell 7 系の文。Windows に最初から入っている 5.1 では「…または操作可能なプログラムの名前として認識されません。」と、言い回しが少し違う） | PowerShell は、今いるフォルダのファイルを、名前だけでは実行しない | `.\mvnw.cmd package` と、先頭に `.\` を付ける |
| `compile` は `BUILD SUCCESS` なのに、`No sources to compile` と出て `target` ができない（`src/main/java` フォルダはあるが中が空のときは、`Nothing to compile - all classes are up to date.` と出て、`target` はできる） | コードが `src/main/java` の下に無い | フォルダの並びを `src/main/java/com/example/bihin/…` に直す |
| `java -cp target/classes com.example.bihin.Main` で `エラー: メイン・クラスcom.example.bihin.Mainを検出およびロードできませんでした` | まだ `compile` していない・`clean` した直後・`compile` が失敗した後・別のフォルダで実行した | `pom.xml` のあるフォルダで `compile` を成功させてから実行する |
| `package` が失敗した（`BUILD FAILURE`）のに、`java -jar` で前と同じ5行が出る | 前に作った jar が `target` に残っている | jar ができたかどうかは、`package` の `BUILD SUCCESS` で確かめる |
| `The goal you specified requires a project to execute but there is no POM in this directory` | `pom.xml` が無いフォルダ（`src` の中など）で `mvnw` を実行した | `pom.xml` があるフォルダへ移動する |
| 実行結果の日本語が `���i�ꗗ�i4���j` のように崩れる | Windows で、出力を UTF-8 として読む端末（Git Bash など）を使っている。Java は Windows の文字コードで出力している | `java "-Dstdout.encoding=UTF-8" -jar target/bihin-model-0.0.1-SNAPSHOT.jar` と、出力の文字コードを指定する（`-D…` は引用符で囲む。PowerShell は、囲まないと `.` の所で引数を切ってしまう） |
| 動画と自分のコードが違う | 手入力や AI の出力のずれ | `git checkout j2-16` で、この回の終了状態に戻せる |

---

## 第17回（j2-17）JUnit で確かめる

開始状態: `j2-16`。

教材では、第17回を前編（`j2-16` → `j2-17a`）と後編（`j2-17a` → `j2-17`）の2回に分けています。`j2-17a` は、`j2-16` に `pom.xml` の JUnit の依存と、`domain` の `ItemTest.java`・`UserTest.java` を足した状態です。`.\mvnw.cmd test`（Mac / Linux は `./mvnw test`）で `Tests run: 5, Failures: 0, Errors: 0, Skipped: 0`。後編で、`Item.java` の `setStatus`・`service/ItemNotAvailableException.java`・`service/LoanService.java`・`src/test/java/…/service/LoanServiceTest.java` を足すと8件になります。タグ `j2-17a` が見つからないとき（タグが足される前に複製したとき）は、`git fetch --tags` を実行します。タグ `j2-17a` の時点の README は `j2-17` と同じで、この説明はありません（先頭の README は `git show origin/j2-model:README.md` で読めます）。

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

- JUnit の版は 6.0.3 です。アプリ開発（Spring Boot 4.1）が使う版に合わせています。`@Test`・`assertEquals`・`assertThrows` の書き方は JUnit 5 と同じです
- テストのコードは `src/test/java` に、確かめる相手と同じパッケージで置きます（`domain/Item.java` のテストは `src/test/java/com/example/bihin/domain/ItemTest.java`）

### テストの書き方の決まり（このプロジェクトの方針）

- クラスの名前は「確かめる相手 + `Test`」（`ItemTest`）。Maven は、名前が `Test` で終わるクラスをテストとして探します
- メソッドの名前は、日本語で「何をしたら、どうなるか」を書く（`貸出中の備品は借りられない`）。失敗したときに、この名前がそのまま表示されます。アプリ開発の配布コードも同じ方針です
- 中身は、準備 → 実行 → 検証 の3段に分け、空行で区切る
- `assertEquals(期待する値, 実際の値)` の順で書く。逆にしても合否は同じですが、失敗したときの表示（`expected`／`but was`）が逆になります

### 確認手順

1. `.\mvnw.cmd test`（Mac / Linux は `./mvnw test`）を実行する。終わりのほうに次のように出る

```
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] BUILD SUCCESS
```

2. `.\mvnw.cmd package` でも、jar を作る前にテストが動く。テストが1件でも失敗すると、jar は作られない
3. `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar` の表示は、第16回と同じ5行

### わざと失敗させて読む

`ItemTest.java` の20行目の期待する値を、`"三脚（撮影機材）8000 円"`（`円` の前に空白）に変えて、`.\mvnw.cmd test` を実行します。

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
| `.\mvnw.cmd package` をしたのに jar ができない | テストが失敗している（`BUILD FAILURE`）。`package` は、テストが通ってから jar を作る | 失敗したテストを直してから、もう一度 `package` |
| 動画と自分のコードが違う | 手入力や AI の出力のずれ | `git checkout j2-17` で、この回の終了状態に戻せる |

---

## 第18回（j2-18）まとめ — 備品モデルを Java だけで組む

開始状態: `j2-17`。

教材では、第18回を前編（`j2-17` → `j2-18a`）と後編（`j2-18a` → `j2-18`）の2回に分けています。`j2-18a` は、`j2-17` に `domain` の変更（`Item`・`User` の ID、`Loan`・`ReservationStatus`・`Reservation`）と、テスト `ReservationTest`（3件）を足した状態です。テストは11件（第17回は8件、後編の終わりは31件）。`repository`・`service`・`Main.java` は第17回のままなので、`java -jar` の表示は第17回と同じ5行です。前編で自分で書くのは `Reservation.java` と `ReservationTest.java`、後編の中心は `LoanService.java` です。タグ `j2-18a` が見つからないとき（タグが足される前に複製したとき）は、`git fetch --tags` を実行します。タグ `j2-17`・`j2-18a` の時点の README には、この第18回の節がありません（先頭の README は `git show origin/j2-model:README.md` で読めます）。

貸出と予約のルールを、Java だけで組み立てます。画面もデータベースもありません。業務のルールと、主なクラス・メソッドの名前、例外のメッセージは、アプリ開発のアプリに合わせてあります。Java だけで作るために変えたところもあります（この回の最後の「アプリ開発へのつながり」に、違いの表があります）。

### この回で変えた箇所

| パッケージ | ファイル | 内容 |
|---|---|---|
| `domain` | `Loan.java`（新規） | 貸出の記録。誰が・何を・いつ借りて・いつまで。`isReturned()`・`isOverdue(today)` |
| `domain` | `Reservation.java`・`ReservationStatus.java`（新規） | 予約の記録と状態（`ACTIVE`・`FULFILLED`・`CANCELLED`）。`overlaps(from, to)` は第14回の重なり判定 |
| `domain` | `Item.java`・`User.java` | ID（`getId`・`setId`）を足した。ほかは第17回のまま |
| `repository`（新規） | `ItemRepository`・`UserRepository`・`LoanRepository`・`ReservationRepository` | 置き場所。メモリ上の `Map`／`List` に入れ、保存するときに ID を付ける。第12回の `ItemRepository` の続き |
| `service` | `LoanService.java` | `borrow`（借りる）と `giveBack`（返す）。第17回の `borrow(Item)` を、ID と日付を受け取る形に作り直した |
| `service` | `ReservationService.java`（新規） | `reserve`（予約する） |
| `service` | 例外5つ（新規） | `ItemReservedException`・`ReservationOverlapException`・`InvalidReservationException`・`LoanAlreadyReturnedException`・`ReturnNotAllowedException` |
| ― | `Main.java` | 予約 → 貸出 → 返却を、ひととおり動かす |
| テスト | `LoanServiceTest`（書き直し）・`ReservationServiceTest`・`ReservationTest`・`LoanTest`（新規） | 業務ルールをテストで確かめる。`ItemTest`・`UserTest` は第17回のまま |

3つのパッケージの役目は、次のとおりです。呼び出しの向きは `service` → `repository` → `domain` の一方向です。

| パッケージ | 役目 |
|---|---|
| `domain` | 業務の「もの」（備品・利用者・貸出・予約）。自分のことだけを知っている |
| `repository` | 置き場所。保存と取り出しだけをする。ルールは書かない |
| `service` | 業務のルール。「借りられるのは利用可能なときだけ」などを、ここで守る |

### 「今日」は引数で受け取る

`borrow`・`giveBack`・`reserve` は、最後の引数で今日の日付（`LocalDate today`）を受け取ります。中で `LocalDate.now()` を呼ぶと、実行した日で結果が変わり、テストで確かめられないためです（第14回）。テストでは、今日を 2026/10/07 に固定して渡しています。

### 業務ルールと、確かめているテスト

| ルール | 守っている場所 | 確かめているテスト |
|---|---|---|
| 1. 借りられるのは `AVAILABLE` の備品だけ | `LoanService.borrow` の最初の `if` | `LoanServiceTest` の「ルール1」の4件 |
| 2. 借りる期間（今日〜返却期限）が他人の予約中の予約と重なるときは借りられない。自分の予約なら借りられ、その予約は `FULFILLED` になる | `LoanService.borrow` の2つの `for` | `LoanServiceTest` の「ルール2」の4件 |
| 3. 同じ備品の予約中の予約どうしは、期間が重ならない | `ReservationService.reserve`、`Reservation.overlaps` | `ReservationServiceTest` の「ルール3」の5件、`ReservationTest` の3件 |
| 4. 返却は借りた本人か管理者だけ。返却済みの貸出は、もう一度返却できない | `LoanService.giveBack` の2つの `if` | `LoanServiceTest` の「ルール4」の4件 |

「2人が同時に同じ備品を借りようとしたとき」のルールは、ここでは扱いません（アプリ開発 第21回）。

期間は、開始日も終了日も含めます。前の予約の終了日と、次の予約の開始日が同じ日なら、重なりです（第14回と同じ決め方）。

### この回で初めて出てくる書き方

- `@BeforeEach`: テストのクラスの中で、各テストの前に毎回動くメソッドに付ける。準備が同じテストが並ぶときに、準備を1か所にまとめられる
- `public static final int DEFAULT_LOAN_DAYS = 7;`: 変わらない値（定数）に名前を付ける書き方。`7` と直接書くより、意味が伝わる
- `orElseThrow()`: 引数なしの形。`Optional` が空なら `NoSuchElementException` を投げる（第12回で書いた `orElseThrow(() -> new NoSuchElementException(…))` の短い形。Java 10 から）

### 確認手順

1. `.\mvnw.cmd test`（Mac / Linux は `./mvnw test`）で、`Tests run: 31, Failures: 0, Errors: 0, Skipped: 0` と `BUILD SUCCESS` が出る
2. `.\mvnw.cmd package` のあと、`java -jar target/bihin-model-0.0.1-SNAPSHOT.jar` を実行すると、次の11行が出る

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

`Main.java` は、今日を 2026/10/07 に決めて動かしているので、いつ実行しても同じ結果になります。行の先頭の数字は、保存したときに付いた ID です。

### わざと失敗させて読む

`LoanService.borrow` には「状態を確かめてから変える。この順番を崩さない」というコメントがあります。順番を崩すと何が起きるかを、テストで確かめます。

`LoanService.java` の53行目 `item.setStatus(ItemStatus.ON_LOAN);` を、44行目 `LocalDate due = …` の前（予約を確かめる前）へ移して、`.\mvnw.cmd test` を実行します。

```
[ERROR] Failures:
[ERROR]   LoanServiceTest.他人の予約と重なる期間は借りられない:107 expected: <AVAILABLE> but was: <ON_LOAN>
[ERROR] Tests run: 31, Failures: 1, Errors: 0, Skipped: 0
```

例外は投げられているので、`assertThrows` は通ります。失敗したのは、その後の「借りられなかったのだから、備品は利用可能のままのはず」という検証です。確かめる前に状態を変えると、断ったのに「貸出中」になった備品が残ります。確かめたら、行を元の位置に戻します（`git checkout j2-18 -- src/main` でも戻せます）。

### 想定失敗と復帰

どれも、制作時に実際に起こして確かめたものです。

| 症状 | 原因 | 復帰 |
|---|---|---|
| `LoanServiceTest.java:[13,31] クラス com.example.bihin.service.LoanServiceのコンストラクタ LoanServiceは指定された型に適用できません`／`理由: 実引数リストと仮引数リストの長さが異なります` | `LoanService` を作り直したのに、`LoanServiceTest` が第17回のまま（前編のテストを一度動かした後で `LoanService.java` を書き、`compile` を先に済ませてから `test` を実行した場合は、コンパイルエラーではなく、テストの実行時エラー3件として出る: `LoanServiceTest.<init>:13 NoSuchMethod …` と `Tests run: 11, Failures: 0, Errors: 3`） | テストも新しい形に書き直す。`git checkout j2-18 -- src/test` で、この回のテストを取り込める |
| `ReservationTest.期間の一部が重なれば重なりと判定する:19 expected: <true> but was: <false>` と `ReservationServiceTest.期間が重なる予約はできない:62 Expected …ReservationOverlapException to be thrown, but nothing was thrown.` | `Reservation.overlaps` で、終了日と開始日が同じ日を「重ならない」にしている（`endDate.isBefore(from)` を `!endDate.isAfter(from)` と書いた場合）。前編（`j2-18a`）の時点では、失敗するのは `ReservationTest` の1件だけ（`Tests run: 11, Failures: 1`） | 同じ日は重なり。`isBefore` は、同じ日だと `false` になる |
| `Reservation.java:[13,13] シンボルを見つけられません` | `ReservationStatus.java` を先に置いていない | `domain` の4ファイル（`Item`・`User`・`Loan`・`ReservationStatus`）を先に取り込む |
| `ReservationTest.java:[3,36] パッケージorg.junit.jupiter.apiは存在しません` | テストを `src/main` の側に置いている | `src/test/java/com/example/bihin/domain/` へ移す |
| `LoanServiceTest.他人の予約と重なる期間は借りられない:102 Expected …ItemReservedException to be thrown, but nothing was thrown.` | `borrow` で、重なる予約を確かめる `for` が無い | 1つ目の `for`（他人の予約なら例外）を戻す |
| `LoanServiceTest.他人が借りた備品は返却できない:169 Expected …ReturnNotAllowedException to be thrown, but nothing was thrown.` | `giveBack` で、本人か管理者かを確かめていない | `if (!mine && !actor.canManageItems())` を戻す |
| `LoanServiceTest.二重に返却はできない:158 Expected …LoanAlreadyReturnedException to be thrown, but nothing was thrown.` | `giveBack` で、返却済みかどうかを確かめていない | `if (loan.isReturned())` を戻す |
| テストで `NullPointerException: Cannot invoke "com.example.bihin.domain.Item.getId()" because "this.item" is null` | `setUp` に `@BeforeEach` が付いていないので、準備が動かず、`item` が空（null）のまま | `@BeforeEach` を付ける |
| `java -jar` で `Exception in thread "main" java.util.NoSuchElementException: No value present`／`at …ReservationService.reserve(ReservationService.java:32)`。一覧の ID が `null 三脚…` になっている | 備品を `items.save(…)` で保存していない。ID が付かず、置き場所から探しても見つからない | `new Item(…)` を `items.save(…)` で包む |
| `java -jar` の7行目が `ほかの人の予約（2026/10/10?2026/10/12）…` と、`〜` が `?` になる。テストの失敗の表示でも同じ | 日本語の Windows では、Java は出力を Windows の文字コード（MS932）にする。`〜` は、その文字コードに無い字なので `?` に置き換わる。ほかの日本語は正しく出る。プログラムの中の文字は正しく、表示だけの問題 | `java "-Dstdout.encoding=UTF-8" -jar target/bihin-model-0.0.1-SNAPSHOT.jar` と、出力の文字コードを指定する（`-D…` は引用符で囲む。PowerShell は、囲まないと `.` の所で引数を切ってしまう）（UTF-8 を表示できる端末で）。メッセージの字はアプリ開発と同じなので、変えない |
| 動画と自分のコードが違う | 手入力や AI の出力のずれ | `git checkout j2-18` で、この回の終了状態に戻せる |

### アプリ開発へのつながり

アプリ開発では、このモデルを Spring Boot のアプリの中へ写していきます。業務のルールと例外のメッセージは変わりません。変わるのは、まわりの仕組みと、一部のメソッドの名前や形です（下の「名前や形が、アプリ開発と違うところ」）。

| ここ（Java基礎編 第18回） | アプリ開発 |
|---|---|
| 置き場所はメモリ上の `Map`／`List`。プログラムを終えると消える | データベースに保存する（第8回から） |
| 今日の日付は、メソッドの引数で受け取る | 「今日」を教えてくれる部品（`Clock`）を、サービスが持つ（第2回・第15回） |
| `new LoanService(…)` と、自分で組み立てる | Spring が組み立てて渡してくれる（第2回） |
| 利用者は `User`、管理者は子クラスの `AdminUser` | 利用者は `AppUser` の1クラス。管理者かどうかは、権限の値で区別する（第14回・第18回） |
| 備品は名前・カテゴリ・購入価格・状態 | 管理番号（`PJ-001` など）と備考を持つ。カテゴリは別のクラスになる（第14回） |
| 結果は `Main` の表示とテストで確かめる | 画面から操作する（貸出と返却は第15回、予約は第16回） |

#### 名前や形が、アプリ開発と違うところ

ルールとメッセージは同じですが、次の点はアプリ開発と形が違います。アプリ開発の列は、配布コードのタグで確かめたものです。

| 項目 | ここ（Java基礎編 第18回） | アプリ開発 |
|---|---|---|
| 借りる | `borrow(itemId, userId, dueDate, today)` | `borrow(itemId, userId, dueDate)`。今日は `Clock` から取る（第15回） |
| 返す | `giveBack(loanId, actor, today)`。`actor` は `User` | 第15回は `giveBack(loanId)`。第18回で `giveBack(loanId, actor)` になり、`actor` は `AppUser` |
| 返せない人が返そうとしたとき | 自作の `ReturnNotAllowedException` | Spring Security が用意している `AccessDeniedException`（第18回）。メッセージ「自分が借りた備品だけ返却できます」は同じ |
| 管理者かどうか | `AdminUser` の `canManageItems()` | `AppUser` の `isAdmin()`（権限の値が `ADMIN` かどうか。第18回） |
| 返却したときの状態 | いつでも「利用可能」に戻す | 「貸出中」のときだけ「利用可能」に戻す（第16回。廃棄済みの備品を戻さないため） |
| 予約 | `reserve` だけ | `reserve` のほかに、取消（`cancel`）と一覧がある（第16回） |
| 状態の日本語 | `Main` の switch 式で変える | `ItemStatus`・`ReservationStatus` が `label()` を持つ |

#### 途中で失敗したとき

`borrow` は、備品の状態を「貸出中」に変えた後で、利用者を探します。存在しない利用者の ID を渡すと、`NoSuchElementException` で止まり、**備品だけが「貸出中」のまま残ります**（制作時に確かめました: 例外 `No value present` の後、備品の状態は `ON_LOAN`）。Java だけのモデルでは、途中で失敗しても、それまでに変えたものは巻き戻りません。

アプリ開発の `borrow` も、同じ順番で書かれています。違うのは、`LoanService` に `@Transactional` が付いていることです（第15回）。途中で例外が起きると、その処理の中でデータベースに加えた変更が、まとめて取り消されます。「途中で失敗したら、全部なかったことにする」仕組みを、アプリ開発で手に入れます。
