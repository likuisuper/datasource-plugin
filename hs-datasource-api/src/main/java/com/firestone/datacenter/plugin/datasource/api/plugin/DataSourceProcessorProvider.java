package com.firestone.datacenter.plugin.datasource.api.plugin;

import com.firestone.datacenter.plugin.datasource.api.datasource.DataSourceProcessor;

import java.util.Map;

/**
 * @author likui
 * @description
 * @date 2023/7/26 14:04
 **/
public class DataSourceProcessorProvider {

    private DataSourceProcessorManager dataSourceProcessorManager;

    private DataSourceProcessorProvider() {
        initDataSourceProcessor();
    }

    private static class DataSourceProcessorProviderHolder {
        private static final DataSourceProcessorProvider dataSourceProcessorProvider = new DataSourceProcessorProvider();
    }

    public static DataSourceProcessorProvider getInstance() {
        return DataSourceProcessorProviderHolder.dataSourceProcessorProvider;
    }

    public Map<String, DataSourceProcessor> getDataSourceProcessorMap() {
        return dataSourceProcessorManager.getDataSourceProcessorMap();
    }

    private void initDataSourceProcessor() {
        dataSourceProcessorManager = new DataSourceProcessorManager();
        dataSourceProcessorManager.installProcessor();
    }
}
