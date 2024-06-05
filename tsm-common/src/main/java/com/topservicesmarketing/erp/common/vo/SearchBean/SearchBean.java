package com.topservicesmarketing.erp.common.vo.SearchBean;

import java.io.Serializable;
import java.util.List;

public class SearchBean implements Serializable{
	
	List<SearchBuildingReferBean>BuildingReferIds;
	String UserReferId;
	
	String EstateReferId;

	public List<SearchBuildingReferBean> getBuildingReferIds() {
		return BuildingReferIds;
	}

	public void setBuildingReferIds(List<SearchBuildingReferBean> buildingReferIds) {
		BuildingReferIds = buildingReferIds;
	}

	public String getEstateReferId() {
		return EstateReferId;
	}

	public void setEstateReferId(String estateReferId) {
		EstateReferId = estateReferId;
	}
	
	
	public String getUserReferId() {
		return UserReferId;
	}

	public void setUserReferId(String userReferId) {
		UserReferId = userReferId;
	}

	public SearchBean(List<SearchBuildingReferBean> buildingReferIds, String userReferId, String estateReferId) {
		super();
		BuildingReferIds = buildingReferIds;
		UserReferId = userReferId;
		EstateReferId = estateReferId;
	}

	public SearchBean() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "SearchBean{" +
				"BuildingReferIds=" + BuildingReferIds +
				", UserReferId='" + UserReferId + '\'' +
				", EstateReferId='" + EstateReferId + '\'' +
				'}';
	}
}
