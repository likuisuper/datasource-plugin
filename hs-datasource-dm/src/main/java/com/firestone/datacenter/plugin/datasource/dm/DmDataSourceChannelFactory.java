package com.firestone.datacenter.plugin.datasource.dm;

import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannelFactory;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/31 11:34
 **/
public class DmDataSourceChannelFactory implements DataSourceChannelFactory {
    @Override
    public DataSourceChannel create() {
        return new DmDataSourceChannel();
    }

    @Override
    public String getName() {
        return DbType.DM.getCode();
    }
}
