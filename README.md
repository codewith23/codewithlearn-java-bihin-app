# 備品モデル（Java実践編 Java 編 第16〜18回の段階別コード）

備品（プロジェクター・カメラ・工具など）の貸出を、Java だけで表す小さなプロジェクトです。
Java 21 と Maven で作ります。画面もデータベースもありません。Java 編 第16〜18回の各回の終了状態を、git のタグで残しています。

| タグ | 回 | 内容 |
|---|---|---|
| `j2-16` | 第16回 Maven とプロジェクト構成 | 第5〜6回のクラスを複数のファイルとパッケージに分け、jar にして実行する |

## 必要なもの

- JDK 21（準備編 第2回で入れたもの）
- Maven は入れなくて構いません。同梱の `mvnw`（Maven ラッパー）が、初回に Maven 本体をダウンロードします

## コマンド

プロジェクトのフォルダ（`pom.xml` がある場所）で実行します。

| やりたいこと | Windows | Mac / Linux |
|---|---|---|
| コンパイルして jar を作る | `mvnw.cmd package` | `./mvnw package` |
| 作った jar を実行する | `java -jar target/bihin-model-0.0.1-SNAPSHOT.jar` | 同じ |
| 作ったものを消す | `mvnw.cmd clean` | `./mvnw clean` |

- PowerShell では `.\mvnw.cmd package` と、先頭に `.\` を付けます
- 初回は Maven 本体とプラグインをダウンロードするので、時間がかかります

## 回の切り替え

```
git checkout j2-16      ← 第16回の終了状態（＝第17回の開始状態）
```

自分で手を入れたあとに別の回へ移るときは、先に `git stash` か別ブランチへのコミットで退避してください。

## フォルダの構成

```
pom.xml                          プロジェクトの設定（名前・Java の版・jar の作り方）
mvnw / mvnw.cmd / .mvn/          Maven ラッパー
src/main/java/                   アプリのコード
  com/example/bihin/Main.java
  com/example/bihin/domain/      備品・利用者などの「もの」を表すクラス
src/test/java/                   テストのコード（第17回から使う）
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
