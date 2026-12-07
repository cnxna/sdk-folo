# Docs

本目录存放 `sdk-folo`（Folo / Follow API v3 软件开发工具包）的项目文档。

## 目录说明

| 文档 | 说明 |
|------|------|
| README.md | 本文档，文档索引与参考链接 |

## 模块概览

| 包 | 说明 |
|----|------|
| `io.github.cnxnc.sdk.folo` | 客户端入口 `FoloClientV3`，封装 API v3 的 HTTP 请求与结果解析 |
| `io.github.cnxnc.sdk.folo.c` | 常量类 `FoloConst`，集中维护接口地址与常用字段名 |
| `io.github.cnxnc.sdk.folo.model` | 通用模型：`Feed`、`FeedEntry`、`FeedList`、`User`、`Media`、`Analytics`、`FoloRestResult`、`TypeReference` |
| `io.github.cnxnc.sdk.folo.rio` | 接口返回结构：`RankingItemRo`、`SubscriptionRo`、`TransactionRo`、`FeedInfoItemRo`、`ListInfoItemRo`、`UserInfoRo`、`UserRo` |
| `io.github.cnxnc.sdk.folo.util` | 工具类：`ExtJSONUtil`（JSON 解析封装）、`ValueTransformer`（布尔值转换） |

## 调用约定

- 所有接口均为 HTTP GET，通过 `BaseHTTP` 发起请求；
- 请求需携带登录 Cookie（`authjs.session-token`、`__Secure-better-auth.session_token`），
  由使用者在构造 `FoloClientV3` 时传入，仓库内不含真实凭据；
- 返回结果统一包装为 `FoloRestResult<T>`，包含 `code` 与 `data`；
- 泛型反序列化通过 `TypeReference` 匿名子类保留类型信息。

## 参考文档

- [Folo 官方网站](https://app.folo.is/)
