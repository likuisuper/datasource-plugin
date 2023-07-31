package com.firestone.datacenter.plugin.datasource.sqlserver.param;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;

/**
 * @author likui
 * @description
 * @date 2023/7/31 9:57
 **/
public class SQLServerConnectionParam extends BaseConnectionParam {
    @Override
    public String toString() {
        return "SQLServerConnectionParam{" +
                "user='" + user + '\'' +
                ", password='" + password + '\'' +
                ", address='" + address + '\'' +
                ", database='" + database + '\'' +
                ", jdbcUrl='" + jdbcUrl + '\'' +
                ", driverLocation='" + driverLocation + '\'' +
                ", driverClassName='" + driverClassName + '\'' +
                ", validationQuery='" + validationQuery + '\'' +
                ", other='" + other + '\'' +
                '}';
    }
}
