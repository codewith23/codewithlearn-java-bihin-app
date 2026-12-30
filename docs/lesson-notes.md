# 原稿用メモ（回ごとの中心コード・画面・操作）

動画のコード画面と資料を作る人のためのメモです。受講者向けの説明は `README.md` にあります。

- 行番号は**その回のタグの時点**のものです（例: 第16回の行番号は `git checkout j3-16` した状態）。後の回でファイルが変わると行はずれます
- 各項目は「ファイル　開始行〜終了行: その範囲にある目印の文字列 — 何を見せるか」の順に書いています
- コードは動画の1行46セルに収めていない箇所があります。抜粋のために整形が要るときは、動作を変えない整形を配布コード側に入れてからタグを打ち直してください（動画のためだけに別のコードを作らない）
- 画面の文言・例外のメッセージは、テストで文字列を固定しています。変えるときはテストも直します
- 「今日」はテストでは 2026/10/07 に固定しています（`FixedClockConfig`）。手で動かすときは実際の今日です

## タグの一覧と、各回の開始タグ・終了タグ

各回は「開始タグ」の状態から始め、「終了タグ」の状態で終わります。`git checkout <タグ>` で切り替えます。
教材で前編・後編に分けた回（第9・10・12・13・14・16〜22回）は2行にしています。前編の終わりが、途中のタグ `…a` です（後から足したタグ。先に複製していて見つからないときは `git fetch --tags`）。（　）の中は、そのタグで `./mvnw test` を実行したときのテストの数です（途中のタグ10個は 2026-10-14 に、`j3-09a`・`j3-10a` は 2026-10-15 に実行して確かめた値）。
第16回以降の行番号・画面・操作は、下の各回の節にあります（第1〜15回の節は、このファイルにはありません。`README.md` を参照）。

| 回 | 題 | 開始タグ | 終了タグ |
|---|---|---|---|
| アプリ開発 第1回 | まず世界に出す | （なし。ひな形を生成するところから） | `j3-01` |
| アプリ開発 第2回 | Spring Boot の構造と DI | `j3-01` | `j3-02` |
| アプリ開発 第3回 | Controller | `j3-02` | `j3-03` |
| アプリ開発 第4回 | Thymeleaf | `j3-03` | `j3-04` |
| アプリ開発 第5回 | フォームで受け取る | `j3-04` | `j3-05` |
| アプリ開発 第6回 | 入力チェック | `j3-05` | `j3-06` |
| アプリ開発 第7回 | 3層に分ける | `j3-06` | `j3-07` |
| アプリ開発 第8回 | JPA と PostgreSQL につなぐ | `j3-07` | `j3-08` |
| アプリ開発 第9回（前編） | CRUD を一周する — 編集（`update`・`@Transactional`・編集画面） | `j3-08` | `j3-09a`（16件） |
| アプリ開発 第9回（後編） | CRUD を一周する — 削除（2つの `delete`・削除のフォーム） | `j3-09a` | `j3-09`（17件） |
| アプリ開発 第10回（前編） | アプリを設計する — 要件から4つの設計図へ（設計メモ） | `j3-09` | `j3-10a`（17件） |
| アプリ開発 第10回（後編） | アプリを設計する — 業務ルールと、状態のコード（`ItemStatus`・`status`・`note`） | `j3-10a` | `j3-10`（17件） |
| アプリ開発 第11回 | 一覧と詳細を仕上げる | `j3-10` | `j3-11` |
| アプリ開発 第12回（前編） | 登録と編集を仕上げる — フォームの共用・状態の `select`・備考 | `j3-11` | `j3-12a`（18件） |
| アプリ開発 第12回（後編） | 登録と編集を仕上げる — 登録日時と更新日時（`@PrePersist`／`@PreUpdate`） | `j3-12a` | `j3-12`（19件） |
| アプリ開発 第13回（前編） | 検索とページ送り — 名前と状態の検索 | `j3-12` | `j3-13a`（21件） |
| アプリ開発 第13回（後編） | 検索とページ送り — ページ送りと並べ替え | `j3-13a` | `j3-13`（24件） |
| アプリ開発 第14回（前編） | 関連を持たせる — カテゴリと利用者（カテゴリは登録・編集の欄まで） | `j3-13` | `j3-14a`（26件） |
| アプリ開発 第14回（後編） | 関連を持たせる — 一覧と詳細に名前を出す・`@Query` と `join fetch` | `j3-14a` | `j3-14`（28件） |
| アプリ開発 第15回 | 貸出と返却 | `j3-14` | `j3-15`（39件） |
| アプリ開発 第16回（前編） | 予約 — 前回の残り（編集画面からの状態変更を守る）・予約のモデル | `j3-15` | `j3-16a`（51件） |
| アプリ開発 第16回（後編） | 予約 — 予約の登録と取消・貸出への影響・自分の履歴 | `j3-16a` | `j3-16`（71件） |
| アプリ開発 第17回（前編） | ログイン — ログインそのもの | `j3-16` | `j3-17a`（79件） |
| アプリ開発 第17回（後編） | ログイン — 本人にする・CSRF | `j3-17a` | `j3-17`（80件） |
| アプリ開発 第18回（前編） | 権限 — 画面の出し分けと URL の保護 | `j3-17` | `j3-18a`（84件） |
| アプリ開発 第18回（後編） | 権限 — メソッドの保護と、権限の変更 | `j3-18a` | `j3-18`（92件） |
| アプリ開発 第19回（前編） | エラー画面と例外の扱い — 共通のエラーの画面と 404 | `j3-18` | `j3-19a`（95件） |
| アプリ開発 第19回（後編） | エラー画面と例外の扱い — 管理番号の重複・記録のある備品の削除 | `j3-19a` | `j3-19`（98件） |
| アプリ開発 第20回（前編） | 自動テスト — 単体テストと画面の層（`LoanServiceUnitTest`・`ItemControllerWebMvcTest`） | `j3-19` | `j3-20a`（105件） |
| アプリ開発 第20回（後編） | 自動テスト — JPA の層とテスト用プロファイル（`ReservationRepositoryTest`・`application-test.properties`） | `j3-20a` | `j3-20`（109件） |
| アプリ開発 第21回（前編） | トランザクションと同時更新 — トランザクションと版番号 | `j3-20` | `j3-21a`（113件） |
| アプリ開発 第21回（後編） | トランザクションと同時更新 — 負けた側の画面と予約 | `j3-21a` | `j3-21`（115件） |
| アプリ開発 第22回（前編） | REST API | `j3-21` | `j3-22a`（119件） |
| アプリ開発 第22回（後編） | 設定の切り替えと、開発編のまとめ | `j3-22a` | `j3-22`（123件） |
| 公開・運用 第1回 | Neon の本番ブランチにつなぐ | `j3-22` | `j4-01` |
| 公開・運用 第2回 | 環境変数と秘密情報 | `j4-01` | `j4-02` |
| 公開・運用 第3回 | Dockerfile を読む | `j4-02` | `j4-03` |
| 公開・運用 第4回 | GitHub から Render へ | `j4-03` | `j4-04`（コードは `j4-03` と同じ） |
| 公開・運用 第5回 | 公開後の確認 | `j4-04` | `j4-05` |
| 公開・運用 第6回 | 無料枠の制約と付き合う | `j4-05` | （タグなし。コードを変えない回） |
| 公開・運用 第7回 | ログを読む | `j4-05` | `j4-07` |
| 公開・運用 第8回 | Actuator で状態を見る | `j4-07` | `j4-08` |
| 公開・運用 第9回 | 変更を安全に出す流れ | `j4-08` | `j4-09` |
| 公開・運用 第10回 | Flyway とバックアップ | `j4-09` | `j4-10` |
| 公開・運用 第11回 | 不具合に対応する | `j4-11-start`（教材用の不具合入り。`j4-10` に不具合を足したもの） | `j4-11`（＝ `main`） |
| 公開・運用 第12回 | 依存更新・費用・次の一歩 | `j4-11` | （タグなし。コードを変えない回） |
| 完成形 | 最終回の後に見つかった穴（返却期限に過去の日）を塞いだ状態 | `j4-11` | `final`（151件） |
| 完成形（2） | 教材の制作で見つかった残りの穴を塞いだ状態 | `final` | `final-2`（178件） |
| 完成形（3） | 公開先（Render）で見つかった登録日時・更新日時の時刻帯のずれを直した状態 | `final-2` | `final-3`（180件） |
| 完成形（4） | Dockerfile のクラスの記録（CDS）が公開先で使われていなかったのを直した状態 | `final-3` | `final-4`（180件） |

全タグ（49個）: `j3-01`〜`j3-22`、途中のタグ `j3-09a`・`j3-10a`・`j3-12a`・`j3-13a`・`j3-14a`・`j3-16a`・`j3-17a`・`j3-18a`・`j3-19a`・`j3-20a`・`j3-21a`・`j3-22a`、`j4-01`・`j4-02`・`j4-03`・`j4-04`・`j4-05`・`j4-07`・`j4-08`・`j4-09`・`j4-10`・`j4-11-start`・`j4-11`・`final`・`final-2`・`final-3`・`final-4`。すべてのタグで `./mvnw test` が通ります（`j4-11-start` は不具合入りですが、テストは通ります）。途中のタグは、前の回のタグから枝分かれさせて作ってあり、既存のタグと `main` の履歴は動かしていません（途中のタグの `README.md` には、その回の節がありません）。

