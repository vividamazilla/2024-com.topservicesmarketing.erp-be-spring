package com.topservicesmarketing.erp.service.security;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public enum TsmOAuth2Role {

    TSM_ROLE_ADMIN,
    TSM_ROLE_CLIENT,
    TSM_ROLE_STAFF,
    TSM_ROLE_SALES,
    TSM_ROLE_PROMOTER,
    TSM_ROLE_DRIVER,
    TSM_ROLE_WAREHOUSE,
    TSM_ROLE_FM;

    private SimpleGrantedAuthority authority;

    public SimpleGrantedAuthority getAuthority() {
      return authority;
    }

    TsmOAuth2Role() {
      authority = new SimpleGrantedAuthority(this.name());
    }
}
