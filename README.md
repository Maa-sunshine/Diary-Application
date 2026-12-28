# Diary-Application

出来事（事実）と、気分・解釈・分析を切り分けて記録する「マインド＆ロジック感情日記」です。

- 設計：[REQUIREMENTS.md](REQUIREMENTS.md)
- 開発ルール：[AGENTS.md](AGENTS.md)

## 起動方法

Java 21 が必要です。

- STS：`File > Import > Maven > Existing Maven Projects` でこのフォルダを選び、`DiaryApplication` を右クリックして `Run As > Spring Boot App`
- ターミナル：`./mvnw spring-boot:run`

起動したら、Postman で `GET http://localhost:8080/api/moods` を送ると、気分の選択肢が4件返ります。

## テスト

```bash
./mvnw test
```