「アプリ開発」の講座の間（`j3-01`〜`j3-22`）に Render へ置くときは、`render.yaml` を使わず、New → Web Service（Docker）で作ります。環境変数なし＝`dev`（H2・メモリ内。再起動でデータは消える）で動きます。第17回以降は `APP_PASSWORD` を1つ足します。`render.yaml`（Blueprint）は公開・運用 第4回で初めて使います。

---

## 第16回（j3-16）予約 — 期間の重なりを扱う

開始タグ `j3-15` → 終了タグ `j3-16`。テスト 71件。

### 中心になるコード
- `src/main/java/com/example/bihin/domain/Reservation.java` 64〜69行: `public boolean overlaps(` — 期間の重なり判定（両端を含む）。Java基礎編 第14回の式をそのまま Entity に置いた
- `src/main/java/com/example/bihin/repository/ReservationRepository.java` 16〜25行: `findActiveOverlapping` — 同じ条件を JPQL で書いたもの（`r.startDate <= :to and r.endDate >= :from`）。テキストブロックで複数行
- `src/main/java/com/example/bihin/service/ReservationService.java` 40〜55行: `public Reservation reserve(` — 日付を確かめる → 備品を確かめる → 重なりを確かめる → 保存、の順
- `src/main/java/com/example/bihin/service/LoanService.java` 48〜72行: `public Loan borrow(` — 第15回の `borrow` に足した部分（57〜69行）。他人の予約なら例外、自分の予約なら「貸出済み」
- `src/main/java/com/example/bihin/web/ReservationController.java` 46〜58行: `@PostMapping("/items/{id}/reservations")` — 成功は詳細へ、ルール違反はフラッシュの `error` を付けて予約画面へ
- `src/main/java/com/example/bihin/service/ItemService.java` 69〜83行: `private void checkStatusChange(` — 前回の残り。編集画面から変えてよい状態を「利用可能 → 廃棄」だけに絞る

### 起動して見える画面の変化
- ナビに「自分の履歴」が増える
- 備品の詳細に「予約状況」の表と「予約する」リンクが増える（廃棄済みの備品にはリンクが出ない）
- 予約画面（`/items/1/reservations/new`）: すでに入っている予約の一覧、予約する人の `select`、開始日・終了日
- 自分の履歴（`/my`）: 利用者の `select`、予約の表（状態のバッジ: 予約中＝青／貸出済み＝緑／取消＝灰）、貸出の表

### 確かめる操作手順
1. プロジェクターの詳細 →「予約する」→ 田中・3日後〜5日後 →「予約しました」、詳細の「予約状況」に1行
2. 「予約する」→ 佐藤・6日後〜8日後 → 予約できる（隣り合う期間は重ならない）
3. 詳細の「借りる」→ 佐藤・返却期限2日後 →「貸し出しました」→「返却する」
4. 詳細の「借りる」→ 田中・返却期限5日後 →「貸し出しました」。「予約状況」から田中の行が消える
5. 「自分の履歴」→ 田中を選んで「表示」→ 予約が「貸出済み」、貸出が「（貸出中）」

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るメッセージ（赤いフラッシュ） |
|---|---|
| 田中の予約（3日後〜5日後）がある状態で、佐藤が5日後〜8日後を予約 | この期間はすでに予約が入っています |
| 同じ状態で、佐藤が返却期限7日後（既定）で借りる | ほかの人の予約（2026/10/10〜2026/10/12）と重なるため借りられません（日付は予約の期間） |
| 開始日を5日後、終了日を3日後にして予約 | 終了日は開始日以降にしてください |
| 開始日を昨日にして予約 | 開始日は今日以降にしてください |
| 開始日・終了日を空にして予約 | 開始日と終了日を入力してください |
| 同じ備品の詳細を2つのタブで開き、片方で予約を「取り消す」→ もう片方（古い画面のまま）でも「取り消す」 | この予約はすでに取消になっています |
| 貸出中の備品を編集で「利用可能」に変えて更新 | 貸出中の備品の状態は、編集では変えられません（返却すると利用可能に戻ります）（編集画面の状態の欄に赤字） |
| 廃棄済みの備品を編集で「利用可能」に変えて更新 | 廃棄済みの備品は、ほかの状態に戻せません |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- だれでも、だれの名前ででも借りられ・予約でき、他人の予約を取り消せる（利用者を `select` で選ぶだけ）→ 第17回（ログイン）・第18回（権限）
- `POST /items/{id}/loans` や `/reservations` に `userId` を付けずに送ると 500 → 第17回（利用者をログインした本人から取る）
- 「借りる」を同時に送ると、両方が「利用可能」を読んで二重に貸出が保存されることがある。同じ期間の予約を同時に送った場合も同じ → 第21回（楽観ロック）
- 無い id（`/items/999`）や重複した管理番号、貸出のある備品の削除は 500 の白い画面 → 第19回（エラー画面と例外）
- 第15回の時点にあった「編集画面から状態を自由に変えられる」穴は、この回で塞いだ

---

## 第17回（j3-17）ログイン

開始タグ `j3-16` → 終了タグ `j3-17`。テスト 80件。

### 中心になるコード
- `src/main/java/com/example/bihin/config/SecurityConfig.java` 14〜28行: `public SecurityFilterChain securityFilterChain(` — どの URL にログインが要るか・ログイン画面・ログアウト後の行き先
- `src/main/java/com/example/bihin/service/LoginUserDetailsService.java` 23〜31行: `public UserDetails loadUserByUsername(` — 利用者名で探し、ハッシュと権限を渡す
- `src/main/java/com/example/bihin/config/DataInitializer.java` 58〜77行: `private void saveUsers()` — パスワードを環境変数から受け取り、ハッシュにして保存。未設定ならランダム
- `src/main/java/com/example/bihin/web/LoanController.java` 30〜43行: `Principal principal` — 借りる人をフォームではなくログイン中の本人から決める
- `src/main/resources/templates/login.html` 11〜14行: `th:action="@{/login}"` — エラー表示と、CSRF トークンが自動で入るフォーム

### 起動して見える画面の変化
- どの URL を開いてもまずログイン画面（利用者名・パスワード）
- ヘッダーの右に「ログアウト」ボタン。トップに「佐藤 さんとしてログインしています。」
- 詳細の「借りる」と予約画面から、利用者の `select` が消える。「自分の履歴」は見出しが「佐藤 さんの履歴」になり `select` が消える
- 起動した端末に「APP_PASSWORD が未設定のため、初期の利用者のパスワードを自動で作りました: （36文字）」が1回出る（環境変数を設定していないとき）。**収録するときはこの行を映さないか、`APP_PASSWORD` を設定してから起動する**

### 確かめる操作手順
1. `APP_PASSWORD` を設定して起動 → `/items` を開く → ログイン画面
2. `sato` でログイン → トップ → 詳細で「借りる」→「自分の履歴」に貸出
3. 「ログアウト」→ `tanaka` でログイン →「自分の履歴」は空
4. ブラウザの「ページのソースを表示」で、フォームの中の `<input type="hidden" name="_csrf" …>` を見せる

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| 違うパスワードでログイン | 利用者名かパスワードが違います（URL は `/login?error`） |
| いない利用者名でログイン | 同じ文言（どちらが違うかは言わない） |
| 開発者ツールでフォームの `_csrf` を消して「借りる」 | 403（この回の時点では白いエラー画面。第19回で整える） |
| ログアウト後に、ブラウザの「戻る」で詳細を開き直して操作 | ログイン画面へ送られる |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- ログインさえすれば、だれでも備品を登録・編集・削除でき、他人の貸出の返却・他人の予約の取消もできる → 第18回（権限）
- 「借りる」を同時に送ると二重に貸出が保存されることがある → 第21回（楽観ロック）
- 無い id・重複した管理番号・貸出のある備品の削除・CSRF エラーは白いエラー画面 → 第19回
- ログインの試行回数の制限、パスワードの変更・再設定、利用者の登録は、この講座では作らない（README に「足りないもの」として明記）
- 第16回までの「`userId` を付けずに POST すると 500」「他人の名前で借りられる」は、この回で解消（`LoanControllerTest` の「借りる人はフォームではなくログインした本人になる」）

---

## 第18回（j3-18）権限

開始タグ `j3-17` → 終了タグ `j3-18`。テスト 92件。

### 中心になるコード
- `src/main/java/com/example/bihin/config/SecurityConfig.java` 21〜30行: `.requestMatchers("/admin/**").hasRole("ADMIN")` — URL の保護。上から順に当てはめる
- `src/main/java/com/example/bihin/service/ItemService.java` 47〜49行: `@PreAuthorize("hasRole('ADMIN')")` — メソッドの保護（`SecurityConfig` 15行の `@EnableMethodSecurity` とセット）
- `src/main/java/com/example/bihin/service/LoanService.java` 80〜97行: `public Loan giveBack(Long loanId, AppUser actor)` — 「本人か管理者」をデータを見て判断し、違えば `AccessDeniedException`
- `src/main/resources/templates/items/detail.html` 22〜29行: `sec:authorize="hasRole('ADMIN')"` — 画面の出し分け（編集・削除）
- `src/main/resources/templates/items/detail.html` 39〜41行: `me.admin or currentLoan.user.id == me.id` — 「返却する」を本人か管理者にだけ出す
- `src/main/java/com/example/bihin/service/AppUserService.java` 34〜47行: `public AppUser changeRole(` — 権限の変更。自分自身は変えられない

### 起動して見える画面の変化
- ヘッダーの右に、ログイン中の利用者名（`sato` など）
- `admin` のときだけ: ナビに「利用者管理」、一覧に「新しい備品を登録する」、詳細に「編集する」「削除する」
- 利用者管理（`/admin/users`）: 利用者名・表示名・権限（管理者／利用者）の表と、「管理者にする」「利用者にする」ボタン（自分の行には無い）
- 詳細の「返却する」「取り消す」は、本人か管理者にだけ出る

