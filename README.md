# sdk-folo

Folo（Follow）API v3 软件开发工具包。

## 技术栈

| 组件 | 版本 / 说明 |
| --- | --- |
| Java | 21 |
| 构建 | Maven（groupId `io.github.cnxnc` / artifactId `sdk-folo`） |
| 基础工具库 | [autil-core](https://github.com/ACANX/AUtil) `com.acanx.util:autil-core:1.3.1` |
| JSON 门面 | `com.acanx.util:json-core:1.3.1`（`JSONUtil`） |
| JSON 实现 | `com.acanx.util:json-jackson:1.3.1`（Jackson provider） |
| Jackson 注解 | `com.fasterxml.jackson.core:jackson-annotations:2.22` |
| 模型层 | Lombok `1.18.44`（`@Data` / `@Getter` / `@Setter`） |
| 日志门面 | `org.slf4j:slf4j-api:2.0.20` |
| 单元测试 | JUnit 6（`org.junit.jupiter:junit-jupiter:6.1.3`） |

## Maven 依赖

```xml
<dependency>
    <groupId>io.github.cnxnc</groupId>
    <artifactId>sdk-folo</artifactId>
    <version>0.2</version>
</dependency>
```

## 包结构

| 包 | 说明 |
| --- | --- |
| `io.github.cnxnc.sdk.folo` | 客户端入口 `FoloClientV3` |
| `io.github.cnxnc.sdk.folo.c` | 常量 `FoloConst`（接口地址、请求头、字段名等） |
| `io.github.cnxnc.sdk.folo.model` | 通用模型：`Feed`、`FeedEntry`、`FeedList`、`User`、`Media`、`Analytics`、`FoloRestResult`、`TypeReference` |
| `io.github.cnxnc.sdk.folo.rio` | 接口返回结构：`RankingItemRo`、`SubscriptionRo`、`TransactionRo`、`FeedInfoItemRo`、`ListInfoItemRo`、`UserInfoRo`、`UserRo` |
| `io.github.cnxnc.sdk.folo.util` | 工具类：`ExtJSONUtil`（JSON 解析封装）、`ValueTransformer`（布尔值转换） |

## 使用

`FoloClientV3` 的接口需要携带登录 Cookie（`authjs.session-token` 与
`__Secure-better-auth.session_token`），Cookie 由使用者自行从浏览器获取并传入，
仓库内不保存任何真实凭据（`COOKIE_SAMPLE` 仅为占位值）。

```java
import io.github.cnxnc.sdk.folo.FoloClientV3;
import io.github.cnxnc.sdk.folo.model.FoloRestResult;
import io.github.cnxnc.sdk.folo.rio.RankingItemRo;

import java.util.List;

// 传入自己的登录 Cookie
FoloClientV3 client = new FoloClientV3(
        "authjs.session-token=...; __Secure-better-auth.session_token=...");

// 用户排名
FoloRestResult<List<RankingItemRo>> ranking = client.getUserRanking();
if (ranking.getCode() == 0) {
    ranking.getData().forEach(item -> System.out.println(item.getRank() + " " + item.getUserId()));
}
```

所有接口统一返回 `FoloRestResult<T>`，结构为：

| 字段 | 类型 | 说明 |
| --- | --- | --- |
| `code` | `Integer` | 接口返回码，`0` 表示成功 |
| `data` | `T` | 业务数据 |

> `FoloRestResult` 提供无参构造器，可直接用于 JSON 反序列化。

### 可用方法

| 方法 | 返回类型 | 说明 |
| --- | --- | --- |
| `getUserRanking()` | `FoloRestResult<List<RankingItemRo>>` | 用户排名 |
| `getUserInfo(userId, handle)` | `FoloRestResult<UserInfoRo>` | 用户基本信息（当前实现仅 `userId` 参与 URL 拼接，`handle` 未使用） |
| `getFoloSubscription(userId)` | `FoloRestResult<List<SubscriptionRo>>` | 用户订阅信息（`userId` 为空时查询全部） |
| `getUserTransaction(userId, type)` | `FoloRestResult<List<TransactionRo>>` | 用户交易记录（`type` 取值见 `FoloConst.TRANSACTION_TYPE`） |
| `getFeedInfo(feedId)` | `FoloRestResult<FeedInfoItemRo>` | Feed 详情（含条目、统计、订阅数） |
| `getListInfo(listId)` | `FoloRestResult<ListInfoItemRo>` | 列表详情（含条目、Feed 数量、订阅数） |

### 已过时方法

下列方法自 `0.0.3` 起标记为 `@Deprecated(since = "0.0.3", forRemoval = true)`，
内部仅委托到新方法，待下游完成迁移后移除：

| 已过时 | 替代方法 |
| --- | --- |
| `getFoloRanking()` | `getUserRanking()` |
| `getFollowSubscription(userId)` | `getFoloSubscription(userId)` |

## 构建与测试

```bash
mvn compile                    # 编译
mvn test                       # 运行单元测试
mvn spotbugs:check             # 静态代码分析
mvn package -DskipTests        # 打包（含 sources / javadoc）
mvn deploy -P github-packages  # 发布到 GitHub Packages
```

单元测试共 **40 个用例**，覆盖：

| 测试类 | 覆盖范围 |
| --- | --- |
| `FoloConstTest` | 接口域名、URL 拼接、交易类型、请求头常量 |
| `FoloRestResultTest` | 构造器、访问器、`equals` / `hashCode` / `toString` |
| `TypeReferenceTest` | 泛型捕获、原始类型继承的防御逻辑 |
| `ValueTransformerTest` | 布尔值 `1 / 0 / null` 转换契约 |
| `ExtJSONUtilTest` | `Class` 与 `Type` 两条解析入口、非法 JSON 异常路径 |
| `FoloModelMappingTest` | `@JsonProperty` 字段映射、嵌套结构、Lombok 之外的访问器 |
| `FoloClientV3Test` | 请求头装配、常量、`COOKIE_SAMPLE` 脱敏约束 |

测试不发起真实 HTTP 请求，可在无网络环境下执行。

## CI

| 工作流 | 触发 | 内容 |
| --- | --- | --- |
| `CICD` | push / PR 到 `main`、`dev`、`dependa` | 编译（JDK 21 / 25）、单元测试、SpotBugs、打包 |
| `PublishGitHubPackages` | 推送 `v*` tag / 手动 | 发布 jar / sources / javadoc |
| `AutoTagRelease` | 发版 PR（`Release:V<版本号>`）合并到 `main` | 校验版本后自动打 tag，并触发发布 |
| `AutoMergeDependencyUpgradeSuccessPR` | 依赖升级 PR / 定时 | 自动合并依赖升级 PR 到 `dependa` |

## 发布到 GitHub Packages

本仓库通过 `PublishGitHubPackages` 工作流将构建产物（jar / sources / javadoc）发布到
GitHub Packages 的 Maven Registry：

| 触发方式 | 行为 |
| --- | --- |
| 推送 `v*` 标签（如 `v0.2`） | 以标签版本（`0.2`）发布正式版 |
| 发版 PR `Release:V<版本号>` 合并到 `main` | `AutoTagRelease` 自动打 tag 并触发发布 |
| 手动运行 `PublishGitHubPackages` | 可指定版本；勾选 SNAPSHOT 则发布 `x.y.z-SNAPSHOT` |

发布地址：`https://maven.pkg.github.com/cnxna/sdk-folo`

> 发版流程（版本号与 tag 的对应关系、分支约定）见 [AGENTS.md](AGENTS.md)。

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

## 许可证

本项目采用 **GNU General Public License v3.0**（GPL-3.0）发布，许可证全文见 [LICENSE](LICENSE)，
`pom.xml` 中的 `<licenses>` 与之一致。

> GPL-3.0 属于 copyleft 许可证：分发包含本库的软件时，整体也需要以 GPL-3.0 授权并提供源码。
> 若需在闭源项目中作为依赖使用，需与维护者另行讨论授权方式。

## 文档

- 项目文档：[Docs/README.md](Docs/README.md)
- 分支与发版规范：[AGENTS.md](AGENTS.md)
