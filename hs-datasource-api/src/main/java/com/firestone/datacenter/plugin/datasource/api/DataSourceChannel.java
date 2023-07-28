package com.firestone.datacenter.plugin.datasource.api;

import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

/**
 * @author likui
 * @description 数据源管道
 * @date 2023/7/25 15:42
 **/
public interface DataSourceChannel {
    DataSourceClient createDataSourceClient(BaseConnectionParam baseConnectionParam, DbType dbType);
}