### 確かめる操作手順
1. `sato` でログイン → 一覧・詳細・ナビに管理者用のリンクが無いことを見せる
2. `sato` で借りる → `tanaka` でログイン → 同じ詳細に「返却する」が無い → `admin` でログイン →「返却する」で返せる
3. `admin` で「利用者管理」→ 佐藤を「管理者にする」→ `sato` でログインし直すと管理者用のリンクが出る（終わったら「利用者にする」で戻す）

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `sato` でアドレスバーに `/items/new`・`/items/1/edit`・`/admin/users` | 403（この回の時点では白いエラー画面） |
| `tanaka` で、`sato` が借りた貸出の返却を直接 POST（開発者ツールでフォームを書き換える。テストでは `PermissionTest` の「他人が借りた備品は返却できずボタンも出ない」） | 403。貸出は返却されない |
| `admin` で自分の権限を変える POST を直接送る | 自分自身の権限は変えられません（赤いフラッシュ） |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- 403・404・500 が白いエラー画面（Whitelabel Error Page）のまま → 第19回
- 重複した管理番号の登録、貸出・予約のある備品の削除が 500 → 第19回
- 「借りる」を同時に送ると二重に貸出が保存されることがある → 第21回
- 権限を変えても、相手がログインし直すまで反映されない（セッションが権限を覚えている）。この講座ではそのままにする（画面に注記あり）
- 管理者が全員「利用者」になると戻せない事態は、「自分自身の権限は変えられない」ルールで防いでいる（管理者が2人いて互いに外すことはできる。その場合は DB を直接直す）

---

## 第19回（j3-19）エラー画面と例外の扱い

開始タグ `j3-18` → 終了タグ `j3-19`。テスト 98件。

### 中心になるコード
- `src/main/java/com/example/bihin/web/GlobalExceptionHandler.java` 11〜21行: `@ExceptionHandler(NoSuchElementException.class)` — 無い id を 404 にする。全 Controller に効く
- `src/main/resources/templates/error.html` 9〜24行: `th:switch="${status}"` — 状態コードで文言を出し分け。例外の中身は出さない
- `src/main/java/com/example/bihin/service/ItemService.java` 105〜112行: `throw new ItemInUseException();` — 削除の前に、参照されていないか確かめる
- `src/main/java/com/example/bihin/web/ItemController.java` 95〜114行: `} catch (DuplicateAssetCodeException e) {` — 直せる失敗は `rejectValue` で入力欄のエラーにして画面を返す
- `src/main/java/com/example/bihin/web/ItemController.java` 146〜156行: `} catch (ItemInUseException e) {` — フラッシュで理由を伝えて詳細へ戻す

### 起動して見える画面の変化
- 白いエラー画面が、ヘッダー付きの「ページが見つかりません」「この操作はできません」「エラーが発生しました」＋「エラー番号: 404」などに変わる
- 登録・編集で管理番号が重複すると、管理番号の欄の下に赤字
- 貸出・予約の記録がある備品の「削除する」は、詳細に赤いフラッシュ

### 確かめる操作手順
1. `admin` で `/items/999` → 404 の画面 →「トップへ戻る」
2. `sato` で `/admin/users` → 403 の画面
3. `admin` で `PJ-001` を重複登録 → 入力欄のエラー
4. `admin` で、一度借りて返した備品を削除 → 赤いフラッシュ。編集で「廃棄」にする流れを見せる

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `/items/999`、`/nope` | ページが見つかりません／エラー番号: 404 |
| `sato` で `/items/new`・`/admin/users` | この操作はできません／エラー番号: 403 |
| `/items/abc`（数字でない id） | エラーが発生しました／エラー番号: 400 |
| 管理番号 `PJ-001` で登録 | 管理番号 PJ-001 はすでに使われています |
| 貸出の履歴がある備品を削除 | 貸出や予約の記録がある備品は削除できません。使わなくなった備品は、編集で状態を「廃棄」にしてください |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- 「借りる」を同時に送ると二重に貸出が保存されることがある。その状態の備品の詳細は 500（「エラーが発生しました」の画面）になる → 第21回
- 管理番号の重複は「確かめてから保存」なので、同時に同じ番号で登録されると DB の一意制約で 500 になる（データは壊れない。エラー画面になるだけ）→ この講座ではそのまま（第21回で同時の操作の考え方を扱う）
- 400（`/items/abc`）は専用の文言を用意せず、「エラーが発生しました」にまとめている
- エラーの原因を調べるためのログはまだ整えていない → 公開・運用 第7回

---

## 第20回（j3-20）自動テスト

開始タグ `j3-19` → 終了タグ `j3-20`。テスト 109件。アプリのコード（`src/main`）は変えていない。

### 中心になるコード
- `src/test/java/com/example/bihin/web/ItemControllerWebMvcTest.java` 39〜62行: `@WebMvcTest(ItemController.class)` — 画面の層だけ起動。`@Import(SecurityConfig.class)` と `@MockitoBean`
- `src/test/java/com/example/bihin/web/ItemControllerWebMvcTest.java` 76〜86行: `verify(itemService, never())` — 入力に不備があれば Service を呼ばないことを確かめる
- `src/test/java/com/example/bihin/repository/ReservationRepositoryTest.java` 22〜28行: `@DataJpaTest` — JPA の層だけ起動。`@ActiveProfiles("test")` と `replace = Replace.NONE`
- `src/test/java/com/example/bihin/service/LoanServiceUnitTest.java` 44〜66行: `new LoanService(loans, items, users, reservations, clock)` — Spring を使わず `new` で作る。DI にしておいた効果
- `src/test/resources/application-test.properties` 1〜9行: `spring.datasource.url=${TEST_DB_URL:jdbc:h2:mem:bihin-test` — 既定は H2、環境変数で Neon の test ブランチへ

### 起動して見える画面の変化
- 画面は変わらない。見せるのは端末（テストの実行結果と所要時間）
- `.\mvnw.cmd test` の最後の `Tests run: 109, Failures: 0`
- 3種類の所要時間の差（制作時の実測: 単体 0.1秒／`@WebMvcTest` 1.4秒／`@DataJpaTest` 0.6秒／最初の `@SpringBootTest` 7秒。機械によって変わるので、数値を教材に書くなら収録時に測り直す）

### 確かめる操作手順
1. `.\mvnw.cmd test -Dtest=LoanServiceUnitTest` → 起動ログなしで終わる
2. `.\mvnw.cmd test -Dtest=ItemControllerWebMvcTest` → Hibernate の行が無い起動ログ
3. `.\mvnw.cmd test -Dtest=ReservationRepositoryTest` → `HikariPool` と `create table` のあるログ
4. `.\mvnw.cmd test` → 全部

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `LoanService.borrow` の `!=` を `==` に書き換えて `.\mvnw.cmd test` | `LoanServiceUnitTest` の2本、`LoanServiceTest`・`LoanControllerTest` などが赤。先頭に `Tests run: …, Failures: …` と、失敗したテストの日本語名 |
| `ItemControllerWebMvcTest` の `@Import(SecurityConfig.class)` を消す | 「利用者の登録は403になり…」などが赤（権限の設定が読まれない） |
| `ReservationRepository` の JPQL の `r.endDate >= :from` を `>` に書き換える | `ReservationRepositoryTest` の「期間が重なる予約中の予約が見つかる」が赤（端の日が重なりと判定されない） |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- アプリの穴は第19回と同じ（同時の「借りる」で二重貸出 → 第21回）
- Neon の `test` ブランチでのテスト実行は未検証。`@SpringBootTest` のテストは H2 でしか動かさない設計（初期データに依存するため）
- 設計書は「テスト用 DB は Neon の test ブランチ」としているが、配布コードは「既定は H2、環境変数を渡したときだけ Neon」にした（`mvnw test` と GitHub Actions が外部の DB なしで通るようにするため）

---

## 第21回（j3-21）トランザクションと同時更新

開始タグ `j3-20` → 終了タグ `j3-21`。テスト 115件。

### 中心になるコード
- `src/main/java/com/example/bihin/domain/Item.java` 53〜55行: `@Version` — 版番号。これ1つで UPDATE に `AND version = ?` が付く
- `src/test/java/com/example/bihin/service/ConcurrencyTest.java` 84〜98行: `void 古い版を読んだままの更新は失敗する()` — 2人が同じ版を読み、後から保存した側が例外になる（仕組みの説明用。スレッドを使わない）
- `src/test/java/com/example/bihin/service/ConcurrencyTest.java` 110〜120行: `void 十二人が同時に借りても貸出は一件だけ()` — 12本のスレッドで一斉に `borrow`。成功は1本、未返却の貸出は1件
- `src/main/java/com/example/bihin/web/LoanController.java` 36〜47行: `} catch (ObjectOptimisticLockingFailureException e) {` — 負けた側に理由を出す。例外は Service の外（確定のとき）で起きるので Controller で受ける
- `src/main/java/com/example/bihin/repository/ItemRepository.java` 24〜27行: `@Lock(LockModeType.OPTIMISTIC_FORCE_INCREMENT)` — 予約のときは備品を書き換えないので、版番号だけ進める（発展。動画では触れる程度でよい）

