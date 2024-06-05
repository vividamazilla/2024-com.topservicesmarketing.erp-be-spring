package com.topservicesmarketing.erp.common.util;

import org.springframework.jndi.JndiLocatorDelegate;

import javax.naming.NamingException;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmJNDIUtil {

    private static TsmJNDIUtil ourInstance = new TsmJNDIUtil();
    private String profile;

    public static TsmJNDIUtil getInstance() {
        return ourInstance;
    }

    private TsmJNDIUtil() {
        JndiLocatorDelegate jndiLocatorDelegate = JndiLocatorDelegate.createDefaultResourceRefLocator();
        try {
            this.profile = jndiLocatorDelegate.lookup("java:/comp/env/ecm/springProfilesActive", String.class).split(",")[0];
        } catch (NamingException ignore) {}
    }

    public synchronized String getString(String name) {
        JndiLocatorDelegate jndiLocatorDelegate = JndiLocatorDelegate.createDefaultResourceRefLocator();
        String rtn = null;
        try {
            rtn = jndiLocatorDelegate.lookup("java:/comp/env/ecm/" + this.profile + "/" + name, String.class);
        } catch (NamingException ignore) {
            System.out.println("java:/comp/env/ecm/" + this.profile + "/" + name + " not found in context.xml");
        }
        return rtn;
    }

    public synchronized Integer getInteger(String name) {
        JndiLocatorDelegate jndiLocatorDelegate = JndiLocatorDelegate.createDefaultResourceRefLocator();
        Integer rtn = null;
        try {
            rtn = jndiLocatorDelegate.lookup("java:/comp/env/ecm/" + this.profile + "/" + name, Integer.class);
        } catch (NamingException ignore) {}
        return rtn;
    }

    public synchronized Boolean getBoolean(String name) {
        JndiLocatorDelegate jndiLocatorDelegate = JndiLocatorDelegate.createDefaultResourceRefLocator();
        Boolean rtn = null;
        try {
            rtn = jndiLocatorDelegate.lookup("java:/comp/env/ecm/" + this.profile + "/" + name, Boolean.class);
        } catch (NamingException ignore) {}
        return rtn;
    }
}
