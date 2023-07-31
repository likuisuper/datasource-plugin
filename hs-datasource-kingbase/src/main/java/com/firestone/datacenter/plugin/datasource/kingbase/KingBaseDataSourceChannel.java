package com.firestone.datacenter.plugin.datasource.kingbase;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceClient;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/31 10:36
 **/
public class KingBaseDataSourceChannel implements DataSourceChannel {
    @Override
    public DataSourceClient createDataSourceClient(BaseConnectionParam baseConnectionParam, DbType dbType) {
        return new KingBaseDataSourceClient(baseConnectionParam, dbType);
    }
}
