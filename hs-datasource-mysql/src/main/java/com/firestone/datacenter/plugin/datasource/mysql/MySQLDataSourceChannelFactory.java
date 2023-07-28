package com.firestone.datacenter.plugin.datasource.mysql;

import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannelFactory;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/26 13:46
 **/
public class MySQLDataSourceChannelFactory implements DataSourceChannelFactory {
    @Override
    public DataSourceChannel create() {
        return new MySQLDataSourceChannel();
    }

    @Override
    public String getName() {
        return DbType.MYSQL.getCode();
    }
}
