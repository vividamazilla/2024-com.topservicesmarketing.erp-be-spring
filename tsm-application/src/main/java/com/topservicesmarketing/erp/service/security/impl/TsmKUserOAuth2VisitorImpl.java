package com.topservicesmarketing.erp.service.security.impl;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKUserEntity;
import com.topservicesmarketing.erp.jpa.entity.security.TsmKUserVisitor;
import com.topservicesmarketing.erp.service.security.TsmOAuth2Role;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.StandardPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
@Component("TsmKUserOAuth2Visitor")
public class TsmKUserOAuth2VisitorImpl implements TsmKUserVisitor<User, RuntimeException> {

    @Override
    public User visit(TsmKUserEntity account) throws RuntimeException {
        HttpServletRequest request  = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String sms = request.getHeader("Sms-Authorization");
        List<SimpleGrantedAuthority> grantedAuthorities = new ArrayList<>();
        if (account.getIdentity().equals(TsmKUserEntity.Identity.ADMIN)) {
          grantedAuthorities.add(TsmOAuth2Role.TSM_ROLE_ADMIN.getAuthority());
        }
        if (account.getIdentity().equals(TsmKUserEntity.Identity.STAFF)) {
          grantedAuthorities.add(TsmOAuth2Role.TSM_ROLE_SALES.getAuthority());
        }
        if (account.getIdentity().equals(TsmKUserEntity.Identity.SALES)) {
            grantedAuthorities.add(TsmOAuth2Role.TSM_ROLE_SALES.getAuthority());
        }
        if (account.getIdentity().equals(TsmKUserEntity.Identity.PROMOTER)) {
            grantedAuthorities.add(TsmOAuth2Role.TSM_ROLE_PROMOTER.getAuthority());
        }
        if (account.getIdentity().equals(TsmKUserEntity.Identity.DRIVER)) {
            grantedAuthorities.add(TsmOAuth2Role.TSM_ROLE_DRIVER.getAuthority());
        }
        if (account.getIdentity().equals(TsmKUserEntity.Identity.FM)) {
            grantedAuthorities.add(TsmOAuth2Role.TSM_ROLE_FM.getAuthority());
        }
        if (account.getIdentity().equals(TsmKUserEntity.Identity.WAREHOUSE)) {
            grantedAuthorities.add(TsmOAuth2Role.TSM_ROLE_WAREHOUSE.getAuthority());
        }
        return new User(account.getIdentifier(), sms != null ?
              new StandardPasswordEncoder().encode(sms) : account.getPassword(),
              account.getActivated() == 1 ? true : false,
              true, true, account.getActive() == 1 ? true : false, grantedAuthorities);
    }
}
