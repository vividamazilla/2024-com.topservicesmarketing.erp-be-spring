package com.topservicesmarketing.erp.common.vo.QrcodeBean;

import java.util.ArrayList;
import java.util.List;

public class EstateJsonBean extends BaseJsonBean{
	/**
	 * 
	 */
	List<Object>EstateJsonBeanList=new ArrayList<Object>();
	private static final long serialVersionUID = 1L;
	String EstateNameStr;
	
	String EstateENameStr;
	
	StringBuffer EstateNameStrs=new StringBuffer();


	public void setBjbs_(List<BuildingJsonBean> bjbs_) {
		this.bjbs_ = bjbs_;
	}



	List<BuildingJsonBean> bjbs_;
	
	public String getEstateNameStr() {
		return EstateNameStr;
	}
	public void setEstateNameStr(String estateNameStr) {
		EstateNameStr = estateNameStr;
	}
	
	
	
	public String getEstateENameStr() {
		return EstateENameStr;
	}
	public void setEstateENameStr(String estateENameStr) {
		EstateENameStr = estateENameStr;
	}
	public StringBuffer getEstateNameStrs() {
		EstateNameStrs.append(EstateNameStr);
		EstateNameStrs.append(SpitStr);
		EstateNameStrs.append(EstateENameStr);
		return EstateNameStrs;
	}
	public List<Object> getEstateJsonBeanList() {
		EstateJsonBeanList.add(getEstateNameStrs());
		if(!bjbs_.isEmpty()) {
			for (BuildingJsonBean bjb : bjbs_) {
				EstateJsonBeanList.add(bjb.getBuildingJsonBeanList());
			}
		}
		return EstateJsonBeanList;
	}








}
