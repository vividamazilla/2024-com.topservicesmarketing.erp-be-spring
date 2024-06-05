package com.topservicesmarketing.erp.service.security.jdbc;

import org.springframework.security.oauth2.provider.token.store.JdbcTokenStore;

import javax.sql.DataSource;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmOAuth2JdbcTokenStore extends JdbcTokenStore {

    private static final String TSM_DEFAULT_ACCESS_TOKEN_INSERT_STATEMENT = "insert into tsm_xOAuth2_access_token (token_id, token, authentication_id, user_name, client_id, authentication, refresh_token) values (?, ?, ?, ?, ?, ?, ?)";
    private static final String TSM_DEFAULT_ACCESS_TOKEN_SELECT_STATEMENT = "select token_id, token from tsm_xOAuth2_access_token where token_id = ?";
    private static final String TSM_DEFAULT_ACCESS_TOKEN_AUTHENTICATION_SELECT_STATEMENT = "select token_id, authentication from tsm_xOAuth2_access_token where token_id = ?";
    private static final String TSM_DEFAULT_ACCESS_TOKEN_FROM_AUTHENTICATION_SELECT_STATEMENT = "select token_id, token from tsm_xOAuth2_access_token where authentication_id = ?";
    private static final String TSM_DEFAULT_ACCESS_TOKENS_FROM_USERNAME_AND_CLIENT_SELECT_STATEMENT = "select token_id, token from tsm_xOAuth2_access_token where user_name = ? and client_id = ?";
    private static final String TSM_DEFAULT_ACCESS_TOKENS_FROM_USERNAME_SELECT_STATEMENT = "select token_id, token from tsm_xOAuth2_access_token where user_name = ?";
    private static final String TSM_DEFAULT_ACCESS_TOKENS_FROM_CLIENTID_SELECT_STATEMENT = "select token_id, token from tsm_xOAuth2_access_token where client_id = ?";
    private static final String TSM_DEFAULT_ACCESS_TOKEN_DELETE_STATEMENT = "delete from tsm_xOAuth2_access_token where token_id = ?";
    private static final String TSM_DEFAULT_ACCESS_TOKEN_DELETE_FROM_REFRESH_TOKEN_STATEMENT = "delete from tsm_xOAuth2_access_token where refresh_token = ?";
    private static final String TSM_DEFAULT_REFRESH_TOKEN_INSERT_STATEMENT = "insert into tsm_xOAuth2_refresh_token (token_id, token, authentication) values (?, ?, ?)";
    private static final String TSM_DEFAULT_REFRESH_TOKEN_SELECT_STATEMENT = "select token_id, token from tsm_xOAuth2_refresh_token where token_id = ?";
    private static final String TSM_DEFAULT_REFRESH_TOKEN_AUTHENTICATION_SELECT_STATEMENT = "select token_id, authentication from tsm_xOAuth2_refresh_token where token_id = ?";
    private static final String TSM_DEFAULT_REFRESH_TOKEN_DELETE_STATEMENT = "delete from tsm_xOAuth2_refresh_token where token_id = ?";
    
    public TsmOAuth2JdbcTokenStore(DataSource dataSource) {
        super(dataSource);
        this.setInsertAccessTokenSql(TSM_DEFAULT_ACCESS_TOKEN_INSERT_STATEMENT);
        this.setSelectAccessTokenSql(TSM_DEFAULT_ACCESS_TOKEN_SELECT_STATEMENT);
        this.setDeleteAccessTokenSql(TSM_DEFAULT_ACCESS_TOKEN_DELETE_STATEMENT);
        this.setInsertRefreshTokenSql(TSM_DEFAULT_REFRESH_TOKEN_INSERT_STATEMENT);
        this.setSelectRefreshTokenSql(TSM_DEFAULT_REFRESH_TOKEN_SELECT_STATEMENT);
        this.setDeleteRefreshTokenSql(TSM_DEFAULT_REFRESH_TOKEN_DELETE_STATEMENT);
        this.setSelectAccessTokenAuthenticationSql(TSM_DEFAULT_ACCESS_TOKEN_AUTHENTICATION_SELECT_STATEMENT);
        this.setSelectRefreshTokenAuthenticationSql(TSM_DEFAULT_REFRESH_TOKEN_AUTHENTICATION_SELECT_STATEMENT);
        this.setSelectAccessTokenFromAuthenticationSql(TSM_DEFAULT_ACCESS_TOKEN_FROM_AUTHENTICATION_SELECT_STATEMENT);
        this.setDeleteAccessTokenFromRefreshTokenSql(TSM_DEFAULT_ACCESS_TOKEN_DELETE_FROM_REFRESH_TOKEN_STATEMENT);
        this.setSelectAccessTokensFromUserNameSql(TSM_DEFAULT_ACCESS_TOKENS_FROM_USERNAME_SELECT_STATEMENT);
        this.setSelectAccessTokensFromUserNameAndClientIdSql(TSM_DEFAULT_ACCESS_TOKENS_FROM_USERNAME_AND_CLIENT_SELECT_STATEMENT);
        this.setSelectAccessTokensFromClientIdSql(TSM_DEFAULT_ACCESS_TOKENS_FROM_CLIENTID_SELECT_STATEMENT);
    }
}
