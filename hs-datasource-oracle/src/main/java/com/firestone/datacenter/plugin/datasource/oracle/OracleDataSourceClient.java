package com.firestone.datacenter.plugin.datasource.oracle;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.client.CommonDataSourceClient;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description
 * @date 2023/7/28 13:51
 **/
public class OracleDataSourceClient extends CommonDataSourceClient {
    public OracleDataSourceClient(BaseConnectionParam baseConnectionParam, DbType dbType) {
        super(baseConnectionParam, dbType);
    }
}
