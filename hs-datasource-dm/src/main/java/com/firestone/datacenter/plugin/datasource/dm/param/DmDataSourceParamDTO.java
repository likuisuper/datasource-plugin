package com.firestone.datacenter.plugin.datasource.dm.param;

import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/31 11:38
 **/
public class DmDataSourceParamDTO extends BaseDataSourceParamDTO {
    @Override
    public String toString() {
        return "DmDataSourceParamDTO{" +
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
        return DbType.DM;
    }
}
