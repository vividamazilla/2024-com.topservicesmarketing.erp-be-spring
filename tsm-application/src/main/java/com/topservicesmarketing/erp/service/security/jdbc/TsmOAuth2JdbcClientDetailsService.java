package com.topservicesmarketing.erp.service.security.jdbc;

import org.springframework.security.oauth2.provider.client.JdbcClientDetailsService;

import javax.sql.DataSource;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmOAuth2JdbcClientDetailsService extends JdbcClientDetailsService {

    private static final String TSM_CLIENT_FIELDS_FOR_UPDATE = "resource_ids, scope, "
            + "authorized_grant_types, web_server_redirect_uri, authorities, access_token_validity, "
            + "refresh_token_validity, additional_information, autoapprove";
    private static final String TSM_CLIENT_FIELDS = "client_secret, " + TSM_CLIENT_FIELDS_FOR_UPDATE;
    private static final String BASE_FIND_STATEMENT = "select client_id, " + TSM_CLIENT_FIELDS
            + " from tsm_xOAuth2_client_details";
    private static final String TSM_DEFAULT_FIND_STATEMENT = BASE_FIND_STATEMENT + " order by client_id";
    private static final String TSM_DEFAULT_SELECT_STATEMENT = BASE_FIND_STATEMENT + " where client_id = ?";
    private static final String TSM_DEFAULT_INSERT_STATEMENT = "insert into tsm_xOAuth2_client_details (" + TSM_CLIENT_FIELDS
            + ", client_id) values (?,?,?,?,?,?,?,?,?,?,?)";
    private static final String TSM_DEFAULT_UPDATE_STATEMENT = "update tsm_xOAuth2_client_details " + "set "
            + TSM_CLIENT_FIELDS_FOR_UPDATE.replaceAll(", ", "=?, ") + "=? where client_id = ?";
    private static final String TSM_DEFAULT_UPDATE_SECRET_STATEMENT = "update tsm_xOAuth2_client_details "
            + "set client_secret = ? where client_id = ?";
    private static final String TSM_DEFAULT_DELETE_STATEMENT = "delete from tsm_xOAuth2_client_details where client_id = ?";
    
    public TsmOAuth2JdbcClientDetailsService(DataSource dataSource) {
        super(dataSource);
        this.setSelectClientDetailsSql(TSM_DEFAULT_SELECT_STATEMENT);
        this.setDeleteClientDetailsSql(TSM_DEFAULT_DELETE_STATEMENT);
        this.setUpdateClientDetailsSql(TSM_DEFAULT_UPDATE_STATEMENT);
        this.setUpdateClientSecretSql(TSM_DEFAULT_UPDATE_SECRET_STATEMENT);
        this.setInsertClientDetailsSql(TSM_DEFAULT_INSERT_STATEMENT);
        this.setFindClientDetailsSql(TSM_DEFAULT_FIND_STATEMENT);
    }
}
