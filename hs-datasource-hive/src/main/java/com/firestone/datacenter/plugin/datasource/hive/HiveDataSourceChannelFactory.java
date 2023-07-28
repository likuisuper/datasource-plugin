package com.firestone.datacenter.plugin.datasource.hive;

import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannelFactory;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/27 16:40
 **/
public class HiveDataSourceChannelFactory implements DataSourceChannelFactory {
    @Override
    public DataSourceChannel create() {
        return new HiveDataSourceChannel();
    }

    @Override
    public String getName() {
        return DbType.HIVE.getCode();
    }
}
