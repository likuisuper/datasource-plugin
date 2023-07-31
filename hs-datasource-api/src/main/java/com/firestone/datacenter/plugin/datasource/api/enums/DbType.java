package com.firestone.datacenter.plugin.datasource.api.enums;

/**
 * @author likui
 * @description 数据库类型
 * @date 2023/7/25 15:54
 **/
public enum DbType {
    MYSQL("mysql"),

    HIVE("hive"),

    ORACLE("oracle"),

    POSTGRESQL("postgresql"),

    SQLSERVER("sqlserver"),

    KINGBASE("kingbase"),

    DM("dm")
    ;
    private final String code;

    public String getCode() {
        return code;
    }

    DbType(String code) {
        this.code = code;
    }
}
