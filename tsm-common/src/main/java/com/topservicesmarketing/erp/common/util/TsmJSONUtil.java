package com.topservicesmarketing.erp.common.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmJSONUtil {

    public static synchronized boolean isJSON(String in) {
        boolean valid = true;
        try{
            ObjectMapper mapper = new ObjectMapper();
            mapper.readTree(in);
        } catch(JsonProcessingException e){
            valid = false;
        } catch (IOException e) {
            valid = false;
        }
        return valid;
    }
}
