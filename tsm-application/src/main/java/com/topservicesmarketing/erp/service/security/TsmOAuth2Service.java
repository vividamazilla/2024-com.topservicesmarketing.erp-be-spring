package com.topservicesmarketing.erp.service.security;

import java.security.Principal;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public interface TsmOAuth2Service {

    boolean revoke(String token, TsmOAuth2TokenType tokenType, Principal principal);
}
