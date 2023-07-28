package com.firestone.datacenter.plugin.datasource.hive.param;

import com.firestone.datacenter.plugin.datasource.api.datasource.BaseHDFSConnectionParam;

/**
 * @author likui
 * @description
 * @date 2023/7/27 16:47
 **/
public class HiveConnectionParam extends BaseHDFSConnectionParam {
    @Override
    public String toString() {
        return "HiveConnectionPararm{" +
                "principal='" + principal + '\'' +
                ", javaSecurityKrb5Conf='" + javaSecurityKrb5Conf + '\'' +
                ", loginUserKeytabUsername='" + loginUserKeytabUsername + '\'' +
                ", loginUserKeytabPath='" + loginUserKeytabPath + '\'' +
                ", user='" + user + '\'' +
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
