# Usage

本文档提供 `java-dev-helper` 的基础使用示例。

## StringUtils

```java
import io.github.javadevhelper.util.StringUtils;

boolean blank = StringUtils.isBlank("   ");
boolean notBlank = StringUtils.isNotBlank("user");

String camelName = StringUtils.toCamelCase("user_name");
String snakeName = StringUtils.toSnakeCase("userName");
```

输出结果：

```text
blank = true
notBlank = true
camelName = "userName"
snakeName = "user_name"
```

## SqlNameUtils

```java
import io.github.javadevhelper.util.SqlNameUtils;

boolean tableNameOk = SqlNameUtils.isValidTableName("sys_user");
boolean columnNameOk = SqlNameUtils.isValidColumnName("user_name");
boolean unsafeName = SqlNameUtils.isValidTableName("user;drop table user");
```

输出结果：

```text
tableNameOk = true
columnNameOk = true
unsafeName = false
```

也可以在需要明确失败原因时使用校验方法：

```java
SqlNameUtils.validateTableName("sys_user");
SqlNameUtils.validateColumnName("user_name");
```

当名称不合法时，方法会抛出 `IllegalArgumentException`。

## ResponseBuilder

```java
import io.github.javadevhelper.util.ResponseBuilder;

ResponseBuilder.Response<String> ok = ResponseBuilder.success("created");
ResponseBuilder.Response<Void> failed = ResponseBuilder.failure("USER_NOT_FOUND", "User not found");
```

示例响应字段：

```text
ok.success = true
ok.code = "SUCCESS"
ok.message = "Success"
ok.data = "created"

failed.success = false
failed.code = "USER_NOT_FOUND"
failed.message = "User not found"
failed.data = null
```
