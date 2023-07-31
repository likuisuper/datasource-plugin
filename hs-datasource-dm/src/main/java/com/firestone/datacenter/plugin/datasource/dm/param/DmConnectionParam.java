package com.firestone.datacenter.plugin.datasource.dm.param;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;

/**
 * @author likui
 * @description
 * @date 2023/7/31 11:38
 **/
public class DmConnectionParam extends BaseConnectionParam {
    @Override
    public String toString() {
        return "DmConnectionParam{" +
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
