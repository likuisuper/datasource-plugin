package com.firestone.datacenter.plugin.datasource.api.provider;

import com.firestone.datacenter.plugin.datasource.api.common.Constants;
import com.firestone.datacenter.plugin.datasource.api.utils.DataSourceUtil;
import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.common.DataSourcePluginConstants;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;
import com.zaxxer.hikari.HikariDataSource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.sql.Driver;
import java.time.Duration;
import java.util.Objects;

/**
 * @author likui
 * @description 数据源提供
 * @date 2023/7/25 16:57
 **/
@Slf4j
public class JDBCDataSourceProvider {
    public static HikariDataSource createJdbcDataSource(BaseConnectionParam param, DbType dbType) {
        String jdbcUrl = DataSourceUtil.getJdbcUrl(dbType, param);
        log.info("Creating HikariDataSource pool for maxActive:{}, jdbcUrl:{}", DataSourcePluginConstants.DATASOURCE_MAX_ACTIVE, jdbcUrl);
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        loaderJdbcDriver(classLoader, param, dbType);
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(jdbcUrl);
        dataSource.setUsername(param.getUser());
        dataSource.setPassword(param.getPassword());
        dataSource.setDriverClassName(param.getDriverClassName());
        dataSource.setConnectionTestQuery(param.getValidationQuery());
        dataSource.setMinimumIdle(DataSourcePluginConstants.DATASOURCE_MIN_IDLE);
        dataSource.setMaximumPoolSize(DataSourcePluginConstants.DATASOURCE_MAX_ACTIVE);
        if (Objects.nonNull(param.getProps())) {
            param.getProps().forEach(dataSource::addDataSourceProperty);
        }
        dataSource.setConnectionTimeout(Duration.ofSeconds(Constants.CONNECTION_TIME_OUT).toMillis());
        log.info("Creating HikariDataSource pool success.");
        return dataSource;
    }


    protected static void loaderJdbcDriver(ClassLoader classLoader, BaseConnectionParam properties, DbType dbType) {
        String drv = StringUtils.isBlank(properties.getDriverClassName()) ? DataSourceUtil.getDataSourceDriver(dbType) : properties.getDriverClassName();
        try {
            final Class<?> clazz = Class.forName(drv, true, classLoader);
            final Driver driver = (Driver) clazz.newInstance();
            if (!driver.acceptsURL(properties.getJdbcUrl())) {
                log.warn("Jdbc driver loading error. Driver {} cannot accept url.", drv);
                throw new RuntimeException("Jdbc driver loading error.");
            }
            if (dbType.equals(DbType.MYSQL)) {
                if (driver.getMajorVersion() >= DataSourcePluginConstants.MYSQL_VERSION_8) {
                    properties.setDriverClassName(drv);
                } else {
                    properties.setDriverClassName(DataSourcePluginConstants.COM_MYSQL_JDBC_DRIVER);
                }
                return;
            }
            //兼容没有指明驱动类全限定类名，设置默认值
            if (StringUtils.isBlank(properties.getDriverClassName())) {
                properties.setDriverClassName(drv);
            }
        } catch (final Exception e) {
            log.warn("The specified driver not suitable.");
        }
    }

}
