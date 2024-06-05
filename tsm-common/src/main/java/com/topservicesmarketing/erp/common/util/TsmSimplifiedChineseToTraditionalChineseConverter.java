package com.topservicesmarketing.erp.common.util;

public class TsmSimplifiedChineseToTraditionalChineseConverter {
    public static String convert(String sc){
        if(sc == null || sc.equals("")){
            return sc;
        }
        return TsmZHConverter.convert(sc, TsmZHConverter.TRADITIONAL);
    }
}


