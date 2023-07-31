package com.firestone.datacenter.plugin.datasource.dm;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.client.CommonDataSourceClient;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/31 11:33
 **/
public class DmDataSourceClient extends CommonDataSourceClient {
    public DmDataSourceClient(BaseConnectionParam baseConnectionParam, DbType dbType) {
        super(baseConnectionParam, dbType);
    }
}
