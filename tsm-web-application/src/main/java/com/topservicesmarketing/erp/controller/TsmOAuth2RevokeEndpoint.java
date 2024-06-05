package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.service.security.TsmOAuth2Service;
import com.topservicesmarketing.erp.service.security.TsmOAuth2TokenType;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
@RestController
@RequestMapping("/oauth")
@Api(value = "OAuth2 Token Revocation API Endpoint", description = "Revoke OAuth2 Token Endpoint")
public class TsmOAuth2RevokeEndpoint {

    @Autowired
    TsmOAuth2Service tsmOAuth2Service;

    @RequestMapping(value = "/revoke", method = RequestMethod.POST)
    public boolean revokeToken(@RequestParam("token") String token,
                            @RequestParam(value = "tsmOAuth2TokenType", required = false) TsmOAuth2TokenType tsmOAuth2TokenType,
                            Principal principal) {
        tsmOAuth2Service.revoke(token, tsmOAuth2TokenType, principal);
        return true;
    }
}
