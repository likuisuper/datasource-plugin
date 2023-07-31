package com.firestone.datacenter.plugin.datasource.kingbase;

import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannelFactory;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/31 10:36
 **/
public class KingBaseDataSourceChannelFactory implements DataSourceChannelFactory {
    @Override
    public DataSourceChannel create() {
        return new KingBaseDataSourceChannel();
    }

    @Override
    public String getName() {
        return DbType.KINGBASE.getCode();
    }
}
