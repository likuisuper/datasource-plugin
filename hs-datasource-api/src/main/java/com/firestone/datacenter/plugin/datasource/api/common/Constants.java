package com.firestone.datacenter.plugin.datasource.api.common;

/**
 * @author likui
 * @description
 * @date 2023/7/26 16:11
 **/
public final class Constants {

    public static final String COMMA = ",";

    public static final String COLON = ":";

    public static final String QUESTION_MARK="?";

    public static final String DOUBLE_SLASH = "//";

    public static final String SINGLE_SLASH = "/";

    /**
     * AT SIGN
     */
    public static final String AT_SIGN = "@";

    /**
     * datasource encryption salt
     */
    public static final String DATASOURCE_ENCRYPTION_SALT_DEFAULT = "!@#$%^&*";

    /**
     * 暂时写死，最好维护在配置文件中
     */
    public static final Integer EXPIRE_TIME=24;

    public static final Integer CONNECTION_TIME_OUT=10;
}
