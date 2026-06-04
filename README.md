# java-dev-helper

`java-dev-helper` 是一个轻量级 Java backend developer utility toolkit，面向 Java 后端和企业系统开发中的常见小工具需求。当前版本先提供最小 Maven Java 17 工具库骨架，不依赖 Spring Boot，也不绑定任何业务框架，方便后续逐步扩展。

## 功能特性

- Java 17 Maven 工具库结构。
- JUnit 5 测试配置。
- 预留 `StringUtils`、`SqlNameUtils`、`ResponseBuilder` 三个工具类。
- 不引入 Spring Boot。

## 使用场景

- 企业后端项目中的通用工具方法沉淀。
- Java 工具库项目骨架初始化。
- 新手学习 Maven Java 工具库项目结构与测试配置。

## 快速开始

### 环境要求

- JDK 17 或更高版本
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
    <groupId>io.github.tankai900517</groupId>
    <artifactId>java-dev-helper</artifactId>
    <version>0.1.0-SNAPSHOT</version>
</dependency>
```

当前工具类仍是空类，具体方法会在后续版本中逐步补充。更多说明请查看 [docs/usage.md](docs/usage.md)。

## 项目结构

```text
java-dev-helper/
├── docs/
│   ├── roadmap.md
│   └── usage.md
├── src/
│   └── main/java/io/github/tankai900517/devhelper/
│       ├── ResponseBuilder.java
│       ├── SqlNameUtils.java
│       └── StringUtils.java
│   └── test/java/io/github/tankai900517/devhelper/
│       └── ProjectSmokeTest.java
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
