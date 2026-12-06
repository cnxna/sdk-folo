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

## 使用

```java
// 根包：io.github.cnxnc
import io.github.cnxnc.folo.FoloClientV3;

System.out.println(FoloClient.VERSION);
```

## 文档

- 项目文档：[Docs/README.md](Docs/README.md)

