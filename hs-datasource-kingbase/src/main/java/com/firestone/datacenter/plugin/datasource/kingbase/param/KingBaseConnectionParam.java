package com.firestone.datacenter.plugin.datasource.kingbase.param;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;

/**
 * @author likui
 * @description
 * @date 2023/7/31 10:40
 **/
public class KingBaseConnectionParam extends BaseConnectionParam {
    @Override
    public String toString() {
        return "KingBaseConnectionParam{" +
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
