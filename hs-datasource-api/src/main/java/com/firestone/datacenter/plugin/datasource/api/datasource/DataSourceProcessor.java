package com.firestone.datacenter.plugin.datasource.api.datasource;

import com.firestone.datacenter.plugin.datasource.api.ConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * @author likui
 * @description
 * @date 2023/7/26 13:49
 **/
public interface DataSourceProcessor {

    /**
     * 获取数据源驱动
     *
     * @return
     */
    String getDataSourceDriver();

    /**
     * 获取jdbcUrl
     *
     * @param connectionParam connection param
     */
    String getJdbcUrl(ConnectionParam connectionParam);

    /**
     * 获取Connection
     *
     * @param connectionParam connectionParam
     * @return {@link Connection}
     */
    Connection getConnection(ConnectionParam connectionParam) throws ClassNotFoundException, SQLException, IOException;


    /**
     * 根据json字符串创建参数
     */
    BaseDataSourceParamDTO createDatasourceParamDTO(String connectionJson);

    /**
     * 根据数据源参数创建连接参数
     */
    ConnectionParam createConnectionParams(BaseDataSourceParamDTO datasourceParam);

    /**
     * 反序列json 连接参数
     */
    ConnectionParam createConnectionParams(String connectionJson);

    /**
     * get datasource processor
     */
    DataSourceProcessor create();

    /**
     * @return {@link DbType}
     */
    DbType getDbType();

    /**
     * get validation Query
     */
    String getValidationQuery();

    /**
     * 获取数据源标识
     *
     * @param connectionParam
     * @param dbType
     * @param spaceId
     * @return
     */
    String getDatasourceUniqueId(ConnectionParam connectionParam, DbType dbType, String spaceId);

}
