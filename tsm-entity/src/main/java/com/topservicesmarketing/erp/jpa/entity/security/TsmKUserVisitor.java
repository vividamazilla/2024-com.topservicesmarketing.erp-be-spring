package com.topservicesmarketing.erp.jpa.entity.security;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKUserEntity;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public interface TsmKUserVisitor<R, E extends Throwable> {
    R visit(TsmKUserEntity account) throws E;
}
