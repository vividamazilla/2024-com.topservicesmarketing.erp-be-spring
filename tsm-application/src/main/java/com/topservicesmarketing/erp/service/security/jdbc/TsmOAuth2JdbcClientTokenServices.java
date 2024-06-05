package com.topservicesmarketing.erp.service.security.jdbc;

import org.springframework.security.oauth2.client.token.JdbcClientTokenServices;

import javax.sql.DataSource;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmOAuth2JdbcClientTokenServices extends JdbcClientTokenServices {

    private static final String TSM_DEFAULT_ACCESS_TOKEN_INSERT_STATEMENT = "insert into tsm_xOAuth2_client_token (token_id, token, authentication_id, user_name, client_id) values (?, ?, ?, ?, ?)";
    private static final String TSM_DEFAULT_ACCESS_TOKEN_FROM_AUTHENTICATION_SELECT_STATEMENT = "select token_id, token from tsm_xOAuth2_client_token where authentication_id = ?";
    private static final String TSM_DEFAULT_ACCESS_TOKEN_DELETE_STATEMENT = "delete from tsm_xOAuth2_client_token where authentication_id = ?";
    
    public TsmOAuth2JdbcClientTokenServices(DataSource dataSource) {
        super(dataSource);
        this.setInsertAccessTokenSql(TSM_DEFAULT_ACCESS_TOKEN_INSERT_STATEMENT);
        this.setSelectAccessTokenSql(TSM_DEFAULT_ACCESS_TOKEN_FROM_AUTHENTICATION_SELECT_STATEMENT);
        this.setDeleteAccessTokenSql(TSM_DEFAULT_ACCESS_TOKEN_DELETE_STATEMENT);
    }
}
