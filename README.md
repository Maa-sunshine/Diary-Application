# Diary-Application

出来事（事実）と、気分・解釈・分析を切り分けて記録する「マインド＆ロジック感情日記」です。

- 設計：[REQUIREMENTS.md](REQUIREMENTS.md)
- 開発ルール：[AGENTS.md](AGENTS.md)

## 準備

- Java 21
- PostgreSQL 18 または 19（Mac では [Postgres.app](https://postgresapp.com/downloads) が簡単です）

PostgreSQL を起動し、DBeaver などで日記用のデータベースを作ります。

```sql
CREATE DATABASE diary;
```

テーブルは、アプリを起動したときに Flyway が自動で作ります。

初期設定では、PC のユーザー名・パスワードなしで `localhost:5432` に接続します。違う場合は、環境変数 `DB_URL`、`DB_USERNAME`、`DB_PASSWORD` を設定するか、`application-local.yml.example` を使ってください。

## 起動方法

- STS：`File > Import > Maven > Existing Maven Projects` でこのフォルダを選び、`DiaryApplication` を右クリックして `Run As > Spring Boot App`
- ターミナル：`./mvnw spring-boot:run`

起動したら、Postman で `GET http://localhost:8080/api/moods` を送ると、気分の選択肢が4件返ります。

## テスト

```bash
./mvnw test        # PostgreSQL が不要なテスト
./mvnw test -Pdb   # すべてのテスト。先に CREATE DATABASE diary_test; が必要
```
