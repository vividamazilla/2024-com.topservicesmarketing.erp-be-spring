package com.topservicesmarketing.erp.common.util;

import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TsmStringUtil {

    /**
     * @param text text
     * @return list of non repeatable words, not null
     */
    public static List<String> textToWords(String text) {
        return StringUtils.isEmpty(text) ?
                Collections.emptyList() :
                Stream.of(text).
                        flatMap(s -> Arrays.stream(s.split("\\s"))).
                        map(String::trim).
                        filter(s -> !s.isEmpty()).
                        map(String::toLowerCase).
                        distinct().
                        collect(Collectors.toList());
    }

    /**
     * @return 判断字符串是否为数字
     */
    public static boolean isNumeric0(String str) {
        for (int i = str.length(); --i >= 0; ) {
            int chr = str.charAt(i);
            if (chr < 48 || chr > 57)
                return false;
        }
        return true;
    }
}
