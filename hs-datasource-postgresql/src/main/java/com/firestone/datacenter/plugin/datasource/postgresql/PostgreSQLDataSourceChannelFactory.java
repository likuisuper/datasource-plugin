package com.firestone.datacenter.plugin.datasource.postgresql;

import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannelFactory;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/28 13:51
 **/
public class PostgreSQLDataSourceChannelFactory implements DataSourceChannelFactory {
    @Override
    public DataSourceChannel create() {
        return new PostgreSQLDataSourceChannel();
    }

    @Override
    public String getName() {
        return DbType.POSTGRESQL.getCode();
    }
}
