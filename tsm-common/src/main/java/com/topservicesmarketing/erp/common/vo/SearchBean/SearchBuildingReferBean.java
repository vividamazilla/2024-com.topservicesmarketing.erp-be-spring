package com.topservicesmarketing.erp.common.vo.SearchBean;

import java.io.Serializable;
import java.util.List;

public class SearchBuildingReferBean implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String BuildingReferId;
	List<SearchMachineReferBean>MachineReferIds;
	List<SearchButtonReferBean> CallButtonRefIds;

	public String getBuildingReferId() {
		return BuildingReferId;
	}

	public void setBuildingReferId(String buildingReferId) {
		BuildingReferId = buildingReferId;
	}

	public SearchBuildingReferBean(String buildingReferId, List<SearchMachineReferBean> machineReferIds) {
		BuildingReferId = buildingReferId;
		MachineReferIds = machineReferIds;
	}

	public List<SearchMachineReferBean> getMachineReferIds() {
		return MachineReferIds;
	}

	public void setMachineReferIds(List<SearchMachineReferBean> machineReferIds) {
		MachineReferIds = machineReferIds;
	}

	public SearchBuildingReferBean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public List<SearchButtonReferBean> getCallButtonRefIds() {
		return CallButtonRefIds;
	}

	public void setCallButtonRefIds(List<SearchButtonReferBean> callButtonRefIds) {
		CallButtonRefIds = callButtonRefIds;
	}

	@Override
	public String toString() {
		return "SearchBuildingReferBean{" +
				"BuildingReferId='" + BuildingReferId + '\'' +
				", MachineReferIds=" + MachineReferIds +
				", CallButtonRefIds=" + CallButtonRefIds +
				'}';
	}
}
