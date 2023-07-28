package com.firestone.datacenter.plugin.datasource.api.utils;

import com.firestone.datacenter.plugin.datasource.api.ConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.datasource.DataSourceProcessor;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;
import com.firestone.datacenter.plugin.datasource.api.plugin.DataSourceProcessorProvider;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * @author likui
 * @description
 * @date 2023/7/25 16:54
 **/
@Slf4j
public class DataSourceUtil {

    public static DataSourceProcessor getDataSourceProcessor(DbType dbType) {
        Map<String, DataSourceProcessor> dataSourceProcessorMap = DataSourceProcessorProvider.getInstance().getDataSourceProcessorMap();
        if (!dataSourceProcessorMap.containsKey(dbType.name())) {
            throw new IllegalArgumentException("illegal datasource type");
        }
        return dataSourceProcessorMap.get(dbType.name());
    }

    public static String getJdbcUrl(DbType dbType, ConnectionParam connectionParam) {
        return getDataSourceProcessor(dbType).getJdbcUrl(connectionParam);
    }

    public static String getDataSourceDriver(DbType dbType) {
        return getDataSourceProcessor(dbType).getDataSourceDriver();
    }

    public static String getDatasourceUniqueId(DbType dbType, ConnectionParam connectionParam, String spaceId) {
        return getDataSourceProcessor(dbType).getDatasourceUniqueId(connectionParam, dbType, spaceId);
    }

    public static ConnectionParam buildConnectionParams(BaseDataSourceParamDTO baseDataSourceParamDTO){
        ConnectionParam connectionParams = getDataSourceProcessor(baseDataSourceParamDTO.getType()).createConnectionParams(baseDataSourceParamDTO);
        log.info("parameters map:{}", connectionParams);
        return connectionParams;
    }

    public static ConnectionParam buildConnectionParams(DbType dbType, String connectionJson) {
        return getDataSourceProcessor(dbType).createConnectionParams(connectionJson);
    }

    public static BaseDataSourceParamDTO buildDatasourceParamDTO(DbType dbType, String connectionParams) {
        return getDataSourceProcessor(dbType).createDatasourceParamDTO(connectionParams);
    }
}
