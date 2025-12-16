# HS Datasource Plugin 技术文档

## 目录

1. [项目概述](#项目概述)
2. [技术架构](#技术架构)
3. [项目优势](#项目优势)
4. [项目使用方法](#项目使用方法)
5. [如何新增数据源](#如何新增数据源)
6. [核心组件说明](#核心组件说明)
7. [依赖说明](#依赖说明)

---

## 项目概述

**HS Datasource Plugin** 是一个基于 Java SPI（Service Provider Interface）机制的多数据源插件化框架。该项目采用模块化设计，支持多种数据库类型的统一管理和连接，包括 MySQL、Oracle、PostgreSQL、SQL Server、Hive、KingBase、DM 等。

### 主要特性

- **插件化架构**：基于 Java SPI 机制，支持动态加载数据源插件
- **统一接口**：提供统一的数据源连接和管理接口
- **连接池管理**：基于 HikariCP 实现高效的连接池管理
- **连接缓存**：使用 Guava Cache 实现连接客户端缓存，提高性能
- **多数据源支持**：支持 7+ 种主流数据库
- **参数转换**：支持 DTO 和连接参数之间的双向转换
- **安全加密**：支持密码加密存储（可配置）

---

## 技术架构

### 架构设计图

```
┌─────────────────────────────────────────────────────────────┐
│                    应用层 (Application)                      │
└──────────────────────┬──────────────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────────────┐
│              DataSourceClientProvider                        │
│  (单例模式，提供统一的数据源客户端访问入口)                    │
└──────────────────────┬──────────────────────────────────────┘
                       │
        ┌──────────────┴──────────────┐
        │                             │
┌───────▼────────┐          ┌────────▼──────────┐
│DataSourcePlugin│          │DataSourceProcessor│
│    Manager     │          │     Manager       │
│                │          │                   │
│ (管理Channel)  │          │ (管理Processor)   │
└───────┬────────┘          └────────┬──────────┘
        │                             │
        │  SPI加载                    │  SPI加载
        │                             │
┌───────▼────────┐          ┌────────▼──────────┐
│DataSourceChannel│          │DataSourceProcessor │
│   Factory       │          │                    │
│                 │          │                    │
│ (创建Channel)   │          │ (处理连接参数)     │
└───────┬────────┘          └────────┬──────────┘
        │                             │
        │                             │
┌───────▼─────────────────────────────▼──────────┐
│           具体数据源实现模块                      │
│  (mysql/oracle/postgresql/sqlserver/...)       │
│                                                 │
│  - DataSourceChannel                            │
│  - DataSourceChannelFactory                     │
│  - DataSourceClient                              │
│  - DataSourceProcessor                           │
│  - ConnectionParam                               │
│  - DataSourceParamDTO                            │
└─────────────────────────────────────────────────┘
```

### 核心架构层次

#### 1. API 层 (`hs-datasource-api`)

提供核心接口和抽象类，定义数据源插件的标准规范：

- **接口定义**：
  - `DataSourceChannel`：数据源管道接口，负责创建 `DataSourceClient`
  - `DataSourceClient`：数据源客户端接口，提供连接和 JdbcTemplate
  - `DataSourceProcessor`：数据源处理器接口，处理连接参数和 URL 生成
  - `ConnectionParam`：连接参数接口
  - `BaseConnectionParam`：连接参数基类

- **管理器**：
  - `DataSourcePluginManager`：管理所有数据源 Channel
  - `DataSourceProcessorManager`：管理所有数据源 Processor
  - `DataSourceClientProvider`：单例提供者，统一入口

- **工具类**：
  - `JDBCDataSourceProvider`：创建 HikariCP 数据源
  - `DataSourceUtil`：数据源工具类
  - `PasswordUtils`：密码加密工具

#### 2. 实现层（各数据源模块）

每个数据源模块实现以下组件：

- `XXXDataSourceChannel`：实现 `DataSourceChannel` 接口
- `XXXDataSourceChannelFactory`：实现 `DataSourceChannelFactory` 接口（SPI）
- `XXXDataSourceClient`：继承 `CommonDataSourceClient` 或实现 `DataSourceClient`
- `XXXDataSourceProcessor`：继承 `AbstractDataSourceProcessor`
- `XXXConnectionParam`：继承 `BaseConnectionParam`
- `XXXDataSourceParamDTO`：继承 `BaseDataSourceParamDTO`

### 设计模式

1. **SPI 模式**：使用 Java ServiceLoader 实现插件动态加载
2. **工厂模式**：`DataSourceChannelFactory` 创建 `DataSourceChannel`
3. **单例模式**：`DataSourceClientProvider` 和 `DataSourceProcessorProvider` 使用双重检查锁定
4. **模板方法模式**：`AbstractDataSourceProcessor` 提供通用实现
5. **策略模式**：不同数据源使用不同的 Processor 策略

### 数据流

```
1. 应用调用 DataSourceClientProvider.getInstance()
   ↓
2. Provider 初始化时加载所有 SPI 插件
   ↓
3. 根据 dbType 从 Map 中获取对应的 DataSourceChannel
   ↓
4. Channel 创建 DataSourceClient
   ↓
5. Client 使用 Processor 处理连接参数
   ↓
6. 创建 HikariCP DataSource 和 JdbcTemplate
   ↓
7. 返回给应用使用
```

---

## 项目优势

### 1. 插件化设计

- **松耦合**：各数据源模块独立，互不影响
- **易扩展**：新增数据源只需实现标准接口，无需修改核心代码
- **动态加载**：基于 SPI 机制，运行时自动发现和加载插件

### 2. 统一管理

- **统一接口**：所有数据源使用相同的 API，降低学习成本
- **统一配置**：连接池参数、超时时间等统一管理
- **统一缓存**：使用 Guava Cache 统一管理连接客户端，避免重复创建

### 3. 高性能

- **连接池**：基于 HikariCP，业界领先的连接池性能
- **连接缓存**：相同数据源连接复用，减少创建开销
- **连接验证**：支持自定义验证查询，确保连接有效性

### 4. 安全性

- **密码加密**：支持密码 Base64 + Salt 加密存储
- **参数过滤**：自动过滤危险参数（如 MySQL 的 `allowLoadLocalInfile`）
- **连接超时**：支持连接超时配置，避免长时间等待

### 5. 易用性

- **简单 API**：提供 `getConnection()` 和 `getJdbcTemplate()` 方法
- **参数转换**：支持 JSON 字符串和 DTO 对象之间的自动转换
- **自动配置**：默认用户名、验证查询等自动配置

### 6. 可维护性

- **模块化**：每个数据源独立模块，便于维护
- **代码复用**：抽象基类提供通用功能，减少重复代码
- **日志完善**：关键操作都有日志记录，便于排查问题

---

## 项目使用方法

### 1. Maven 依赖

在项目的 `pom.xml` 中添加依赖：

```xml
<dependency>
    <groupId>com.firestone.datacenter</groupId>
    <artifactId>hs-datasource-api</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>

<!-- 根据需要添加具体数据源模块 -->
<dependency>
    <groupId>com.firestone.datacenter</groupId>
    <artifactId>hs-datasource-mysql</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

### 2. 基本使用示例

#### 方式一：使用 DataSourceClientProvider（推荐）

```java
import com.firestone.datacenter.plugin.datasource.api.plugin.DataSourceClientProvider;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;
import com.firestone.datacenter.plugin.datasource.api.ConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.utils.DataSourceUtil;
import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import org.springframework.jdbc.core.JdbcTemplate;

// 1. 准备连接参数（方式一：使用 DTO）
MySQLDataSourceParamDTO paramDTO = new MySQLDataSourceParamDTO();
paramDTO.setHost("localhost");
paramDTO.setPort(3306);
paramDTO.setDatabase("test");
paramDTO.setUserName("root");
paramDTO.setPassword("password");

// 转换为 ConnectionParam
ConnectionParam connectionParam = DataSourceUtil.buildConnectionParams(paramDTO);

// 2. 获取 JdbcTemplate
DataSourceClientProvider provider = DataSourceClientProvider.getInstance();
String spaceId = "space001"; // 空间ID，用于区分不同租户或环境
JdbcTemplate jdbcTemplate = provider.getJdbcTemplate(spaceId, DbType.MYSQL, connectionParam);

// 3. 执行 SQL
List<Map<String, Object>> results = jdbcTemplate.queryForList("SELECT * FROM users");

// 4. 获取原生 Connection
Connection connection = provider.getConnection(spaceId, DbType.MYSQL, connectionParam);
```

#### 方式二：使用 JSON 字符串

```java
// 1. 准备 JSON 连接参数
String connectionJson = "{\n" +
    "  \"user\": \"root\",\n" +
    "  \"password\": \"password\",\n" +
    "  \"address\": \"jdbc:mysql://localhost:3306/test\",\n" +
    "  \"database\": \"test\",\n" +
    "  \"jdbcUrl\": \"jdbc:mysql://localhost:3306/test\",\n" +
    "  \"driverClassName\": \"com.mysql.cj.jdbc.Driver\",\n" +
    "  \"validationQuery\": \"select 1\"\n" +
"}";

// 2. 转换为 ConnectionParam
ConnectionParam connectionParam = DataSourceUtil.buildConnectionParams(DbType.MYSQL, connectionJson);

// 3. 使用
JdbcTemplate jdbcTemplate = provider.getJdbcTemplate(spaceId, DbType.MYSQL, connectionParam);
```

#### 方式三：使用 DataSourceProcessor

```java
import com.firestone.datacenter.plugin.datasource.api.utils.DataSourceUtil;
import com.firestone.datacenter.plugin.datasource.api.datasource.DataSourceProcessor;

// 1. 获取 Processor
DataSourceProcessor processor = DataSourceUtil.getDataSourceProcessor(DbType.MYSQL);

// 2. 创建连接参数
BaseDataSourceParamDTO paramDTO = new MySQLDataSourceParamDTO();
// ... 设置参数
ConnectionParam connectionParam = processor.createConnectionParams(paramDTO);

// 3. 获取 JDBC URL
String jdbcUrl = processor.getJdbcUrl(connectionParam);

// 4. 获取驱动类名
String driver = processor.getDataSourceDriver();
```

### 3. 连接参数说明

#### BaseConnectionParam 字段

| 字段 | 类型 | 说明 |
|------|------|------|
| user | String | 数据库用户名 |
| password | String | 数据库密码（会自动加密） |
| address | String | 数据库地址 |
| database | String | 数据库名称 |
| jdbcUrl | String | 完整 JDBC URL |
| driverClassName | String | JDBC 驱动类名 |
| validationQuery | String | 连接验证 SQL（如 "select 1"） |
| other | String | 其他连接参数（URL 参数形式） |
| connectionTimeout | Integer | 连接超时时间（秒），默认 10 秒 |
| props | Map<String, String> | 额外的数据源属性 |

#### BaseDataSourceParamDTO 字段

| 字段 | 类型 | 说明 |
|------|------|------|
| id | Integer | 数据源 ID |
| name | String | 数据源名称 |
| note | String | 备注 |
| host | String | 数据库主机 |
| port | Integer | 数据库端口 |
| database | String | 数据库名称 |
| userName | String | 用户名 |
| password | String | 密码 |
| other | Map<String, String> | 其他参数 |
| ssl | Boolean | 是否使用 SSL |
| connectionTimeout | Integer | 连接超时时间 |

### 4. 连接缓存机制

`DataSourceClientProvider` 使用 Guava Cache 缓存连接客户端：

- **缓存 Key**：`spaceId@dbType@user@encodedPassword@jdbcUrl`
- **过期时间**：24 小时（可配置）
- **最大缓存数**：200 个连接
- **自动清理**：过期后自动关闭连接

### 5. 注意事项

1. **空间 ID**：`spaceId` 用于区分不同租户或环境，相同的数据源连接在不同空间下会创建不同的客户端
2. **连接关闭**：连接由缓存管理，应用无需手动关闭
3. **线程安全**：`DataSourceClientProvider` 是线程安全的单例
4. **异常处理**：获取连接时可能抛出 `ExecutionException`，需要捕获处理

---

## 如何新增数据源

以下以新增 **ClickHouse** 数据源为例，详细说明新增数据源的步骤。

### 步骤 1：创建数据源模块

在项目根目录下创建新模块 `hs-datasource-clickhouse`：

```bash
mkdir -p hs-datasource-clickhouse/src/main/java/com/firestone/datacenter/plugin/datasource/clickhouse
mkdir -p hs-datasource-clickhouse/src/main/java/com/firestone/datacenter/plugin/datasource/clickhouse/param
mkdir -p hs-datasource-clickhouse/src/main/resources/META-INF/services
```

### 步骤 2：创建 pom.xml

创建 `hs-datasource-clickhouse/pom.xml`：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>com.firestone.datacenter</groupId>
        <artifactId>hs-datasource-plugin</artifactId>
        <version>1.0-SNAPSHOT</version>
    </parent>

    <artifactId>hs-datasource-clickhouse</artifactId>

    <properties>
        <maven.compiler.source>8</maven.compiler.source>
        <maven.compiler.target>8</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>com.firestone.datacenter</groupId>
            <artifactId>hs-datasource-api</artifactId>
            <version>1.0-SNAPSHOT</version>
        </dependency>
        <!-- ClickHouse JDBC 驱动 -->
        <dependency>
            <groupId>com.clickhouse</groupId>
            <artifactId>clickhouse-jdbc</artifactId>
            <version>0.4.6</version>
        </dependency>
    </dependencies>
</project>
```

### 步骤 3：在根 pom.xml 中添加模块

编辑根目录的 `pom.xml`，在 `<modules>` 中添加：

```xml
<modules>
    <!-- ... 其他模块 ... -->
    <module>hs-datasource-clickhouse</module>
</modules>
```

### 步骤 4：在 DbType 枚举中添加类型

编辑 `hs-datasource-api/src/main/java/com/firestone/datacenter/plugin/datasource/api/enums/DbType.java`：

```java
public enum DbType {
    // ... 其他类型 ...
    CLICKHOUSE("clickhouse");
    
    // ... 其他代码 ...
}
```

### 步骤 5：在常量类中添加配置

编辑 `hs-datasource-api/src/main/java/com/firestone/datacenter/plugin/datasource/api/common/DataSourcePluginConstants.java`：

```java
public class DataSourcePluginConstants {
    // ... 其他常量 ...
    
    // ClickHouse JDBC URL 前缀
    public static final String JDBC_CLICKHOUSE = "jdbc:clickhouse://";
    
    // ClickHouse 驱动类名
    public static final String COM_CLICKHOUSE_JDBC_DRIVER = "com.clickhouse.jdbc.ClickHouseDriver";
    
    // ClickHouse 验证查询
    public static final String CLICKHOUSE_VALIDATION_QUERY = "SELECT 1";
}
```

### 步骤 6：创建 ConnectionParam

创建 `ClickHouseConnectionParam.java`：

```java
package com.firestone.datacenter.plugin.datasource.clickhouse.param;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;

/**
 * ClickHouse 连接参数
 */
public class ClickHouseConnectionParam extends BaseConnectionParam {
    @Override
    public String toString() {
        return "ClickHouseConnectionParam{" +
                "user='" + user + '\'' +
                ", password='" + password + '\'' +
                ", address='" + address + '\'' +
                ", database='" + database + '\'' +
                ", jdbcUrl='" + jdbcUrl + '\'' +
                ", driverClassName='" + driverClassName + '\'' +
                ", validationQuery='" + validationQuery + '\'' +
                '}';
    }
}
```

### 步骤 7：创建 DataSourceParamDTO

创建 `ClickHouseDataSourceParamDTO.java`：

```java
package com.firestone.datacenter.plugin.datasource.clickhouse.param;

import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * ClickHouse 数据源参数 DTO
 */
public class ClickHouseDataSourceParamDTO extends BaseDataSourceParamDTO {
    @Override
    public DbType getType() {
        return DbType.CLICKHOUSE;
    }
    
    @Override
    public String toString() {
        return "ClickHouseDataSourceParamDTO{" +
                "host='" + host + '\'' +
                ", port=" + port +
                ", database='" + database + '\'' +
                ", userName='" + userName + '\'' +
                '}';
    }
}
```

### 步骤 8：创建 DataSourceProcessor

创建 `ClickHouseDataSourceProcessor.java`：

```java
package com.firestone.datacenter.plugin.datasource.clickhouse.param;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.ConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.common.Constants;
import com.firestone.datacenter.plugin.datasource.api.common.DataSourcePluginConstants;
import com.firestone.datacenter.plugin.datasource.api.datasource.AbstractDataSourceProcessor;
import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.datasource.DataSourceProcessor;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;
import com.alibaba.fastjson.JSONObject;
import org.springframework.util.StringUtils;

import static java.lang.String.format;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * ClickHouse 数据源处理器
 */
public class ClickHouseDataSourceProcessor extends AbstractDataSourceProcessor {

    @Override
    public String getDataSourceDriver() {
        return DataSourcePluginConstants.COM_CLICKHOUSE_JDBC_DRIVER;
    }

    @Override
    public String getJdbcUrl(ConnectionParam connectionParam) {
        ClickHouseConnectionParam clickHouseParam = (ClickHouseConnectionParam) connectionParam;
        return clickHouseParam.getJdbcUrl();
    }

    @Override
    public Connection getConnection(ConnectionParam connectionParam) 
            throws ClassNotFoundException, SQLException, IOException {
        // 通常返回 null，由 CommonDataSourceClient 处理
        return null;
    }

    @Override
    public BaseDataSourceParamDTO createDatasourceParamDTO(String connectionJson) {
        ClickHouseConnectionParam connectionParams = 
            (ClickHouseConnectionParam) createConnectionParams(connectionJson);
        ClickHouseDataSourceParamDTO dto = new ClickHouseDataSourceParamDTO();

        dto.setUserName(connectionParams.getUser());
        dto.setDatabase(connectionParams.getDatabase());
        dto.setOther(parseOther(connectionParams.getOther()));

        String address = connectionParams.getAddress();
        String[] hostSeperator = address.split(Constants.DOUBLE_SLASH);
        String[] hostPortArray = hostSeperator[hostSeperator.length - 1].split(Constants.COMMA);
        String[] hostPort = hostPortArray[0].split(Constants.COLON);
        dto.setPort(Integer.parseInt(hostPort[1]));
        dto.setHost(hostPort[0]);

        return dto;
    }

    @Override
    public BaseConnectionParam createConnectionParams(BaseDataSourceParamDTO dataSourceParam) {
        ClickHouseDataSourceParamDTO clickHouseParam = (ClickHouseDataSourceParamDTO) dataSourceParam;
        String address = format("%s%s:%s", 
            DataSourcePluginConstants.JDBC_CLICKHOUSE, 
            clickHouseParam.getHost(), 
            clickHouseParam.getPort());
        
        if (!StringUtils.isEmpty(clickHouseParam.getDatabase())) {
            address += Constants.SINGLE_SLASH + clickHouseParam.getDatabase();
        }

        ClickHouseConnectionParam connectionParam = new ClickHouseConnectionParam();
        connectionParam.setJdbcUrl(address);
        connectionParam.setAddress(address);
        connectionParam.setDriverClassName(getDataSourceDriver());
        connectionParam.setValidationQuery(getValidationQuery());
        connectionParam.setOther(transformOther(clickHouseParam.getOther()));
        commonParamHandler(connectionParam, clickHouseParam);

        return connectionParam;
    }

    @Override
    public ConnectionParam createConnectionParams(String connectionJson) {
        return JSONObject.parseObject(connectionJson, ClickHouseConnectionParam.class);
    }

    @Override
    public DataSourceProcessor create() {
        return new ClickHouseDataSourceProcessor();
    }

    @Override
    public DbType getDbType() {
        return DbType.CLICKHOUSE;
    }

    @Override
    public String getValidationQuery() {
        return DataSourcePluginConstants.CLICKHOUSE_VALIDATION_QUERY;
    }

    // 辅助方法：解析 other 参数
    private java.util.Map<String, String> parseOther(String other) {
        if (StringUtils.isEmpty(other)) {
            return null;
        }
        java.util.Map<String, String> otherMap = new java.util.LinkedHashMap<>();
        for (String config : other.split("&")) {
            String[] kv = config.split("=");
            if (kv.length == 2) {
                otherMap.put(kv[0], kv[1]);
            }
        }
        return otherMap;
    }

    // 辅助方法：转换 other 参数
    private String transformOther(java.util.Map<String, String> paramMap) {
        if (paramMap == null || paramMap.isEmpty()) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        paramMap.forEach((key, value) -> 
            stringBuilder.append(String.format("%s=%s&", key, value)));
        return stringBuilder.toString();
    }
}
```

### 步骤 9：创建 DataSourceClient

创建 `ClickHouseDataSourceClient.java`：

```java
package com.firestone.datacenter.plugin.datasource.clickhouse;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.client.CommonDataSourceClient;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * ClickHouse 数据源客户端
 */
public class ClickHouseDataSourceClient extends CommonDataSourceClient {
    public ClickHouseDataSourceClient(BaseConnectionParam baseConnectionParam, DbType dbType) {
        super(baseConnectionParam, dbType);
    }
}
```

### 步骤 10：创建 DataSourceChannel

创建 `ClickHouseDataSourceChannel.java`：

```java
package com.firestone.datacenter.plugin.datasource.clickhouse;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceClient;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * ClickHouse 数据源管道
 */
public class ClickHouseDataSourceChannel implements DataSourceChannel {
    @Override
    public DataSourceClient createDataSourceClient(BaseConnectionParam baseConnectionParam, DbType dbType) {
        return new ClickHouseDataSourceClient(baseConnectionParam, dbType);
    }
}
```

### 步骤 11：创建 DataSourceChannelFactory（SPI）

创建 `ClickHouseDataSourceChannelFactory.java`：

```java
package com.firestone.datacenter.plugin.datasource.clickhouse;

import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannelFactory;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * ClickHouse 数据源管道工厂（SPI）
 */
public class ClickHouseDataSourceChannelFactory implements DataSourceChannelFactory {
    @Override
    public DataSourceChannel create() {
        return new ClickHouseDataSourceChannel();
    }

    @Override
    public String getName() {
        return DbType.CLICKHOUSE.getCode();
    }
}
```

### 步骤 12：配置 SPI 文件

创建 `hs-datasource-clickhouse/src/main/resources/META-INF/services/com.firestone.datacenter.plugin.datasource.api.DataSourceChannelFactory`：

```
com.firestone.datacenter.plugin.datasource.clickhouse.ClickHouseDataSourceChannelFactory
```

创建 `hs-datasource-clickhouse/src/main/resources/META-INF/services/com.firestone.datacenter.plugin.datasource.api.datasource.DataSourceProcessor`：

```
com.firestone.datacenter.plugin.datasource.clickhouse.param.ClickHouseDataSourceProcessor
```

### 步骤 13：编译和测试

```bash
# 编译项目
mvn clean install

# 在应用中使用
ClickHouseDataSourceParamDTO paramDTO = new ClickHouseDataSourceParamDTO();
paramDTO.setHost("localhost");
paramDTO.setPort(8123);
paramDTO.setDatabase("default");
paramDTO.setUserName("default");
paramDTO.setPassword("");

ConnectionParam connectionParam = DataSourceUtil.buildConnectionParams(paramDTO);
JdbcTemplate jdbcTemplate = DataSourceClientProvider.getInstance()
    .getJdbcTemplate("space001", DbType.CLICKHOUSE, connectionParam);
```

### 新增数据源检查清单

- [ ] 创建模块目录和 pom.xml
- [ ] 在根 pom.xml 中添加模块
- [ ] 在 DbType 枚举中添加新类型
- [ ] 在 DataSourcePluginConstants 中添加常量
- [ ] 创建 ConnectionParam 类
- [ ] 创建 DataSourceParamDTO 类
- [ ] 创建 DataSourceProcessor 类
- [ ] 创建 DataSourceClient 类
- [ ] 创建 DataSourceChannel 类
- [ ] 创建 DataSourceChannelFactory 类
- [ ] 配置 SPI 文件（META-INF/services）
- [ ] 添加 JDBC 驱动依赖
- [ ] 编译测试

---

## 核心组件说明

### 1. DataSourceChannel

数据源管道接口，负责创建 `DataSourceClient`。

**接口方法**：
- `createDataSourceClient(BaseConnectionParam, DbType)`: 创建数据源客户端

### 2. DataSourceClient

数据源客户端接口，提供数据库连接和 JdbcTemplate。

**接口方法**：
- `checkClient()`: 检查连接是否有效
- `close()`: 关闭数据源
- `getConnection()`: 获取 JDBC 连接
- `getJdbcTemplate()`: 获取 Spring JdbcTemplate

**实现类**：
- `CommonDataSourceClient`: 通用实现，基于 HikariCP

### 3. DataSourceProcessor

数据源处理器接口，处理连接参数、URL 生成等。

**接口方法**：
- `getDataSourceDriver()`: 获取驱动类名
- `getJdbcUrl(ConnectionParam)`: 获取 JDBC URL
- `getConnection(ConnectionParam)`: 获取连接（通常返回 null）
- `createDatasourceParamDTO(String)`: 从 JSON 创建 DTO
- `createConnectionParams(BaseDataSourceParamDTO)`: 从 DTO 创建连接参数
- `createConnectionParams(String)`: 从 JSON 创建连接参数
- `getDbType()`: 获取数据库类型
- `getValidationQuery()`: 获取验证查询 SQL
- `getDatasourceUniqueId(...)`: 获取数据源唯一标识

**抽象类**：
- `AbstractDataSourceProcessor`: 提供通用实现

### 4. DataSourcePluginManager

数据源插件管理器，使用 SPI 机制加载所有数据源 Channel。

**主要方法**：
- `installPlugin()`: 加载所有插件
- `getDataSourceChannelMap()`: 获取所有 Channel 的 Map

### 5. DataSourceProcessorManager

数据源处理器管理器，使用 SPI 机制加载所有 Processor。

**主要方法**：
- `installProcessor()`: 加载所有处理器
- `getDataSourceProcessorMap()`: 获取所有 Processor 的 Map

### 6. DataSourceClientProvider

数据源客户端提供者（单例），统一的数据源访问入口。

**主要方法**：
- `getInstance()`: 获取单例实例
- `getConnection(String, DbType, ConnectionParam)`: 获取连接
- `getJdbcTemplate(String, DbType, ConnectionParam)`: 获取 JdbcTemplate

**特性**：
- 使用 Guava Cache 缓存连接客户端
- 缓存 Key: `spaceId@dbType@user@encodedPassword@jdbcUrl`
- 过期时间: 24 小时
- 最大缓存数: 200

### 7. JDBCDataSourceProvider

JDBC 数据源提供者，负责创建 HikariCP 数据源。

**主要方法**：
- `createJdbcDataSource(BaseConnectionParam, DbType)`: 创建 HikariCP 数据源

**配置参数**：
- `minimumIdle`: 最小空闲连接数（默认 5）
- `maximumPoolSize`: 最大连接数（默认 50）
- `connectionTimeout`: 连接超时时间（秒）

---

## 依赖说明

### 核心依赖

- **Spring Boot**: 2.3.11.RELEASE
- **HikariCP**: 通过 `spring-boot-starter-jdbc` 引入
- **Lombok**: 1.18.20（代码简化）
- **Guava**: 30.1.1-jre（缓存）
- **Fastjson**: 1.2.55（JSON 处理）
- **Commons Lang3**: 3.12.0（工具类）
- **Commons Collections4**: 4.4（集合工具）

### 各数据源模块依赖

- **MySQL**: `mysql-connector-java:8.0.25`
- **Oracle**: Oracle JDBC 驱动
- **PostgreSQL**: PostgreSQL JDBC 驱动
- **SQL Server**: SQL Server JDBC 驱动
- **Hive**: Hive JDBC 驱动
- **KingBase**: KingBase JDBC 驱动
- **DM**: DM JDBC 驱动

### 构建工具

- **Maven**: 项目构建和依赖管理
- **Java**: JDK 1.8+

---

## 总结

HS Datasource Plugin 是一个设计良好的多数据源插件化框架，具有以下特点：

1. **架构清晰**：分层设计，职责明确
2. **易于扩展**：基于 SPI 机制，新增数据源简单
3. **性能优秀**：连接池 + 缓存机制
4. **使用方便**：统一 API，降低使用门槛
5. **安全可靠**：密码加密、参数过滤、连接验证

通过本文档，您可以：
- 理解项目的技术架构和设计思路
- 快速上手使用框架
- 轻松新增自定义数据源
- 深入了解各个组件的职责和实现

如有问题，请参考源码或联系开发团队。

