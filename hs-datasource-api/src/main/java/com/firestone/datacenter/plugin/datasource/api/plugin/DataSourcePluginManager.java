package com.firestone.datacenter.plugin.datasource.api.plugin;

import com.firestone.datacenter.plugin.datasource.api.DataSourceChannel;
import com.firestone.datacenter.plugin.datasource.api.DataSourceChannelFactory;
import lombok.extern.slf4j.Slf4j;
import static java.lang.String.format;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author likui
 * @description
 * @date 2023/7/26 10:05
 **/
@Slf4j
public class DataSourcePluginManager {


    /**
     * 插件类型MAP
     */
    private final Map<String, DataSourceChannel> datasourceClientMap = new ConcurrentHashMap<>();

    public Map<String,DataSourceChannel> getDataSourceChannelMap(){
        return Collections.unmodifiableMap(datasourceClientMap);
    }

    /**
     * 加载定义的数据源
     */
    public void installPlugin() {
        ServiceLoader.load(DataSourceChannelFactory.class).forEach(factory -> {
            final String name = factory.getName();
            log.info("Registering datasource plugin start: {}", name);
            if (datasourceClientMap.containsKey(name)) {
                throw new IllegalStateException(format("Duplicate datasource plugins named '%s'", name));
            }
            loadDataSourceClient(factory);
            log.info("Registered datasource plugin success: {}", name);
        });
    }

    private void loadDataSourceClient(DataSourceChannelFactory factory) {
        DataSourceChannel dataSourceChannel = factory.create();
        datasourceClientMap.put(factory.getName(), dataSourceChannel);
    }
}
