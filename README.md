# java-dev-helper

`java-dev-helper` 是一个轻量级 Java backend developer utility toolkit，面向 Java 后端和企业系统开发中的常见小工具需求。项目保持最小 Maven Java 库结构，不依赖 Spring Boot，也不绑定任何业务框架，方便复制、学习、扩展和二次维护。

## 功能特性

- 字符串判空：提供空值、空白字符串判断。
- 命名转换：支持驼峰命名与下划线命名互转。
- SQL 名称校验：校验表名、字段名是否符合基础安全命名规则。
- 统一响应构造：快速生成成功、失败响应对象。
- 单元测试覆盖：核心工具类均包含基础测试用例。

## 使用场景

- 企业后端项目中的通用工具方法沉淀。
- 数据库表名、字段名输入前的基础合法性校验。
- 控制器、服务层或脚本工具中快速构造统一响应对象。
- 新手学习 Maven Java 工具库项目结构与开源项目基础规范。

## 快速开始

### 环境要求

- JDK 8 或更高版本
- Maven 3.6 或更高版本

### 构建与测试

```bash
mvn test
```

### 在 Maven 项目中使用

当前版本可先通过本地安装使用：

```bash
mvn install
```

然后在其他 Maven 项目的 `pom.xml` 中添加：

```xml
<dependency>
    <groupId>io.github.javadevhelper</groupId>
    <artifactId>java-dev-helper</artifactId>
    <version>0.1.0-SNAPSHOT</version>
</dependency>
```

### 基础示例

```java
import io.github.javadevhelper.util.StringUtils;

String tableName = StringUtils.toSnakeCase("userAccount");
String fieldName = StringUtils.toCamelCase("user_name");
```

更多示例请查看 [docs/usage.md](docs/usage.md)。

## 项目结构

```text
java-dev-helper/
├── docs/
│   ├── roadmap.md
│   └── usage.md
├── src/
│   ├── main/java/io/github/javadevhelper/util/
│   │   ├── ResponseBuilder.java
│   │   ├── SqlNameUtils.java
│   │   └── StringUtils.java
│   └── test/java/io/github/javadevhelper/util/
│       ├── ResponseBuilderTest.java
│       ├── SqlNameUtilsTest.java
│       └── StringUtilsTest.java
├── CHANGELOG.md
├── CONTRIBUTING.md
├── LICENSE
├── README.md
└── pom.xml
```

## 贡献方式

欢迎通过 issue 和 pull request 参与贡献。请在提交前运行 `mvn test`，并尽量保持每次 PR 聚焦一个明确问题或一个小功能。

详细规范请阅读 [CONTRIBUTING.md](CONTRIBUTING.md)。

## 维护者说明

本项目定位为简洁、可读、适合新手维护的 Java 后端工具库。维护时请优先考虑：

- 不引入复杂框架。
- 不增加不必要的第三方依赖。
- 保持 API 命名清晰、行为稳定。
- 为新增核心功能补充单元测试和使用说明。
