package com.topservicesmarketing.erp.common.vo;

import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.topservicesmarketing.erp.common.vo.QrcodeBean.EstateJsonBean;

public class EstateJsonBeanUtil{
	
	
	public static String toJson(List<EstateJsonBean>list) {
		Gson gson=new GsonBuilder().disableHtmlEscaping().disableInnerClassSerialization().create();
		List<List<Object>>outList=new ArrayList();
		for (EstateJsonBean ejb : list) {
			outList.add(ejb.getEstateJsonBeanList());
		}
		return gson.toJson(outList);
		
	}
	
	
}
