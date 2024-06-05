package com.topservicesmarketing.erp.common.util;

public class TsmNumberUtil {

    public static double round(double number, int scale) {
        if (scale < 0) {
            return number;
        } else {
            double base = Math.pow(10, scale);
            //四捨五入到第 scale 位
            return Math.round(number * base) / base;
        }
    }
}