### 起動して見える画面の変化
- ふだんの操作では画面は変わらない
- 同時更新で負けたとき: 詳細（または予約画面）に赤いフラッシュ「ほかの人が先にこの備品を更新しました。いまの状態を確かめてから、もう一度お試しください」
- Controller で個別に受けていない場面の競合は、エラー画面「ほかの人が先に更新しました／エラー番号: 409」

### 確かめる操作手順
1. ウィンドウ2つ（通常とシークレット）で `sato`・`tanaka` がログインし、同じ備品の詳細を開く
2. `sato` が「借りる」→ `tanaka` が古い画面のまま「借りる」→「この備品は貸出中のため借りられません」
3. 端末で `.\mvnw.cmd test -Dtest=ConcurrencyTest` → 5本とも緑
4. `@Version` をコメントにして同じテスト → 4本が赤 → 元に戻す

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `Item.java` の `@Version` をコメントにして `.\mvnw.cmd test -Dtest=ConcurrencyTest` | 「十二人が同時に借りても貸出は一件だけ」ほか計4本が赤（`Tests run: 5, Failures: 4`。制作時に確認） |
| 手で同時更新の文言を出す | 手の操作では出しにくい（2つの確定が数ミリ秒以内に重なる必要がある）。画面の文言は `ConflictScreenTest` で固定している。動画では、テストの結果と、文言を書いた `LoanController` のコードを見せる |
| 古い画面から「借りる」（手順2） | この備品は貸出中のため借りられません（これは楽観ロックではなく、第15回の `if` が止めている。違いを説明する） |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- 第15〜20回の「同時に借りると二重に貸出が保存される」は、この回で解消（12本同時でも未返却の貸出は1件。`ConcurrencyTest`）
- 同じ期間の予約を同時に送った場合も、この回で解消（予約のときに備品の版番号を進める）
- 未返却の貸出が2件以上ある備品（この回より前の版で作られたデータ）があっても、詳細画面は 500 にならず、新しい1件を表示する。データそのものの修復（古い貸出に返却日を入れる）は手作業。DB 側の制約（未返却は備品ごとに1件）は付けていない（H2 と PostgreSQL の両方で同じ書き方ができないため）
- 編集画面（`ItemService.update`）は「読んで、すぐ書く」ので、編集画面を開いている間にほかの人が変えた内容は上書きする（フォームに版番号を持たせていない）。この講座ではそのまま
- 管理番号の重複を同時に登録した場合は、DB の一意制約で 500 のエラー画面（データは壊れない）

---

## 第22回（j3-22）REST API と設定の切り替え

開始タグ `j3-21` → 終了タグ `j3-22`。テスト 123件。

### 中心になるコード
- `src/main/java/com/example/bihin/web/ItemApiController.java` 14〜32行: `@RestController` — 戻り値がそのまま JSON になる。画面の一覧と同じ `ItemService.search` を呼ぶ
- `src/main/java/com/example/bihin/web/ItemResponse.java` 5〜14行: `public record ItemResponse(` — 外に見せる項目だけを並べた record と、Entity からの詰め替え
- `src/main/resources/application.properties` 1〜14行: `spring.profiles.default=dev` — 共通の設定と、既定のプロファイル
- `src/main/resources/application-dev.properties` 1〜6行: `app.dev-banner=true` — 開発用だけの設定
- `src/main/resources/templates/layout.html` 13〜14行: `app.dev-banner` — 設定の値で画面の出し分け
- `src/main/java/com/example/bihin/config/SecurityConfig.java` 41〜46行: `HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)` — API は 401、画面はログイン画面（発展。動画では結果だけ見せてもよい）

### 起動して見える画面の変化
- ヘッダーの「備品アプリ」の右に、黄色い「開発用（データは再起動で消えます）」
- `/api/items` を開くと、画面ではなく JSON（`[{"id":1,"name":"プロジェクター","assetCode":"PJ-001","category":"映像機器","status":"AVAILABLE","statusLabel":"利用可能"}, …]`）

### 確かめる操作手順
1. ログインして `/api/items` → JSON。`/api/items?q=カメラ` → 1件
2. シークレットウィンドウで `/api/items` → 401
3. `APP_DEV_BANNER=false` を設定して起動し直す → 目印が消える
4. `SERVER_PORT=8081` を設定して起動 → 8081 番で開く

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| ログインせずに `/api/items` | 401（本文なし） |
| `/api/items?status=BROKEN`（無い状態名） | 400（ログイン済みのブラウザではエラー画面「エラーが発生しました／エラー番号: 400」） |
| `SPRING_PROFILES_ACTIVE=prod` だけを設定して起動（`DB_HOST` などは無し） | 起動に失敗し、端末に `Driver org.postgresql.Driver claims to not accept jdbcUrl` または `UnknownHostException` 系のエラー（制作時は文言を確かめていない。収録時に実際の表示を確認する） |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- API は一覧の取得（GET）だけ。登録や貸出の API は作らない。API のエラーは JSON の形に整えていない（400 などは Spring Boot の既定の JSON か、ブラウザならエラー画面）
- 「アプリ開発」の講座の間に Render に置いたアプリは `dev` プロファイル（H2・メモリ内）で動く。再起動のたびにデータが初期の4件に戻る → 公開・運用 第1〜4回で Neon につなぐ
- 本番で `ddl-auto=update` のまま → 公開・運用 第5回で注意点、第10回で Flyway に切り替え
- 業務イベントのログが無い → 公開・運用 第7回

---

## 公開・運用 第1回（j4-01）Neon の本番ブランチにつなぐ

開始タグ `j3-22` → 終了タグ `j4-01`。テスト 125件。Neon の本番ブランチの名前は既定の `production`（2026-10-17 の画面）。公開先（Render）から `?sslmode=require` で本番ブランチにつながることは 2026-10-20 の実機検証で確かめた。**手元の PC から Neon につなぐこと・Connect の窓の画面は未検証**（窓はパスワードが出るので撮っていない）。この回はコミットまで（自分の GitHub への push は第4回）。

### 中心になるコード
- `render.yaml` 1〜24行: `REPLACE-WITH-YOUR-NEON-HOST` — 接続先の3か所が置き換えの印。`DB_PASSWORD` は `sync: false`
- `src/main/resources/application-prod.properties` 1〜5行: `spring.datasource.url=jdbc:postgresql://${DB_HOST}` — 5つの環境変数から接続先を組み立てる（この3行は第4回の動画で使用済み。変えていない）
- `src/test/java/com/example/bihin/config/ProfileTest.java` 26〜36行: `jdbc:postgresql://db.example.com:5432/bihin?sslmode=require` — 組み立ての結果をテストで確かめる
- `src/test/java/com/example/bihin/config/RenderYamlTest.java` 10〜22行: `sync: false` — `render.yaml` にパスワードを書いていないことの確認

### 起動して見える画面の変化
- アプリの画面は変わらない（ローカルは `dev` のまま）
- 見せるのは Neon の画面（本番ブランチの選択、Connect の接続文字列、SQL Editor）と、`render.yaml` の書き換え

### 確かめる操作手順
1. Neon の Connect で Branch を `production`、Connection pooling をオフ（既定はオン。オンだとホスト名に `-pooler` が付く）にして接続文字列を出し、5つに分ける（パスワードは控えない・画面を録画しない）
2. SQL Editor（右上でブランチとデータベースを選ぶ）で `select 1;`
3. `render.yaml` の3か所を書き換え、`grep "value: REPLACE" render.yaml` で何も出ないこと（`grep REPLACE-WITH` は2行目のコメントが必ず出る）と差分（`git diff --stat` が `1 file changed, 3 insertions(+), 3 deletions(-)`）を見てからコミット（push は第4回）

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `render.yaml` を書き換えずに第4回の手順で公開 | 起動の段階で止まる（`Caused by: java.net.UnknownHostException: REPLACE-WITH-YOUR-NEON-HOST`。公開先で 2026-10-17 に、手元の `prod` で 2026-10-21 に確認） |
| `DB_PARAMS` を空にして接続 | SSL に関するエラーの想定（未検証。制作時に起こしていない） |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- `render.yaml` の見た目が、撮影済みの第4回の動画と変わった（`DB_HOST`・`DB_NAME`・`DB_USER` の値が実際のホスト名ではなく印。先頭のコメントが2行）。動画の `<Neon のホスト名>` という見せ方とは矛盾しないが、画面に実際の `render.yaml` を映している箇所は差し替えの要否を確認する
- 過去のタグ（`j3-01`〜`j3-22`）の `render.yaml` には、制作時の Neon のホスト名・データベース名・ユーザー名が残っている（パスワードは入っていない）。受講者向けの公開リポジトリを作るときに整理する
- 本番でも `ddl-auto=update` のまま → 第5回・第10回
- 本番の初期の利用者のパスワード（`APP_PASSWORD`）の入れ方 → 第2回・第5回

---

## 公開・運用 第2回（j4-02）環境変数と秘密情報

開始タグ `j4-01` → 終了タグ `j4-02`。テスト 128件。

### 中心になるコード
- `.env.example` 1〜17行: `APP_PASSWORD=` — 名前だけの一覧。値は書かない
- `src/main/resources/application.properties` 13〜17行: `spring.config.import=optional:file:.env[.properties]` — 自分の PC の `.env` を読む行と、`app.initial-password=${APP_PASSWORD:}`
- `src/main/resources/application-prod.properties` 1〜4行: `spring.datasource.password=${DB_PASSWORD}` — パスワードは値を書かず、環境変数の名前だけ
- `.gitignore` 38〜40行: `.env` — Git に入れないための指定（第1回から入っている）
- `src/test/java/com/example/bihin/config/SecretFilesTest.java` 13〜22行: `line.matches("[A-Z_]+=")` — 見本に値が入っていないことをテストで守る

