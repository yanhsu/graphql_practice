# Spring Querydsl GraphQL Starter

這是一個最小化的 Spring Boot 範本，示範如何結合 Spring for GraphQL 與 Querydsl，並使用內嵌的 H2 資料庫完成資料查詢與寫入。專案提供：

- GraphQL Query 與 Mutation 範例
- Querydsl `JPAQueryFactory` 進行條件式查詢
- H2 記憶體資料庫與預載資料
- 整合測試示範如何使用 `GraphQlTester`

## 快速開始

1. 建置與測試（需本機安裝 JDK 21 與 Maven 3.6.3 以上版本）
   ```powershell
   mvn clean test
   ```
2. 啟動應用程式
   ```powershell
   mvn spring-boot:run
   ```
3. 開啟 GraphiQL (開發工具)：`http://localhost:8080/graphiql`

## 範例查詢

```graphql
query {
  books(genre: "Technology") {
    id
    title
    author
  }
}
```

```graphql
mutation {
  createBook(input: { title: "GraphQL Patterns", author: "Casey Watts", genre: "Technology", publishedYear: 2024 }) {
    id
    title
  }
}
```

## 專案結構

- `src/main/java`：核心應用程式、Querydsl 設定與 GraphQL 控制器
- `src/main/resources/graphql`：GraphQL schema 定義
- `src/main/resources/data.sql`：預載書籍資料
- `src/test/java`：整合測試案例

## 設定重點

- `application.yml` 啟用 H2 Console (`/h2-console`) 與 GraphiQL
- `pom.xml` 加入 `querydsl-apt` annotation processor，自動產生 `Q` 類別

## 下一步建議

- 擴充 GraphQL Schema，例如加入分頁、排序或 Subscription
- 引入授權機制保護敏感資料
- 使用持久性資料庫（如 PostgreSQL）取代內嵌 H2
