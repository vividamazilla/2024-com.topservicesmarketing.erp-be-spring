package com.topservicesmarketing.erp.common.util;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmVerifiCodeUtil {

    public static String generate(int length) {
        StringBuilder builder = new StringBuilder();
        for (int x = 0; x < length; x++) {
            builder.append(ThreadLocalRandom.current().nextInt(0, 10));
        }
        return builder.toString();
    }
}