### 起動して見える画面の変化
- 画面は変わらない。`.env` に `APP_PASSWORD` を書くと、起動した端末に「APP_PASSWORD が未設定のため…」の行が出なくなる

### 確かめる操作手順
1. `.env.example` をコピーして `.env` を作り、`APP_PASSWORD` に値を書く（**値は画面に映さない**）
2. 起動 → その値でログイン
3. `git status` を見せ、`.env` が出ないことを確かめる
4. Render の Environment の画面（値が伏せ字になっていること）を見せる

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `.env.example` に `APP_PASSWORD=abc` と書いて `.\mvnw.cmd test` | `SecretFilesTest` の「envの見本には名前だけがあり値が入っていない」が赤 |
| `application-prod.properties` の `${DB_PASSWORD}` を文字列に書き換えて `.\mvnw.cmd test` | 「設定ファイルにパスワードの値を直接書いていない」が赤 |
| `.gitignore` から `.env` の行を消して `git status` | `.env` が「追跡されていないファイル」に出る（ここで気づけるかが分かれ目）。元に戻す |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- `.env` の読み込み（`spring.config.import`）は設計書に無い追加。自分の PC での切り替えを楽にするために入れた。PostgreSQL につなぐ使い方（`.env` に `DB_*`）は未検証
- 本番で `APP_PASSWORD` を入れないと、初期の利用者のパスワードは起動のたびにランダムになり、その値が Render の Logs に1回出る → 第5回で「本番では出さない」に変える
- 秘密の検出は「見本と設定ファイルの形」だけ。Java のコードやほかのファイルに直接書かれた秘密までは見つけない

---

## 公開・運用 第3回（j4-03）Dockerfile を読む

開始タグ `j4-02` → 終了タグ `j4-03`。テスト 128件。**Dockerfile の命令は変えていない（コメントの追加だけ）。命令は `j3-01` から `final-3` まで同じ形**（`final-4` で CDS の記録を2段目で作るように直した）。実機検証用アプリ（render-check）の Dockerfile とも命令は同じ。

### 中心になるコード
- `Dockerfile` 1〜7行: `FROM eclipse-temurin:21-jdk AS build` — 1段目。コピーして jar を作る
- `Dockerfile` 8〜12行: `-XX:ArchiveClassesAtExit=app.jsa` — jar を展開し、一度起動してクラスの一覧を記録（CDS）
- `Dockerfile` 14〜17行: `FROM eclipse-temurin:21-jre` — 2段目。できあがったものだけを移す
- `Dockerfile` 18〜23行: `-XX:TieredStopAtLevel=1` — 起動を速くする設定とメモリの設定、起動コマンド
- `src/main/resources/application.properties` 2〜3行: `server.port=${PORT:8080}` — Render が渡す `PORT` を受け取る

### 起動して見える画面の変化
- なし（アプリは変わらない）。見せるのは `Dockerfile` と、第4回で出てくる Render のビルドログとの対応（`[build 4/6]` が `mvnw package`、`[build 5/6]` が jar の展開、`[build 6/6]` がクラスの記録）

### 確かめる操作手順
1. `Dockerfile` を2段に分けて読む
2. 段の番号を数える: 1段目は `FROM`・`WORKDIR`・`COPY`・`RUN`・`RUN`・`RUN` の6つ（コメントは数えない）
3. （Docker がある場合）`docker build` と `docker run`。未検証

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `FROM eclipse-temurin:21-jdk` の `21` を `99` に変えてビルド | イメージの取得で止まる（第4回の演習と同じ。Render では Build failed）。未検証（第4回の教材の記述による） |
| `server.port=${PORT:8080}` を `server.port=8080` に変えて `PORT=9000` で起動 | 9000 ではなく 8080 で待ち受ける（Render では生存確認が通らず Deploy failed になる想定） |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- Docker でのビルドは制作時に実行していない（Docker が起動していなかったため）。同じ命令を Docker なしで実行して確かめた範囲。録画前に Render か Docker で実際にビルドする
- 実測値（108秒 → 44秒）は実機検証用の小さなアプリのもの。この配布アプリを Render で動かした起動は、Neon つなぎで 54〜65 秒（`j4-04`〜`final` で測った）
- **`j3-01`〜`final-3` の Dockerfile では、CDS の記録が公開先で使われていない**（記録を1段目の JDK で作り、2段目の JRE で使うため。Render の起動ログに `[warning][cds] Dynamic archive cannot be used: static archive header checksum verification failed.`。起動は止まらない）→ `final-4` で直した（README の第3回と最後の節）

---

## 公開・運用 第4回（j4-04）GitHub から Render へ

開始タグ `j4-03` → 終了タグ `j4-04`。テスト 128件。コードの変更なし（README とこのメモだけ）。**撮影済みの回。** 教材 `java-practice-ops-04-render-deploy/topic.md` と突き合わせた結果を下に書く。

### 中心になるコード
- `render.yaml` 3〜24行: `healthCheckPath: /actuator/health` — サービスの種類・Docker・無料プラン・生存確認・環境変数
- `render.yaml` 13〜20行: `REPLACE-WITH-YOUR-NEON-HOST` — 接続先（第1回で置き換えの印にした。受講者は自分の値に書き換えてから公開する）
- `render.yaml` 23〜24行: `sync: false` — パスワードは画面で入力
- `src/main/resources/application-prod.properties` 1〜4行: `spring.datasource.password=${DB_PASSWORD}` — 値は全部、環境変数から（教材のコード例 `yaml-env-only` の3行と同じ。変えていない）
- `Dockerfile` 7〜12行: `./mvnw -q -DskipTests package` — ビルドログの `[build 4/6]`〜`[build 6/6]` に対応する3つの `RUN`

### 教材（撮影済み）との突き合わせ
| 教材の記述 | 配布コード（`j4-04`） | 判定 |
|---|---|---|
| コード例 `render-yaml`（`type: web`／`runtime: docker`／`plan: free`／`healthCheckPath`／`DB_HOST` は `<Neon のホスト名>`／`DB_PASSWORD` は `sync: false`） | 同じ並び・同じキー。`DB_HOST` の値は `REPLACE-WITH-YOUR-NEON-HOST` | 矛盾なし（教材も実ホスト名を伏せて見せている） |
| 「省略した行: 先頭のコメント、`name`、`region`、`SPRING_PROFILES_ACTIVE`、`DB_PORT`、`DB_NAME`、`DB_USER`、`DB_PARAMS`」 | すべてある。先頭のコメントが1行 → 2行に増えた | 矛盾なし。**実際の `render.yaml` を映した画面があれば、見た目が違う**（コメント1行追加、`DB_HOST`・`DB_NAME`・`DB_USER` の値が印） |
| Q5「`render.yaml` の `DB_HOST`・`DB_NAME`・`DB_USER` を自分の値に書き換えて push」「配布コードの値は制作時のもので、そのままでは接続できません」 | 値は印（`REPLACE-WITH-YOUR-…`）。そのままでは接続できない点は同じ | **文言の差**: 「制作時のもの」→「置き換えの印」。問題文の修正を検討 |
| Q5 模範解答「`#12 [build 4/6] RUN chmod +x mvnw && ./mvnw -q -DskipTests package`」「展開（5/6）とクラスの事前記録（6/6）」 | Dockerfile の命令と段の数は変えていない | 矛盾なし |
| Q7「`FROM eclipse-temurin:21-jdk AS build` の `21` を `99` に」 | その行は変えていない（上にコメントが1行ある） | 矛盾なし |
| ヘルスチェックの応答 `{"status":"UP"}` | 実際は `{"groups":["liveness","readiness"],"status":"UP"}`（制作時にローカルで確認。Render 上では liveness・readiness のグループが付く条件が違う可能性あり） | **要確認**（第8回で `health` の出し方を触るため、その後の表示も確認） |
| ログの `Started BihinApplication in …` | 起動クラス名は同じ | 矛盾なし |

### 起動して見える画面の変化
- アプリは変わらない。見せるのは Render の画面（Blueprint、秘密の入力、Build logs、Live）

### 確かめる操作手順
1. `render.yaml` の3か所が自分の値になっていることを `git diff j4-04 -- render.yaml` などで見せる
2. New → Blueprint → Connect → `DB_PASSWORD` を入力 → Deploy Blueprint
3. Build logs を「ビルド」と「起動」に分けて読む
4. 公開 URL の `/actuator/health`

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `render.yaml` を書き換えずに適用 | ビルドは成功し、起動で失敗（`UnknownHostException: REPLACE-WITH-YOUR-NEON-HOST`。2026-10-17 に公開先で確認）→ Deploy failed |
| `DB_PASSWORD` を空のまま適用 | `DB_PASSWORD` の行そのものが作られず、起動で `password authentication failed for user '…'` → Deploy failed（2026-10-20 に確認） |
| Dockerfile の `21` を `99` に | Build failed（教材 Q7 ①） |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- この版（`j4-04`）を Render・Neon に Blueprint で置き、Live になることは 2026-10-20 に確かめた（`Started BihinApplication` 約57秒・`/actuator/health` 200）。止まった後の最初の応答は 73〜83 秒（最初の1回は1分半ほど待つ）
- 本番で `APP_PASSWORD` を入れるまで、初期の利用者のパスワードはランダムで、Render の Logs に1回出る（だれも値を決めていない状態）→ 第5回
- 本番で `ddl-auto=update` → 第5回で注意点、第10回で切り替え

---

## 公開・運用 第5回（j4-05）公開後の確認

