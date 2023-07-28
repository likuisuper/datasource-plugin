package com.firestone.datacenter.plugin.datasource.api.plugin;

import com.firestone.datacenter.plugin.datasource.api.datasource.DataSourceProcessor;
import lombok.extern.slf4j.Slf4j;
import static java.lang.String.format;
import java.util.Collections;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author likui
 * @description
 * @date 2023/7/26 13:51
 **/
@Slf4j
public class DataSourceProcessorManager {
    private static final Map<String, DataSourceProcessor> dataSourceProcessorMap = new ConcurrentHashMap<>();

    public Map<String, DataSourceProcessor> getDataSourceProcessorMap() {
        return Collections.unmodifiableMap(dataSourceProcessorMap);
    }

    public void installProcessor() {
        ServiceLoader.load(DataSourceProcessor.class).forEach(processor -> {
            String name = processor.getDbType().name();
            if(dataSourceProcessorMap.containsKey(name)){
                throw new IllegalStateException(format("Duplicate datasource plugins named '%s'", name));
            }
            loadDataSourceProcessor(processor);
        });
    }

    private void loadDataSourceProcessor(DataSourceProcessor processor) {
        DataSourceProcessor dataSourceProcessor = processor.create();
        dataSourceProcessorMap.put(processor.getDbType().name(),dataSourceProcessor);
    }
}
