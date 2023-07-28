package com.firestone.datacenter.plugin.datasource.api;

import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.Connection;

/**
 * @author likui
 * @description
 * @date 2023/7/25 15:43
 **/
public interface DataSourceClient extends AutoCloseable{
    /**
     * 数据源连接check
     */
    void checkClient();

    /**
     * 关闭数据源
     */
    @Override
    void close();

    /**
     * 获取连接
     * @return Connection
     */
    Connection getConnection();

    /**
     * 获取JdbcTemplate
     * @return JdbcTemplate
     */
    JdbcTemplate getJdbcTemplate();
}
