package com.firestone.datacenter.plugin.datasource.dm.param;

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
 * @date 2023/7/31 11:39
 **/
public class DmDataSourceProcessor extends AbstractDataSourceProcessor {
    @Override
    public String getDataSourceDriver() {
        return DataSourcePluginConstants.COM_DM_DRIVER;
    }

    @Override
    public String getJdbcUrl(ConnectionParam connectionParam) {
        DmConnectionParam dmConnectionParam = (DmConnectionParam) connectionParam;
        if (StringUtils.isNotEmpty(dmConnectionParam.getOther())) {
            return String.format("%s?%s", dmConnectionParam.getJdbcUrl(), dmConnectionParam.getOther());
        }
        return dmConnectionParam.getJdbcUrl();
    }

    @Override
    public Connection getConnection(ConnectionParam connectionParam) throws ClassNotFoundException, SQLException, IOException {
        return null;
    }

    @Override
    public BaseDataSourceParamDTO createDatasourceParamDTO(String connectionJson) {
        DmConnectionParam connectionParams = (DmConnectionParam) createConnectionParams(connectionJson);
        DmDataSourceParamDTO dmDataSourceParamDTO = new DmDataSourceParamDTO();

        dmDataSourceParamDTO.setUserName(connectionParams.getUser());
        dmDataSourceParamDTO.setDatabase(connectionParams.getDatabase());
        dmDataSourceParamDTO.setOther(parseOther(connectionParams.getOther()));

        String address = connectionParams.getAddress();
        String[] hostSeperator = address.split(Constants.DOUBLE_SLASH);
        String[] hostPortArray = hostSeperator[hostSeperator.length - 1].split(Constants.COMMA);
        dmDataSourceParamDTO.setPort(Integer.parseInt(hostPortArray[0].split(Constants.COLON)[1]));
        dmDataSourceParamDTO.setHost(hostPortArray[0].split(Constants.COLON)[0]);

        return dmDataSourceParamDTO;
    }

    @Override
    public ConnectionParam createConnectionParams(BaseDataSourceParamDTO datasourceParam) {
        DmDataSourceParamDTO dmDataSourceParamDTO = (DmDataSourceParamDTO) datasourceParam;
        String address = format("%s%s:%s", DataSourcePluginConstants.JDBC_DM, dmDataSourceParamDTO.getHost(), dmDataSourceParamDTO.getPort());
        if (StringUtils.isNotEmpty(dmDataSourceParamDTO.getDatabase())) {
            address += Constants.SINGLE_SLASH + dmDataSourceParamDTO.getDatabase();
        }

        DmConnectionParam dmConnectionParam = new DmConnectionParam();
        dmConnectionParam.setJdbcUrl(address);
        dmConnectionParam.setDatabase(dmDataSourceParamDTO.getDatabase());
        dmConnectionParam.setAddress(address);
        dmConnectionParam.setUser(dmDataSourceParamDTO.getUserName());
        dmConnectionParam.setPassword(dmDataSourceParamDTO.getPassword());
        dmConnectionParam.setDriverClassName(getDataSourceDriver());
        dmConnectionParam.setValidationQuery(getValidationQuery());
        dmConnectionParam.setOther(transformOther(dmDataSourceParamDTO.getOther()));
        dmConnectionParam.setProps(dmDataSourceParamDTO.getOther());

        return dmConnectionParam;
    }

    @Override
    public ConnectionParam createConnectionParams(String connectionJson) {
        return JSON.parseObject(connectionJson, DmConnectionParam.class);
    }

    @Override
    public DataSourceProcessor create() {
        return this;
    }

    @Override
    public DbType getDbType() {
        return DbType.DM;
    }

    @Override
    public String getValidationQuery() {
        return DataSourcePluginConstants.DM_VALIDATION_QUERY;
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
