package com.firestone.datacenter.plugin.datasource.sqlserver.param;

import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/31 9:57
 **/
public class SQLServerDataSourceParamDTO extends BaseDataSourceParamDTO {
    @Override
    public String toString() {
        return "SQLServerDataSourceParamDTO{" +
                "name='" + name + '\'' +
                ", note='" + note + '\'' +
                ", host='" + host + '\'' +
                ", port=" + port +
                ", database='" + database + '\'' +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", other=" + other +
                '}';
    }

    @Override
    public DbType getType() {
        return DbType.SQLSERVER;
    }
}
