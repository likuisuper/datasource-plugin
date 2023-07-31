package com.firestone.datacenter.plugin.datasource.dm;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceClient;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/31 11:34
 **/
public class DmDataSourceChannel implements DataSourceChannel {
    @Override
    public DataSourceClient createDataSourceClient(BaseConnectionParam baseConnectionParam, DbType dbType) {
        return new DmDataSourceClient(baseConnectionParam, dbType);
    }
}
