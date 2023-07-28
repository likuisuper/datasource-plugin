package com.firestone.datacenter.plugin.datasource.postgresql.param;

import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/28 17:10
 **/
public class PostgreSQLDataSourceParamDTO extends BaseDataSourceParamDTO {
    @Override
    public String toString() {
        return "PostgreSQLDataSourceParamDTO{" +
                "host='" + host + '\'' +
                ", port=" + port +
                ", database='" + database + '\'' +
                ", userName='" + userName + '\'' +
                ", password='" + password + '\'' +
                ", other=" + other +
                '}';
    }

    @Override
    public DbType getType() {
        return DbType.POSTGRESQL;
    }
}
