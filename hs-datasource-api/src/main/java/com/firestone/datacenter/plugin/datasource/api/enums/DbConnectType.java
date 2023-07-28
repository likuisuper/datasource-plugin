package com.firestone.datacenter.plugin.datasource.api.enums;

/**
 * @author likui
 * @description oracle连接类型
 * @date 2023/7/28 14:07
 **/
public enum DbConnectType {
    ORACLE_SERVICE_NAME(0, "Oracle Service Name"),
    ORACLE_SID(1, "Oracle SID");

    DbConnectType(int code, String descp) {
        this.code = code;
        this.descp = descp;
    }

    private final int code;

    private final String descp;

    public int getCode() {
        return code;
    }

    public String getDescp() {
        return descp;
    }
}
