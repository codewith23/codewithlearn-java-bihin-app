-- 利用者に登録日時の列を足す（設計メモにあったが、作っていなかった列）
-- すでに行があるテーブルに「空を許さない列」を足すときは、3段に分ける

-- 1. まず、空を許す列として足す
alter table users add column created_at timestamp(6);

-- 2. いまある行に値を入れる
update users set created_at = current_timestamp where created_at is null;

-- 3. 全部の行に値が入ったので、空を許さないようにする
alter table users alter column created_at set not null;
