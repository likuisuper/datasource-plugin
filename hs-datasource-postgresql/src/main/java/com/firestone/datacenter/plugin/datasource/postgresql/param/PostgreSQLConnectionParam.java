package com.firestone.datacenter.plugin.datasource.postgresql.param;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;

/**
 * @author likui
 * @description
 * @date 2023/7/28 17:10
 **/
public class PostgreSQLConnectionParam extends BaseConnectionParam {
    @Override
    public String toString() {
        return "PostgreSQLConnectionParam{" +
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