開始タグ `j4-04` → 終了タグ `j4-05`。テスト 132件。Render・Neon では、`j4-05` を merge して push → 自動デプロイ（Events「New commit via Auto-Deploy」）→ Logs の「APP_PASSWORD が設定されていません。…」の1行までを 2026-10-20 に確かめた。`APP_PASSWORD` を足して「Save, rebuild, and deploy」で作り直しが始まること（Events「Manually triggered by you via Dashboard」）と、公開先での一周は `final`・`final-3` で確かめた（2026-10-21）。`j4-05` そのものに値を入れてログインする操作は Render の上では行っていない。

### 中心になるコード
- `src/main/java/com/example/bihin/config/DataInitializer.java` 64〜81行: `environment.matchesProfiles("prod")` — 本番で `APP_PASSWORD` が無ければ、作らない・出さない・触らない
- `src/main/java/com/example/bihin/config/DataInitializer.java` 83〜89行: `passwordEncoder.encode(password)` — いなければ作り、パスワードは起動のたびにハッシュにして入れ直す
- `src/main/resources/application.properties` 9〜11行: `spring.jpa.hibernate.ddl-auto=update` — `create` を本番で使わない理由のコメント
- `src/test/java/com/example/bihin/config/DataInitializerTest.java` 50〜57行: `doesNotContain("自動で作りました")` — 本番ではパスワードが出力されないことをテストで守る

### 起動して見える画面の変化
- 自分の PC（`dev`）では変わらない
- 本番（`prod`）で `APP_PASSWORD` が無いとき、Logs に「APP_PASSWORD が設定されていません。初期の利用者は作成・更新しません。公開先の環境変数に APP_PASSWORD を設定して、起動し直してください」

### 確かめる操作手順
1. Render の Environment に `APP_PASSWORD` を足す（**値は映さない**）→ Save, rebuild, and deploy
2. 公開 URL で `admin` でログイン → README のチェックリストを上から
3. 作り直しの後も、借りた記録・登録日時が残っていることを見せる（「アプリ開発」の講座の H2 との違い。制作時は作り直し8回の後も初期の4件が同じ登録日時で残った。Restart service は押していない）
4. Neon の Tables を見せる

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| 本番で `APP_PASSWORD` を消して再デプロイ | 起動はする。Logs に「APP_PASSWORD が設定されていません。…」。既存の利用者のパスワードは前のまま（手元の `prod`〔ファイルの H2〕で確認。Render の上では未確認） |
| 自分の PC で `SPRING_JPA_HIBERNATE_DDL_AUTO=create` を設定して起動（ファイルの H2 `jdbc:h2:file:…`） | 起動し直すと、借りた備品が利用可能に戻り、登録日時が起動した時刻になり、自分の履歴が0件になる（手元で確認。環境変数が `application.properties` の `update` より優先される）。**本番では試さない** |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- 初期の3人が同じパスワード。パスワードを変える画面が無い（変えるには `APP_PASSWORD` を変えて再起動）。学習用の割り切りとして README に明記
- `APP_PASSWORD` の値は、起動のたびに3人へ入れ直される。将来パスワード変更の画面を作るなら、この動き（上書き）と両立しないので作り直しが要る
- 設計書の「初期データ〔管理者〕の投入」を、「管理者だけ」ではなく「初期の3人」として実装している（本番で一周するのに利用者が要るため。利用者を登録する画面が無い）
- `ddl-auto=update` のまま → 第10回
- ログは `System.out.println`。日時もレベルも付かない → 第7回

---

## 公開・運用 第7回（j4-07）ログを読む

開始タグ `j4-05` → 終了タグ `j4-07`（第6回はコードなし）。テスト 135件。

### 中心になるコード
- `src/main/java/com/example/bihin/service/LoanService.java` 32〜33行: `LoggerFactory.getLogger(LoanService.class)` — ロガーの用意
- `src/main/java/com/example/bihin/service/LoanService.java` 78〜82行: `log.info("貸出: loanId={}` — 業務イベント。`{}` に値が入る。人は id だけ
- `src/main/java/com/example/bihin/service/LoanService.java` 58〜61行: `log.warn("貸出を断りました` — 断った操作は WARN
- `src/main/java/com/example/bihin/config/DataInitializer.java` 70〜83行: `log.warn("APP_PASSWORD が設定されていません` — 本番ではパスワードを出さない分岐と、開発用だけ出す分岐
- `src/main/resources/application.properties` 14〜15行: `logging.level.com.example.bihin=INFO` — レベルの設定（`application-dev.properties` 8〜9行で DEBUG）
- `src/test/java/com/example/bihin/service/BusinessLogTest.java` 63〜69行: `doesNotContain("佐藤")` — ログに名前が出ないことをテストで守る

### 起動して見える画面の変化
- 画面は変わらない。見せるのは端末（または Render の Logs）
- 借りると: `INFO … c.example.bihin.service.LoanService : 貸出: loanId=1 itemId=1 assetCode=PJ-001 userId=2 dueDate=2026-10-20`
- 返すと: `INFO … 返却: loanId=1 itemId=1 userId=2 returnedBy=2 overdue=false`
- 起動時（`dev`・`APP_PASSWORD` なし）: `WARN … APP_PASSWORD が未設定のため、初期の利用者のパスワードを自動で作りました: …`（**収録では映さないか、`.env` に `APP_PASSWORD` を入れてから起動する**）

### 確かめる操作手順
1. `.env` に `APP_PASSWORD` を入れて起動（パスワードの行を出さないため）
2. 借りる → 返す → 端末の2行を読む（日時・レベル・クラス名・本文）
3. 検索して DEBUG の行を見せ、`LOGGING_LEVEL_COM_EXAMPLE_BIHIN=WARN` で起動し直して INFO・DEBUG が消えることを見せる

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| 貸出中の備品を古い画面からもう一度借りる | 画面: この備品は貸出中のため借りられません／ログ: `WARN … 貸出を断りました: itemId=1 status=ON_LOAN userId=3` |
| `LoanService` の `log.info` に `user.getDisplayName()` を足して `.\mvnw.cmd test` | `BusinessLogTest` の「ログには利用者の名前も利用者名も出ない」が赤 |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- ログインの成功・失敗はログに残していない（利用者名を出さずに残す設計が要るため、この講座では扱わない）
- 備品の登録・編集・削除、権限の変更はログに残していない（貸出・返却・予約に絞った）
- 予約のルール違反（重なり）は例外で画面に返すだけで、ログには残していない
- 開発用（`dev`）では、`APP_PASSWORD` が無いと初期パスワードがログに1回出る。「アプリ開発」の講座の間に Render に置いたアプリ（`dev` で動く）で `APP_PASSWORD` を入れていない場合、Render の Logs に出る → 第17回の README のとおり、Render には `APP_PASSWORD` を入れる
- ログの日時は、動かしている機械の時刻帯。Render では UTC → 第11回

---

## 公開・運用 第8回（j4-08）Actuator で状態を見る

開始タグ `j4-07` → 終了タグ `j4-08`。テスト 142件。

### 中心になるコード
- `src/main/resources/application.properties` 5〜13行: `management.endpoints.web.exposure.include=health,info,metrics` — 公開する URL、`health` の内訳を見せる相手、`info` の内容
- `src/main/java/com/example/bihin/config/SecurityConfig.java` 29〜31行: `.requestMatchers("/actuator/**").hasRole("ADMIN")` — `health`・`info` はだれでも、ほかは管理者だけ
- `src/test/java/com/example/bihin/web/ActuatorTest.java` 26〜41行: `jsonPath("$.components.db.status")` — ログインなしでは内訳が出ず、管理者には出る
- `src/test/java/com/example/bihin/web/ActuatorTest.java` 74〜80行: `get("/actuator/env")` — 公開していないものは管理者でも 404

### 起動して見える画面の変化
- `/actuator/health`: ログインなし → `{"groups":["liveness","readiness"],"status":"UP"}`／`admin` → `components`（`db`・`diskSpace`・`ping` など）付き
- `/actuator/info`: `{"app":{"name":"bihin","description":"Equipment lending and reservation app"}}`
- `/actuator/metrics`: `{"names":["application.ready.time", … ,"jvm.memory.used", …]}`

### 確かめる操作手順
1. シークレットウィンドウ（ログインなし）で `/actuator/health`
2. `admin` でログインして `/actuator/health`・`/actuator/metrics`・`/actuator/metrics/jvm.memory.used`
3. `sato` で `/actuator/metrics`（403）

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `sato` で `/actuator/metrics` | この操作はできません／エラー番号: 403 |
| `admin` で `/actuator/env` | ページが見つかりません／エラー番号: 404（公開していない） |
| ログインなしで `/actuator/metrics` | ログイン画面へ送られる |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- `/actuator/health` の応答に `groups`（`liveness`・`readiness`）が付く。第1回や撮影済みの第4回の教材では `{"status":"UP"}` と書いている。Render 上の実際の表示は未検証
- metrics を外部の監視サービスに送る・グラフにする・通知する、は扱わない（見るだけ）
- 独自の metrics（貸出の回数など）は作っていない。貸出の記録はログ（第7回）と DB で追う
- `info` は自分で書いた固定の文字だけ。版番号や Git のコミットは出していない

---

## 公開・運用 第9回（j4-09）変更を安全に出す流れ

開始タグ `j4-08` → 終了タグ `j4-09`。テスト 142件（アプリとテストのコードは変えていない）。

