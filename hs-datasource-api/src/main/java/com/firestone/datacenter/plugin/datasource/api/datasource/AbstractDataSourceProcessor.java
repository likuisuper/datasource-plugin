package com.firestone.datacenter.plugin.datasource.api.datasource;

import com.firestone.datacenter.plugin.datasource.api.BaseConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.ConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;
import com.firestone.datacenter.plugin.datasource.api.utils.PasswordUtils;

import java.text.MessageFormat;

/**
 * @author likui
 * @description
 * @date 2023/7/26 16:04
 **/
public abstract class AbstractDataSourceProcessor implements DataSourceProcessor{
    @Override
    public String getDatasourceUniqueId(ConnectionParam connectionParam, DbType dbType, String spaceId) {
        BaseConnectionParam baseConnectionParam = (BaseConnectionParam) connectionParam;
        return MessageFormat.format("{0}@{1}@{2}@{3}@{4}",spaceId, dbType.getCode(), baseConnectionParam.getUser(),
                PasswordUtils.encodePassword(baseConnectionParam.getPassword()), baseConnectionParam.getJdbcUrl());
    }
}
