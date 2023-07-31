package com.firestone.datacenter.plugin.datasource.api.common;

/**
 * @author likui
 * @description
 * @date 2023/7/25 17:20
 **/
public class DataSourcePluginConstants {
    /**
     * 暂时写死，后续维护在配置文件
     */
    public static final Integer DATASOURCE_MIN_IDLE=5;

    public static final Integer DATASOURCE_MAX_ACTIVE=50;

    /**
     * version
     */
    public static final Integer MYSQL_VERSION_8=8;

    /**
     * jdbc url
     */
    public static final String JDBC_MYSQL = "jdbc:mysql://";
    public static final String JDBC_HIVE_2 = "jdbc:hive2://";
    public static final String JDBC_ORACLE_SID = "jdbc:oracle:thin:@";
    public static final String JDBC_ORACLE_SERVICE_NAME = "jdbc:oracle:thin:@//";
    public static final String JDBC_POSTGRESQL = "jdbc:postgresql://";
    public static final String JDBC_SQLSERVER = "jdbc:sqlserver://";
    public static final String JDBC_KINGBASE = "jdbc:kingbase8://";
    public static final String JDBC_DM = "jdbc:dm://";

    /**
     * driver
     */
    public static final String COM_MYSQL_CJ_JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String COM_MYSQL_JDBC_DRIVER = "com.mysql.jdbc.Driver";
    public static final String ORG_APACHE_HIVE_JDBC_HIVE_DRIVER = "org.apache.hive.jdbc.HiveDriver";
    public static final String COM_ORACLE_JDBC_DRIVER = "oracle.jdbc.OracleDriver";
    public static final String ORG_POSTGRESQL_DRIVER = "org.postgresql.Driver";
    public static final String COM_SQLSERVER_JDBC_DRIVER = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    public static final String COM_KINGBASE_DRIVER = "com.kingbase8.Driver";
    public static final String COM_DM_DRIVER = "dm.jdbc.driver.DmDriver";


    /**
     * validation Query
     */
    public static final String MYSQL_VALIDATION_QUERY = "select 1";
    public static final String HIVE_VALIDATION_QUERY = "select 1";
    public static final String ORACLE_VALIDATION_QUERY = "select 1 from dual";
    public static final String POSTGRESQL_VALIDATION_QUERY = "select version()";
    public static final String SQLSERVER_VALIDATION_QUERY = "select 1";
    public static final String KINGBASE_VALIDATION_QUERY = "select 1";
    public static final String DM_VALIDATION_QUERY = "select 1";
}