### 中心になるコード
- `.github/workflows/test.yml` 1〜22行: `- run: ./mvnw test` — ワークフローの全文。きっかけ（`on`）・機械（`runs-on`）・手順（`steps`）
- `.github/workflows/test.yml` 4〜7行: `pull_request:` — `main` への push と Pull Request で動く
- `.github/workflows/test.yml` 15〜20行: `java-version: "21"` — Java 21 の用意

### 起動して見える画面の変化
- アプリは変わらない。見せるのは GitHub の画面（Actions の実行、Pull Request のチェック、マージ）と Render の Deploys

### 確かめる操作手順
1. ブランチを作って小さな変更（画面の文言など）→ push → Pull Request
2. チェックが緑になるのを待つ → マージ
3. Render の Deploys に新しい行が出るのを見せる

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `LoanService.DEFAULT_LOAN_DAYS` を 8 にして Pull Request | Actions が赤。ログに `Tests run: …, Failures: …` と、`返却期限を省くと7日後になる` などの失敗したテスト（自分の PC で `.\mvnw.cmd test` しても同じ。制作時は自分の PC でのみ確認） |
| `test.yml` の `./mvnw test` を `./mvnw tset` に | Actions が赤（`Unknown lifecycle phase "tset"`） |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- ワークフローがあるだけでは、赤のままマージできる。止めるにはブランチの保護（GitHub の設定。コードではない）が要る
- GitHub Actions 上での実行結果は、原本のリポジトリへ push した時点の結果を報告に書く（教材の受講者のリポジトリでの確認は別）
- `j4-08` までのタグは、`mvnw` に実行の許可が付いていない（Mac / Linux では `chmod +x mvnw` が要る）。過去のタグは打ち直していない。README の「起動」に注記を足した
- デプロイ前に Render 側でテストは走らない（Dockerfile は `-DskipTests`）。`main` に直接 push すれば、赤いコードも本番に出る
- スキーマの変更を伴うデプロイの戻し方 → 第10回

---

## 公開・運用 第10回（j4-10）Flyway とバックアップ

開始タグ `j4-09` → 終了タグ `j4-10`。テスト 144件。PostgreSQL（Neon）での適用は 2026-10-20 に確かめた（`j4-09` までに表ができていた DB で、baseline → V2 だけが流れ、`flyway_schema_history` は2行。記録は render-check の `results/c2-c3-flyway.txt`）。**Neon の復元と `pg_dump` は未検証。**

### 中心になるコード
- `src/main/resources/db/migration/V1__create_tables.sql` 17〜27行: `create table items (` — いまのテーブルを SQL に書き起こしたもの（全5テーブル。1〜46行）
- `src/main/resources/db/migration/V2__add_users_created_at.sql` 1〜11行: `alter table users add column created_at` — 列の追加を3段に分ける
- `src/main/java/com/example/bihin/domain/AppUser.java` 36〜38行: `private LocalDateTime createdAt;` — SQL に合わせて Entity に足した列
- `src/main/resources/application.properties` 18〜25行: `spring.jpa.hibernate.ddl-auto=validate` — 作るのは Flyway、Hibernate は確かめるだけ。既存の DB は V1 適用済みとみなす
- `src/test/java/com/example/bihin/config/MigrationTest.java` 25〜31行: `containsExactly("1", "2")` — 番号順にすべて適用されていること

### 起動して見える画面の変化
- 起動ログに Flyway の行（`Migrating schema "PUBLIC" to version "1 - create tables"` → `"2 - add users created at"` → `Successfully applied 2 migrations to schema "PUBLIC", now at version v2`）
- 利用者管理（`/admin/users`）に「登録日」の列

### 確かめる操作手順
1. 起動してログの Flyway の行を読む
2. `admin` で利用者管理を開き、登録日を見せる
3. 2つの SQL ファイルと `AppUser.java` を並べて、列と Entity の対応を見せる

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `V2` の `created_at` を4か所すべて（`where` の中を含む。3か所だけだと V2 そのものが失敗する）`created` に書き換えて起動（H2 は毎回空なので、書き換えた SQL がそのまま適用される） | 起動に失敗。`Schema validation: missing column [created_at] in table [users]`（制作時に確認） |
| ファイルに残る DB（例: 環境変数 `SPRING_DATASOURCE_URL=jdbc:h2:file:./tmpdb` で1回起動して止める）で、適用済みの `V1` の末尾にコメントを1行足して起動 | 起動に失敗。`Validate failed: Migrations have failed validation`／`Migration checksum mismatch for migration version 1`（制作時に H2 のファイル DB で確認。メモリ DB では再現できない）。**baseline した DB（本番と同じ立場）では、V1 を書き換えても止まらない**（V1 は流していないので検査の値が記録に無い）。書き換えで止まるのは V2 から（`Migration checksum mismatch for migration version 2`） |
| ロールバック（Render の Deploys → Rollback）で `j4-10` から `j4-09` へ戻す | DB は戻らない（`flyway_schema_history` と `users.created_at` は残り、`j4-09` はそのまま起動）。Settings → Deploy の Auto-Deploy が **Off** に切り替わる（On Commit に戻す）。2026-10-20 に確認 |
| `application.properties` の `ddl-auto` を `update` に戻す | 動くが、SQL に書いていない列を Hibernate が勝手に足すようになる（Flyway の記録と実物がずれる） |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- V1 は「`ddl-auto=update` が PostgreSQL に作っていたはずの形」を手で書き起こしたもの。2026-10-20 に Neon で比べた結果: 型・長さ・索引の数は同じ。違うのは、制約の名前（Hibernate の `uk…`・`fk…` と PostgreSQL の既定の名前）、`items.status`・`reservations.status` の CHECK 制約（Hibernate が作った本番の表にだけある）、`items.version` の NOT NULL（本番の表だけ）、列の並び。Hibernate が作り baseline した本番の DB（`j4-10`）は `validate` を通って起動した（V1 から作った DB は SQL Editor で V1・V2 を流して比べただけで、アプリはつないでいない）。本番に出す前に Neon のブランチで試す（手元から Neon につなぐ手順は未検証）
- 第21回で足した `items.version` は、既存の行では空（NULL）のまま。V1 でも NULL を許している。既存の行に 0 を入れる SQL（`update items set version = 0 where version is null`）は、マイグレーションに入れていない（H2 では不要で、PostgreSQL で未検証のため）。必要なら V3 として足す
- 「未返却の貸出は備品ごとに1件」「同じ備品の予約は重ならない」は DB の制約にしていない（アプリと楽観ロックで守っている）
- マイグレーションの巻き戻し（down）は扱わない。戻すときは、次の番号で打ち消す SQL を書くか、バックアップから復元する
- 登録日時（`created_at`）は、動かしている機械の時刻帯で記録される → 第11回

---

## 公開・運用 第11回（j4-11-start）不具合に対応する — 開始状態

開始タグ `j4-10` → このタグ `j4-11-start`（**教材用に不具合を入れた版**）→ 終了タグ `j4-11`（直した版）。テスト 144件（不具合があっても緑）。

### 中心になるコード
- `src/main/java/com/example/bihin/config/ClockConfig.java` 12〜15行: `return Clock.systemUTC();` — 意図的に入れた不具合。アプリの「今日」が UTC で決まる
- `src/main/java/com/example/bihin/service/TodayService.java` 21〜23行: `return LocalDate.now(clock);` — 「今日」はこの時計の時刻帯で決まる
- `src/main/java/com/example/bihin/domain/Loan.java` 54〜58行: `public boolean isOverdue(LocalDate today)` — 延滞は「今日」との比較。「今日」がずれると延滞の表示がずれる

### 起動して見える画面の変化
- 日本時間 0:00〜8:59 の間だけ: トップの「今日は 2026/10/07 です。」が昨日の日付。返却期限が昨日の貸出に「延滞」が付かない。借りると貸出日が昨日、既定の返却期限が6日後
- 9:00 以降は正しく見える（だから気づきにくい）

### 確かめる操作手順
1. （収録が日本時間 0:00〜8:59 でなければ、画面では再現しない。テストで見せる）README の再現用のテストを足して `.\mvnw.cmd test -Dtest=ClockZoneTest` → 赤
2. Render の Logs の日時が `Z`（UTC）で出ていることを見せ、報告の時刻（日本時間）との9時間の差を説明する（Render の画面は未検証）

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| 再現用のテストを足して実行 | `ClockZoneTest` が赤。`expected: 2026-10-08 … but was: 2026-10-07`（制作時に確認） |

### この回の時点で残っている穴と、それを塞ぐ回
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- このタグは不具合入り。受講者が使い続ける版ではない（演習の開始状態）。直すのは `j4-11`
- 同じ原因のずれは、`j3-02`〜`j4-10` を Render（UTC）で動かしたときにも起きている（`Clock.systemDefaultZone()` が機械の時刻帯を使うため）。自分の PC（日本時間）では起きない

---

## 公開・運用 第11回（j4-11）不具合に対応する — 直した状態

開始タグ `j4-11-start` → 終了タグ `j4-11`（`main` にも入っている）。テスト 147件。

### 中心になるコード
- `src/main/java/com/example/bihin/config/ClockConfig.java` 13〜20行: `Clock.system(BUSINESS_ZONE)` — 直した箇所。時刻帯をコードで決める
- `src/test/java/com/example/bihin/config/ClockZoneTest.java` 16〜27行: `Instant.parse("2026-10-07T15:30:00Z")` — 時刻を固定して再現したテスト（日本時間 0:30）
- `src/test/java/com/example/bihin/config/ClockZoneTest.java` 29〜36行: `loan.isOverdue(today)` — 延滞の表示に効くことを確かめるテスト

