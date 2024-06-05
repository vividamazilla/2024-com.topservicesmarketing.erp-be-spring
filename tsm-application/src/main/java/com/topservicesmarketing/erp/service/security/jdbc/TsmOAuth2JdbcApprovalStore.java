package com.topservicesmarketing.erp.service.security.jdbc;

import org.springframework.security.oauth2.provider.approval.JdbcApprovalStore;

import javax.sql.DataSource;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmOAuth2JdbcApprovalStore extends JdbcApprovalStore {

    private static final String TSM_DEFAULT_ADD_APPROVAL_STATEMENT = String.format("insert into %s ( %s ) values (?,?,?,?,?,?)", new Object[]{"tsm_xOAauth2_approvals", "expiresAt,status,lastModifiedAt,userId,clientId,scope"});
    private static final String TSM_DEFAULT_REFRESH_APPROVAL_STATEMENT = String.format("update %s set expiresAt=?, status=?, lastModifiedAt=? where userId=? and clientId=? and scope=?", new Object[]{"tsm_xOAauth2_approvals"});
    private static final String TSM_DEFAULT_GET_APPROVAL_SQL = String.format("select %s from %s where userId=? and clientId=?", new Object[]{"expiresAt,status,lastModifiedAt,userId,clientId,scope", "tsm_xOAauth2_approvals"});
    private static final String TSM_DEFAULT_DELETE_APPROVAL_SQL = String.format("delete from %s where userId=? and clientId=? and scope=?", new Object[]{"tsm_xOAauth2_approvals"});
    private static final String TSM_DEFAULT_EXPIRE_APPROVAL_STATEMENT = String.format("update %s set expiresAt = ? where userId=? and clientId=? and scope=?", new Object[]{"tsm_xOAauth2_approvals"});

    public TsmOAuth2JdbcApprovalStore(DataSource dataSource) {
        super(dataSource);
        this.setAddApprovalStatement(TSM_DEFAULT_ADD_APPROVAL_STATEMENT);
        this.setFindApprovalStatement(TSM_DEFAULT_GET_APPROVAL_SQL);
        this.setDeleteApprovalStatment(TSM_DEFAULT_DELETE_APPROVAL_SQL);
        this.setExpireApprovalStatement(TSM_DEFAULT_EXPIRE_APPROVAL_STATEMENT);
        this.setRefreshApprovalStatement(TSM_DEFAULT_REFRESH_APPROVAL_STATEMENT);
    }
}
