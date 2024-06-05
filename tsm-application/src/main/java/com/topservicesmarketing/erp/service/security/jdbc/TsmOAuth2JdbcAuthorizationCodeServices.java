package com.topservicesmarketing.erp.service.security.jdbc;

import org.springframework.security.oauth2.provider.code.JdbcAuthorizationCodeServices;

import javax.sql.DataSource;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmOAuth2JdbcAuthorizationCodeServices extends JdbcAuthorizationCodeServices {

    private static final String TSM_DEFAULT_SELECT_STATEMENT = "select code, authentication from tsm_xOAuth2_code where code = ?";
    private static final String TSM_DEFAULT_INSERT_STATEMENT = "insert into tsm_xOAuth2_code (code, authentication) values (?, ?)";
    private static final String TSM_DEFAULT_DELETE_STATEMENT = "delete from tsm_xOAuth2_code where code = ?";

    public TsmOAuth2JdbcAuthorizationCodeServices(DataSource dataSource) {
        super(dataSource);
        this.setSelectAuthenticationSql(TSM_DEFAULT_SELECT_STATEMENT);
        this.setInsertAuthenticationSql(TSM_DEFAULT_INSERT_STATEMENT);
        this.setDeleteAuthenticationSql(TSM_DEFAULT_DELETE_STATEMENT);
    }

}
