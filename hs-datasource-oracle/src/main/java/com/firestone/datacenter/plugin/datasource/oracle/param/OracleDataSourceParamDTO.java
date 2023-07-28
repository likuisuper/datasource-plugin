package com.firestone.datacenter.plugin.datasource.oracle.param;

import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.enums.DbConnectType;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/28 13:54
 **/
public class OracleDataSourceParamDTO extends BaseDataSourceParamDTO {
    protected DbConnectType connectType;

    protected String serviceName;

    public DbConnectType getConnectType() {
        return connectType;
    }

    public void setConnectType(DbConnectType connectType) {
        this.connectType = connectType;
    }

    @Override
    public DbType getType() {
        return DbType.ORACLE;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public String toString() {
        return "OracleDataSourceParamDTO{" +
                "connectType=" + connectType +
                ", name='" + name + '\'' +
                ", note='" + note + '\'' +
                ", host='" + host + '\'' +
                ", port=" + port +
                ", database='" + database + '\'' +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", serviceName='" + serviceName + '\'' +
                ", other=" + other +
                '}';
    }
}