### 起動して見える画面の変化
- 日本時間 0:00〜8:59 でも、トップの「今日は」が正しい日付になり、返却期限が昨日の貸出に「延滞」が付く（それ以外の時間帯は、直す前と同じに見える）

### 確かめる操作手順
1. `git diff j4-11-start j4-11 -- src/main` で、直したのが `ClockConfig.java` の数行であることを見せる
2. `.\mvnw.cmd test -Dtest=ClockZoneTest` → 緑
3. `Clock.systemUTC()` に戻して同じテスト → 赤 → 元に戻す

### わざと失敗させる操作と、出るメッセージ
| 操作 | 出るもの |
|---|---|
| `ClockConfig` を `Clock.systemUTC()` に戻して `.\mvnw.cmd test -Dtest=ClockZoneTest` | 3本とも赤。`expected: 2026-10-08 … but was: 2026-10-07` など（制作時に確認） |

### この回の時点で残っている穴と、それを塞ぐ回（最終状態で残っているもの）
- 返却期限に過去の日を指定すると、他人の予約があっても借りられる（「今日〜返却期限」の期間が逆転し、予約の確認をすり抜ける）→ タグ `final` で塞いだ（`borrow` に「返却期限は今日以降」の検査）
- 登録日時・更新日時（`createdAt`・`updatedAt`）は機械の時刻帯で記録される。Render（UTC）では、画面に9時間前の時刻が出る。直していない（README に明記）
- 時刻帯は `Asia/Tokyo` に固定。ほかの国で使う・利用者ごとに時刻帯を変える、は扱わない
- Render・Neon での動作は、この最終状態では確かめていない（未検証）
- ここまでの各回の「残っている穴」のうち、最終状態でも残っているもの: 初期の3人が同じパスワードでパスワード変更の画面が無い／ログインの試行回数の制限が無い／編集画面は他人の変更を上書きしうる／未返却の貸出と予約の重なりを DB の制約では守っていない／管理番号を同時に重複登録すると 500 のエラー画面／API は一覧の取得だけ／ログインや備品の編集はログに残していない

---

## 完成形（final）

開始タグ `j4-11` → 終了タグ `final`。テスト 151件。各回のタグは動かしていない。教材が完成見本として指すのは、この次の `final-2`（公開・運用 第12回 後編など）。

### `j4-11` との違い
- `LoanService.borrow` が「返却期限は今日以降」を確かめる（`InvalidDueDateException`「返却期限は今日以降にしてください」）。詳細の返却期限の入力に `min`＝今日
- そのため、**第15回の確認手順1（過去の日で借りて延滞を見せる）は `final` では使えない**。`j3-15`〜`j4-11` のタグでは使える。`final` で延滞を見せるには、テスト（`LoanServiceTest`・`ClockZoneTest`）か、返却期限を今日にして翌日に開く
- README の第1〜15回の節のうち、実際に動かして事実と違った記述を直した（コマンドの書き方 `.\mvnw.cmd`、タグを切り替えたら `clean`、第1・3・4・6・7・10・15回の想定失敗）
- `docs/design.md` を最終形に合わせた

### 最終状態で残っている穴（塞いでいないもの）
（`final` を作った時点の一覧。その後の実機検証〔2026-10-17・20・21〕で分かったことを括弧で足した）
- Render・Neon・PostgreSQL・Docker での動作は未検証（その後、Render と Neon での起動・一周・Flyway の移行は `final`〜`final-3` で確かめた。Docker でのビルドは `final-4` の節）
- ログイン画面へのリダイレクトが絶対 URL（`http://…`）。Render では http 経由の1往復・Cookie に Secure が付かない見込み（未確認）。`server.forward-headers-strategy` は設定していない（効くことは 2026-10-14 に自分の PC で確かめた: `framework` は `Location` だけ https、`native` は `Location` が https になり Cookie に `Secure` も付く。→ その後、Render 上では指定なしのままで `Location` が `https://…/login`、Cookie に `Secure` が付くことを確かめた〔2026-10-17〕。設定は要らない）
- Render の生存確認は DB 込みの `/actuator/health`（Neon の休止で失敗しうる。未検証。→ 実機検証では、Render と Neon の両方が止まった状態からの最初の応答は 83 秒で 200、Events に失敗や再起動の行は出なかった）。`/actuator/health/liveness` をログインなしで開けるのは `j4-08` から（`j4-04` では 302 でログイン画面へ。README 第4回）
- `render.yaml` に `APP_PASSWORD` は無い。`j4-04` の時点では、初期の利用者のパスワードは起動のたびに自動で作られ、その値が Logs に出る（自分で決めた値ではない）。第5回で Environment に手で足す
- Flyway の baseline は「V1 と本番の形が同じ」と仮定しているだけで、確かめていない（README 第10回。→ 2026-10-20 に Neon で比べた: 型・長さ・索引の数は同じ、制約の名前・CHECK・`items.version` の NOT NULL・列の並びが違う。第10回の節）
- 登録日時・更新日時は機械の時刻帯で記録される（Render では9時間ずれて表示。→ `final-3` で日本時間で記録するように直した）
- 初期の3人が同じパスワード／パスワード変更の画面なし／試行回数の制限なし／権限の変更は再ログインまで効かない
- 編集画面は他人の変更を上書きしうる／未返却の貸出と予約の重なりを DB の制約では守っていない

---

## 完成形（final-2）

開始タグ `final` → 終了タグ `final-2`。テスト 178件。各回のタグ・途中のタグ・`final` は動かしていない。この続きが `final-3`・`final-4`（`main` の最新は `final-4`）。塞いだ穴の表（`final` で起きること／`final-2`／変えたファイル）と、各回の節と違ってくる所の表は、README の最後の節「完成形（final-2）」にある。

### 原稿に関係すること
- 教材が「残っている穴」として扱っているもののうち、`final-2` で塞がったもの: 「前へ」「次へ」が `sort`・`size` を引き継がない（第13回）／備品を全部消して起動し直すと起動しない（第14回・公開運用編 第5回）／空の備考が「（なし）」にならない（第11・12回）／`role=X` が 500（第18・19回）／無いカテゴリ番号が 404 の文・無い番号の削除が「削除しました」・`/error` で「エラー番号: 999」（第19回）／404・403・ログインの失敗がログに残らない（第19回・公開運用編 第7回）／検索語がログに出る・予約を断るたびの Hibernate の警告（公開運用編 第7回）／409 の画面のテストが無い・編集画面は他人の変更を上書きしうる（第21回）／テストの出力に初期パスワードの行が出る（第17・20回）
- 各回のタグでは、これらは今までどおり起きる（「残っている」という説明と演習は、その回のタグではそのまま成り立つ）
- 足した画面の文: 「権限は USER か ADMIN のどちらかです」「選んだカテゴリが見つかりません。カテゴリを選び直してください」「ほかの人が先にこの備品を更新しました。入力した内容は保存していません。いまの状態を確かめてから、もう一度編集してください」
- 足したログの行: `見つかりません: status=404 method=… path=… userId=…`（INFO）、`権限がありません: status=403 … reason=denied|csrf`（WARN）、`ログインに失敗しました（利用者名とパスワードは記録しません）`（WARN）。検索のログは `検索: qLength=…`
- コードの形の変更: `ItemService.update` の引数に `version` が増えた／`ItemRepository.findByIdForReservation` は無くなった（`ReservationService` が `EntityManager.lock` で版番号の印を付ける）／`web/AccessLog`・`web/NotFoundLogFilter`・`web/DirectErrorPathFilter`・`src/test/resources/config/application.properties` が増えた

### 最終状態で残っている穴（塞いでいないもの）
README「完成形（final-2）」の「`final-2` でも残っているもの」を参照（Render・Neon・PostgreSQL・Docker は未検証／検索し直すと並べ替えと件数は引き継がれない／`sort=nam` は 500・`status=XYZ` は 400／登録日時・更新日時は機械の時刻帯／初期の3人が同じパスワード ほか）。

## 完成形（final-3）

開始タグ `final-2` → 終了タグ `final-3`。テスト 180件。各回のタグ・途中のタグ・`final`・`final-2` は動かしていない。`main` の最新はこの次の `final-4`。

### 原稿に関係すること
- 公開先（Render の機械は UTC）で、登録日時・更新日時が9時間前で記録されていた（`LocalDateTime.now()` が機械の時刻帯を使うため）。`final-3` では `ClockConfig.BUSINESS_ZONE`（日本時間）で記録する。「今日」・貸出日・返却期限は、公開・運用 第11回で `Clock` に寄せたので、`j4-11` から正しい
- 各回のタグでは、公開先で登録日時・更新日時が9時間前に出る（自分の PC では日本時間なので起きない）。「公開・運用」の講座の回で画面の日時を見せるときは、この点を添える
- 教材が完成見本として指すタグは、この次の `final-4`

### 最終状態で残っている穴（塞いでいないもの）
README「完成形（final-3）」の「`final-3` でも残っているもの」を参照（上の final-2 の節の一覧は、final-2 の時点のもの）

## 完成形（final-4）

開始タグ `final-3` → 終了タグ `final-4`。テスト 180件。変えたのは Dockerfile だけ（クラスの記録〔CDS〕を2段目の JRE で作る）。`main` の最新はこの状態。

### 原稿に関係すること
- 公開・運用 第3回（Dockerfile を読む）は `j4-03` の Dockerfile を読む。この形では公開先で記録が使われない（`[warning][cds] …checksum verification failed.`）。第3回では、この警告と直し方を「残っている穴」として扱い、`final-4` で直したと言う
- 教材が完成見本として指すタグは `final-4`
