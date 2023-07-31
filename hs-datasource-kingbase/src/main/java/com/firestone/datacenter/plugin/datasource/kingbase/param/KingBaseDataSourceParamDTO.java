package com.firestone.datacenter.plugin.datasource.kingbase.param;

import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/31 10:41
 **/
public class KingBaseDataSourceParamDTO extends BaseDataSourceParamDTO {
    @Override
    public String toString() {
        return "KingBaseDataSourceParamDTO{" +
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
        return DbType.KINGBASE;
    }
}
