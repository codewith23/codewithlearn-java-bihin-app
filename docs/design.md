# 備品アプリ 設計メモ

第10回で決めた「画面・テーブル・権限・状態遷移」。以降の回はこの表に沿って作る。

## 1. 想定する使われ方

小さな組織（部署・教室・サークル程度）で、プロジェクター・カメラ・工具などの備品を、誰が・いつまで借りているかを管理し、先の予定を予約できるようにする。利用者は自分で借りて返し、管理者は備品と利用者を管理する。

## 2. 画面一覧

| 画面 | URL | 誰が | 内容 | 作る回 |
|---|---|---|---|---|
| ログイン | `/login` | 全員 | 利用者名とパスワード | 第17回 |
| トップ | `/` | ログイン済み | 貸出中・延滞の注意 | 第15・16回 |
| 備品一覧 | `/items` | ログイン済み | 検索（名前・状態）、並べ替え、ページ送り | 第9・11・13回 |
| 備品詳細 | `/items/{id}` | ログイン済み | 情報、現在の状態、貸出履歴、「借りる」「返す」 | 第11・15回 |
| 備品登録・編集 | `/items/new`・`/items/{id}/edit` | 管理者 | 名前・管理番号・カテゴリ・状態・備考 | 第9・12・14回 |
| 貸出 | `POST /items/{id}/loans` | ログイン済み | 返却期限を指定して借りる | 第15回 |
| 返却 | `POST /loans/{id}/return` | 借りた本人・管理者 | 返却を記録 | 第15回 |
| 予約登録 | `/items/{id}/reservations/new` | ログイン済み | 開始日・終了日 | 第16回 |
| 予約取消 | `POST /reservations/{id}/cancel` | 予約した本人・管理者 | 取消を記録 | 第16回 |
| 自分の履歴 | `/my` | ログイン済み | 自分の貸出・予約の一覧 | 第16回 |
| 利用者管理 | `/admin/users` | 管理者 | 利用者の一覧・権限の変更 | 第18回 |
| エラー | `/error` | 全員 | 利用者向けの文言 | 第19回 |
| 備品 API | `GET /api/items` | ログイン済み | JSON で一覧 | 第22回 |

## 3. テーブル

テーブル名は複数形で、Entity に `@Table(name = "...")` で明示する。

| テーブル | Entity | 主な列 | 備考 |
|---|---|---|---|
| `items` | `Item` | `id`, `name`, `asset_code`（管理番号・一意）, `category_id`, `status`（`AVAILABLE`／`ON_LOAN`／`RETIRED`）, `note`, `created_at`, `updated_at`, `version` | `category_id` は第14回、`updated_at` は第12回、`version` は第21回 |
| `categories` | `Category` | `id`, `name`（一意） | 第14回 |
| `users` | `AppUser` | `id`, `username`（一意）, `password_hash`, `display_name`, `role`（`USER`／`ADMIN`）, `created_at` | 第14回で作る。`password_hash` は第17回 |
| `loans` | `Loan` | `id`, `item_id`, `user_id`, `loaned_at`, `due_date`, `returned_at`（null＝貸出中） | 第15回。延滞は「`due_date` が今日より前 かつ `returned_at` が null」で計算（状態として持たない） |
| `reservations` | `Reservation` | `id`, `item_id`, `user_id`, `start_date`, `end_date`, `status`（`ACTIVE`／`FULFILLED`／`CANCELLED`）, `created_at` | 第16回 |

## 4. 権限（第17〜18回で実装）

| 操作 | USER | ADMIN |
|---|---|---|
| 備品の閲覧・検索 | ○ | ○ |
| 借りる・予約する | ○（自分として） | ○ |
| 返す・予約を取り消す | 自分の分のみ | すべて |
| 備品の登録・編集・廃棄 | × | ○ |
| 利用者の管理 | × | ○ |
| 備品 API | ○ | ○ |

## 5. 状態遷移

備品（`items.status`）:

```
AVAILABLE ──借りる──▶ ON_LOAN ──返す──▶ AVAILABLE
AVAILABLE ──廃棄する（管理者）──▶ RETIRED（終端。貸出・予約不可）
```

予約（`reservations.status`、第16回）:

```
ACTIVE ──期間内に本人が借りた──▶ FULFILLED
ACTIVE ──取り消した／期間が過ぎた──▶ CANCELLED
```

業務ルール（Service で守り、JUnit で確かめる）:

1. 借りられるのは `AVAILABLE` の備品だけ。`ON_LOAN`・`RETIRED` への貸出は例外で止める（第15回）
2. 借りようとする期間が他人の `ACTIVE` な予約と重なるときは借りられない。自分の予約と重なるときは借りられ、その予約は `FULFILLED` になる（第16回）
3. 同じ備品の `ACTIVE` な予約どうしは期間が重ならない（第16回）
4. 返却は借りた本人か管理者だけ。返却済みの貸出は再度返却できない（第15回・第18回）
5. 2人が同時に同じ備品を借りようとしたら、片方は失敗して画面にその旨が出る（第21回）

## 6. 固定値（全回で揃える）

| 要素 | 値 |
|---|---|
| 備品の例 | プロジェクター（PJ-001）／デジタルカメラ（CAM-001）／電動ドライバー（TOOL-001）／三脚（CAM-002） |
| カテゴリ | 映像機器／撮影機材／工具 |
| 利用者の例 | 管理者 `admin`（表示名: 管理者）／利用者 `sato`（佐藤）／利用者 `tanaka`（田中） |
| 返却期限の既定 | 貸出日から7日 |
| 日付の表示 | `2026/10/07` |
