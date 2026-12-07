# sdk-folo

Folo（Follow）API v3 软件开发工具包。

## 技术栈

- Java 21
- Maven（groupId: `io.github.cnxnc` / artifactId: `sdk-folo`）
- JUnit 6（junit-jupiter）
- 基础工具库：[autil-core](https://github.com/ACANX/AUtil)（`com.acanx.util:autil-core:1.3.1`）
- JSON 库：[json-core](https://github.com/ACANX/AUtil) + `json-jackson`（`com.acanx.util:json-core:1.3.1`）
- 模型层使用 Lombok；接口字段名用 Jackson `@JsonProperty` 固定

## Maven 依赖

```xml
<dependency>
    <groupId>io.github.cnxnc</groupId>
    <artifactId>sdk-folo</artifactId>
    <version>0.0.3</version>
</dependency>
```

## 包结构

| 包 | 说明 |
| --- | --- |
| `io.github.cnxnc.sdk.folo` | 客户端入口 `FoloClientV3` |
| `io.github.cnxnc.sdk.folo.c` | 常量 `FoloConst`（接口地址、字段名等） |
| `io.github.cnxnc.sdk.folo.model` | 通用模型（`Feed`、`FeedEntry`、`FeedList`、`User` 等） |
| `io.github.cnxnc.sdk.folo.rio` | 接口返回结构（`RankingItemRo`、`SubscriptionRo` 等） |
| `io.github.cnxnc.sdk.folo.util` | 工具类（`ExtJSONUtil`、`ValueTransformer`） |

## 使用

`FoloClientV3` 的接口需要携带登录 Cookie（`authjs.session-token` 与
`__Secure-better-auth.session_token`），Cookie 由使用者自行从浏览器获取并传入，
仓库内不保存任何真实凭据。

```java
import io.github.cnxnc.sdk.folo.FoloClientV3;
import io.github.cnxnc.sdk.folo.model.FoloRestResult;
import io.github.cnxnc.sdk.folo.rio.UserInfoRo;

// 传入自己的登录 Cookie
FoloClientV3 client = new FoloClientV3("authjs.session-token=...; __Secure-better-auth.session_token=...");

// 获取用户基本信息
FoloRestResult<UserInfoRo> userInfo = client.getUserInfo("<userId>", "<handle>");

// 获取用户排名数据
client.getUserRanking();
```

可用方法：

| 方法 | 说明 |
| --- | --- |
| `getUserRanking()` | 用户排名 |
| `getUserInfo(userId, handle)` | 用户基本信息 |
| `getFoloSubscription(userId)` | 用户订阅信息（`userId` 可为空） |
| `getUserTransaction(userId, type)` | 用户交易记录 |
| `getFeedInfo(feedId)` | Feed 详情 |
| `getListInfo(listId)` | 列表详情 |

### 已过时方法

下列方法自 `0.0.3` 起标记为 `@Deprecated(forRemoval = true)`，仅保留委托调用，
待下游完成迁移后移除。新代码请使用右侧的替代方法：

| 已过时 | 替代方法 |
| --- | --- |
| `getFoloRanking()` | `getUserRanking()` |
| `getFollowSubscription(userId)` | `getFoloSubscription(userId)` |

## 发布到 GitHub Packages

本仓库通过 `PublishGitHubPackages` 工作流将构建产物（jar / sources / javadoc）发布到
GitHub Packages 的 Maven Registry：

| 触发方式 | 行为 |
| --- | --- |
| 推送 `v*` 标签（如 `v0.0.3`） | 以标签版本（`0.0.3`）发布正式版 |
| 手动运行 `PublishGitHubPackages` | 可指定版本；勾选 SNAPSHOT 则发布 `x.y.z-SNAPSHOT` |

发布地址：`https://maven.pkg.github.com/cnxna/sdk-folo`

### 作为使用者拉取

GitHub Packages 的 Maven 仓库即使包是公开的，拉取也需要携带 GitHub 凭据
（Personal Access Token，至少具备 `read:packages` 权限）。

在 `pom.xml` 中声明仓库：

```xml
<repositories>
    <repository>
        <id>github</id>
        <name>GitHub Packages</name>
        <url>https://maven.pkg.github.com/cnxna/sdk-folo</url>
    </repository>
</repositories>
```

在 `~/.m2/settings.xml` 中配置凭据（`id` 必须与上面的 `<repository>` 一致）：

```xml
<servers>
    <server>
        <id>github</id>
        <username>你的 GitHub 用户名</username>
        <password>你的 GitHub Token（需 read:packages 权限）</password>
    </server>
</servers>
```

依赖坐标与上文相同。

> 不配置凭据时会返回 401，这是 GitHub Packages 的鉴权要求，而非包未发布。

### 本地手动发布

```bash
mvn deploy -P github-packages
```

凭据同样来自 `~/.m2/settings.xml` 中 `id=github` 的 server 配置。

## 文档

- 项目文档：[Docs/README.md](Docs/README.md)
