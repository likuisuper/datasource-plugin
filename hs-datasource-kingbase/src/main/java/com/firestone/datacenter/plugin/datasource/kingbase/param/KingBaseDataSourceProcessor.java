package com.firestone.datacenter.plugin.datasource.kingbase.param;

import com.alibaba.fastjson.JSON;
import com.firestone.datacenter.plugin.datasource.api.ConnectionParam;
import com.firestone.datacenter.plugin.datasource.api.common.Constants;
import com.firestone.datacenter.plugin.datasource.api.common.DataSourcePluginConstants;
import com.firestone.datacenter.plugin.datasource.api.datasource.AbstractDataSourceProcessor;
import com.firestone.datacenter.plugin.datasource.api.datasource.BaseDataSourceParamDTO;
import com.firestone.datacenter.plugin.datasource.api.datasource.DataSourceProcessor;
import com.firestone.datacenter.plugin.datasource.api.enums.DbType;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import static java.lang.String.format;

/**
 * @author likui
 * @description
 * @date 2023/7/31 10:42
 **/
public class KingBaseDataSourceProcessor extends AbstractDataSourceProcessor {
    @Override
    public String getDataSourceDriver() {
        return DataSourcePluginConstants.COM_KINGBASE_DRIVER;
    }

    @Override
    public String getJdbcUrl(ConnectionParam connectionParam) {
        KingBaseConnectionParam kingBaseConnectionParam = (KingBaseConnectionParam) connectionParam;
        if (StringUtils.isNotEmpty(kingBaseConnectionParam.getOther())) {
            return String.format("%s?%s", kingBaseConnectionParam.getJdbcUrl(), kingBaseConnectionParam.getOther());
        }
        return kingBaseConnectionParam.getJdbcUrl();
    }

    @Override
    public Connection getConnection(ConnectionParam connectionParam) throws ClassNotFoundException, SQLException, IOException {
        return null;
    }

    @Override
    public BaseDataSourceParamDTO createDatasourceParamDTO(String connectionJson) {
        KingBaseConnectionParam connectionParams = (KingBaseConnectionParam) createConnectionParams(connectionJson);
        KingBaseDataSourceParamDTO kingBaseDataSourceParamDTO = new KingBaseDataSourceParamDTO();

        kingBaseDataSourceParamDTO.setUserName(connectionParams.getUser());
        kingBaseDataSourceParamDTO.setDatabase(connectionParams.getDatabase());
        kingBaseDataSourceParamDTO.setOther(parseOther(connectionParams.getOther()));

        String address = connectionParams.getAddress();
        String[] hostSeperator = address.split(Constants.DOUBLE_SLASH);
        String[] hostPortArray = hostSeperator[hostSeperator.length - 1].split(Constants.COMMA);
        kingBaseDataSourceParamDTO.setPort(Integer.parseInt(hostPortArray[0].split(Constants.COLON)[1]));
        kingBaseDataSourceParamDTO.setHost(hostPortArray[0].split(Constants.COLON)[0]);

        return kingBaseDataSourceParamDTO;
    }

    @Override
    public ConnectionParam createConnectionParams(BaseDataSourceParamDTO datasourceParam) {
        KingBaseDataSourceParamDTO kingBaseDataSourceParamDTO = (KingBaseDataSourceParamDTO) datasourceParam;
        String address = format("%s%s:%s", DataSourcePluginConstants.JDBC_KINGBASE, kingBaseDataSourceParamDTO.getHost(), kingBaseDataSourceParamDTO.getPort());
        String jdbcUrl = format("%s/%s", address, kingBaseDataSourceParamDTO.getDatabase());

        KingBaseConnectionParam kingBaseConnectionParam = new KingBaseConnectionParam();
        kingBaseConnectionParam.setJdbcUrl(jdbcUrl);
        kingBaseConnectionParam.setDatabase(kingBaseDataSourceParamDTO.getDatabase());
        kingBaseConnectionParam.setAddress(address);
        kingBaseConnectionParam.setUser(kingBaseDataSourceParamDTO.getUserName());
        kingBaseConnectionParam.setPassword(kingBaseDataSourceParamDTO.getPassword());
        kingBaseConnectionParam.setDriverClassName(getDataSourceDriver());
        kingBaseConnectionParam.setValidationQuery(getValidationQuery());
        kingBaseConnectionParam.setOther(transformOther(kingBaseDataSourceParamDTO.getOther()));
        kingBaseConnectionParam.setProps(kingBaseDataSourceParamDTO.getOther());

        return kingBaseConnectionParam;
    }

    @Override
    public ConnectionParam createConnectionParams(String connectionJson) {
        return JSON.parseObject(connectionJson, KingBaseConnectionParam.class);
    }

    @Override
    public DataSourceProcessor create() {
        return this;
    }

    @Override
    public DbType getDbType() {
        return DbType.KINGBASE;
    }

    @Override
    public String getValidationQuery() {
        return DataSourcePluginConstants.KINGBASE_VALIDATION_QUERY;
    }

    private Map<String, String> parseOther(String other) {
        if (StringUtils.isEmpty(other)) {
            return null;
        }
        Map<String, String> otherMap = new LinkedHashMap<>();
        for (String config : other.split("&")) {
            otherMap.put(config.split("=")[0], config.split("=")[1]);
        }
        return otherMap;
    }

    private String transformOther(Map<String, String> paramMap) {
        if (MapUtils.isEmpty(paramMap)) {
            return null;
        }
        Map<String, String> otherMap = new HashMap<>(paramMap);
        if (MapUtils.isEmpty(otherMap)) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        otherMap.forEach((key, value) -> stringBuilder.append(String.format("%s=%s&", key, value)));
        return stringBuilder.toString();
    }
}
