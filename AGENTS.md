# AGENTS.md

Claude Code と Codex の共通ルール。Claude Code は `CLAUDE.md`（中身は `@AGENTS.md` の1行）からこのファイルを読む。

## 最初に読むもの

- 仕様は `REQUIREMENTS.md` を正とする。書かれていない仕様は推測で実装せず、質問する。
- 仕様を変えるときは、コードと同じプルリクエストで `REQUIREMENTS.md` も直す。

## 技術

Java 21 / Spring Boot 4.2 系 / Maven / PostgreSQL 18 または 19 / Flyway / Spring Data JPA / JUnit。画面は `static/` の HTML・CSS・JavaScript。開発ツールは STS 5.4.0。

Spring Boot 4 は 3 系と名前が違うものがある。古い例を写さず、公式ドキュメントで確認する。

- Web：`spring-boot-starter-webmvc`、テストは `spring-boot-starter-webmvc-test`
- Flyway：`spring-boot-starter-flyway` と `flyway-database-postgresql`
- モック：`@MockBean` ではなく `@MockitoBean`

## コマンド

- 起動：`./mvnw spring-boot:run -Dspring-boot.run.profiles=local`
- 通常のテスト（DB 不要）：`./mvnw test`
- DB テスト（テスト用の PostgreSQL が必要）：`./mvnw test -Pdb`

## 設計のルール

- 依存の向きは Controller → Service → Repository のみ。Controller から Repository を直接呼ばない。
- Entity を JSON として返さない。Service の中で DTO に変換する。
- `spring.jpa.open-in-view: false`、`spring.jpa.hibernate.ddl-auto: validate` とする。
- テーブルの変更は Flyway の新しい SQL で行う。適用済みの SQL は書き換えない。
- リクエストの DTO は record とし、コンストラクタで前後の空白を `strip()` で除く（全角スペースだけの入力も未入力として扱うため）。任意の項目（`analysis`、`nextAction`、`selfPraise`）は、空なら `null` にする。
- 「今日」と更新日時は、注入した `Clock` から取る。
- エラーは `ProblemDetail` に統一し、例外の詳細や SQL をレスポンスに含めない。

## セキュリティ

- リポジトリは公開。パスワード、`.env`、`application-local.yml`、日記の実データをコミットしない。
- ログイン機能がないため `server.address: 127.0.0.1` とし、CORS を許可しない。
- 画面で入力値を表示するときは `textContent` を使い、`innerHTML` に入れない。

## テスト

- Service：JUnit と Mockito の単体テスト。
- Controller：`@WebMvcTest`。正常、入力エラー、404 を確認する。
- Repository：本物の PostgreSQL で確認し、`@Tag("db")` を付ける。H2 は使わない。
- テストを消したり無効にしたりして通さない。

## 分担と進め方

- 設計、複雑な実装、レビューは Claude Code。定型の実装、テスト、修正は Codex。担当は `REQUIREMENTS.md` の実装ステップの表に従う。
- 1ステップを1ブランチ、1プルリクエストにし、ほかのステップの変更を混ぜない。
- Codex の変更は、Claude Code がレビューしてからマージする。
- 完了の報告には、変更内容とその理由、実行したテストと結果を日本語で書く。
