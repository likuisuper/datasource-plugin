package com.firestone.datacenter.plugin.datasource.api.plugin;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.ConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceClient;
import com.firestone.datacenter.plugin.datasource.api.common.Constants;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;
import com.firestone.datacenter.plugin.datasource.api.utils.DataSourceUtil;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.RemovalListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.Connection;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/**
 * @author likui
 * @description
 * @date 2023/7/26 10:13
 **/
@Slf4j
public class DataSourceClientProvider {

    private static final long duration = Constants.EXPIRE_TIME;
    private static final Cache<String, DataSourceClient> uniqueId2dataSourceClientCache = CacheBuilder.newBuilder()
            .expireAfterWrite(duration, TimeUnit.HOURS)
            .removalListener((RemovalListener<String, DataSourceClient>) notification -> {
                try (DataSourceClient closedClient = notification.getValue()) {
                    log.info("Datasource: {} is removed from cache due to expire", notification.getKey());
                }
            })
            .maximumSize(200)
            .build();

    private DataSourcePluginManager dataSourcePluginManager;

    private DataSourceClientProvider(){
        initDataSourcePlugin();
    }

    private static class DataSourceClientProviderHolder{
        private static final DataSourceClientProvider dataSourceClientProvider=new DataSourceClientProvider();
    }

    /**
     * 获取实例，JVM保证线程安全
     * @return
     */
    public static DataSourceClientProvider getInstance(){
        return DataSourceClientProviderHolder.dataSourceClientProvider;
    }

    private void initDataSourcePlugin() {
        dataSourcePluginManager = new DataSourcePluginManager();
        dataSourcePluginManager.installPlugin();
    }

    /**
     * 获取连接
     * @param spaceId 空间id
     * @param dbType 数据库类型
     * @param connectionParam 连接参数
     * @return Connection
     */
    public Connection getConnection(String spaceId, DbType dbType, ConnectionParam connectionParam) throws ExecutionException {
        DataSourceClient dataSourceClient = loadClient(spaceId, dbType, connectionParam);
        if(Objects.isNull(dataSourceClient)){
            return null;
        }
        return dataSourceClient.getConnection();
    }

    /**
     * 获取JdbcTemplate
     * @param spaceId 空间id
     * @param dbType 数据库类型
     * @param connectionParam 连接参数
     * @return JdbcTemplate
     */
    public JdbcTemplate getJdbcTemplate(String spaceId, DbType dbType, ConnectionParam connectionParam) throws ExecutionException {
        DataSourceClient dataSourceClient = loadClient(spaceId, dbType, connectionParam);
        if(Objects.isNull(dataSourceClient)){
            return null;
        }
        return dataSourceClient.getJdbcTemplate();
    }

    private DataSourceClient loadClient(String spaceId, DbType dbType, ConnectionParam connectionParam) throws ExecutionException {
        BaseConnectionParam baseConnectionParam = (BaseConnectionParam) connectionParam;
        String datasourceUniqueId = DataSourceUtil.getDatasourceUniqueId(dbType,baseConnectionParam,spaceId);
        log.info("Get sourceClient from datasource:{}", datasourceUniqueId);

        DataSourceClient dataSourceClient = uniqueId2dataSourceClientCache.get(datasourceUniqueId, () -> {
            Map<String, DataSourceChannel> dataSourceChannelMap = dataSourcePluginManager.getDataSourceChannelMap();
            DataSourceChannel dataSourceChannel = dataSourceChannelMap.get(dbType.getCode());
            if (null == dataSourceChannel) {
                throw new RuntimeException(String.format("datasource plugin '%s' is not found", dbType.getCode()));
            }
            return dataSourceChannel.createDataSourceClient(baseConnectionParam, dbType);
        });
        return dataSourceClient;
    }
}
