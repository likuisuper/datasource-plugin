package com.firestone.datacenter.plugin.datasource.mysql.param;

import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/26 16:08
 **/
public class MySQLDataSourceParamDTO extends BaseDataSourceParamDTO {

    @Override
    public String toString() {
        return "MySQLDataSourceParamDTO{"
                + "name='" + name + '\''
                + ", note='" + note + '\''
                + ", host='" + host + '\''
                + ", port=" + port
                + ", database='" + database + '\''
                + ", userName='" + userName + '\''
                + ", password='" + password + '\''
                + ", other='" + other + '\''
                + '}';
    }

    @Override
    public DbType getType() {
        return DbType.MYSQL;
    }
}
