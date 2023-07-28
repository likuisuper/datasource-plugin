package com.firestone.datacenter.plugin.datasource.api;

/**
 * @author likui
 * @description
 * @date 2023/7/25 15:48
 **/
public interface DataSourceChannelFactory {
    /**
     * 获取数据源channel
     *
     * @return
     */
    DataSourceChannel create();

    /**
     * 获取插件名称
     *
     * @return
     */
    String getName();
}
