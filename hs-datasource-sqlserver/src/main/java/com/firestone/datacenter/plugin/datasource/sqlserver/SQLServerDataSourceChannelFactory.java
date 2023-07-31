package com.firestone.datacenter.plugin.datasource.sqlserver;

import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannelFactory;
import com.firestone.datacenter.plugin.datasource.api.common.DataSourcePluginConstants;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/31 9:51
 **/
public class SQLServerDataSourceChannelFactory implements DataSourceChannelFactory {
    @Override
    public DataSourceChannel create() {
        return new SQLServerDataSourceChannel();
    }

    @Override
    public String getName() {
        return DbType.SQLSERVER.getCode();
    }
}
