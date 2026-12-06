# sdk-folo

115网盘开放平台 OpenAPI 软件开发工具包。

## 技术栈

- Java 21
- Maven（groupId: `io.github.cnxnc` / artifactId: `sdk-folo`）
- JUnit 6（junit-jupiter）
- 基础工具库：[autil-core](https://github.com/ACANX/AUtil)（`com.acanx.util:autil-core:1.3.1`）

## Maven 依赖

```xml
<dependency>
    <groupId>io.github.cnxnc</groupId>
    <artifactId>sdk-folo</artifactId>
    <version>0.0.1</version>
</dependency>
```

## 发布到 GitHub Packages

本仓库通过 `PublishGitHubPackages` 工作流将构建产物（jar / sources / javadoc）发布到
GitHub Packages 的 Maven Registry：

| 触发方式 | 行为 |
| --- | --- |
| 推送 `v*` 标签（如 `v0.0.2`） | 以标签版本（`0.0.2`）发布正式版 |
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

## 使用

```java
// 根包：io.github.cnxnc
import io.github.cnxnc.folo.FoloClientV3;

System.out.println(FoloClient.VERSION);
```

## 文档

- 项目文档：[Docs/README.md](Docs/README.md)

