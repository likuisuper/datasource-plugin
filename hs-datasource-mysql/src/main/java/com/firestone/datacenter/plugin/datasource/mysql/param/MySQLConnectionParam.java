package com.firestone.datacenter.plugin.datasource.mysql.param;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;

/**
 * @author likui
 * @description mysql连接参数
 * @date 2023/7/25 16:48
 **/
public class MySQLConnectionParam extends BaseConnectionParam {
    @Override
    public String toString() {
        return "MySQLConnectionParam{" +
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
