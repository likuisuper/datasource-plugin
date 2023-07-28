package com.firestone.datacenter.plugin.datasource.hive.param;

import com.firestone.datacenter.plugin.datasource.api.datasource.BaseHDFSDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/27 16:48
 **/
public class HiveDataSourceParamDTO extends BaseHDFSDataSourceParamDTO {
    @Override
    public DbType getType() {
        return DbType.HIVE;
    }

    /**
     * 适配HA模式
     */
    private Boolean ha;

    public Boolean getHa() {
        return ha;
    }

    public void setHa(Boolean ha) {
        this.ha = ha;
    }

    @Override
    public String toString() {
        return "HiveDataSourceParamDTO{"
                + "host='" + host + '\''
                + ", port=" + port
                + ", database='" + database + '\''
                + ", principal='" + principal + '\''
                + ", userName='" + userName + '\''
                + ", password='" + password + '\''
                + ", other='" + other + '\''
                + ", javaSecurityKrb5Conf='" + javaSecurityKrb5Conf + '\''
                + ", loginUserKeytabUsername='" + loginUserKeytabUsername + '\''
                + ", loginUserKeytabPath='" + loginUserKeytabPath + '\''
                + ", ha='" + ha + '\''
                + '}';
    }
}
