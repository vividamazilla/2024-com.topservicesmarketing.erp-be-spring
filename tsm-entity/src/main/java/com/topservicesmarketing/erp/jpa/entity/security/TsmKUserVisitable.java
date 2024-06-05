package com.topservicesmarketing.erp.jpa.entity.security;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public interface TsmKUserVisitable {
    <R, E extends Throwable> R accept(TsmKUserVisitor<R, E> visitor) throws E;
}
