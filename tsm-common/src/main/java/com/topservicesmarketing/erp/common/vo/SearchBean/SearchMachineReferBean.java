package com.topservicesmarketing.erp.common.vo.SearchBean;

import java.io.Serializable;
import java.util.List;

public class SearchMachineReferBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	String MachineReferId;
	List<SearchButtonReferBean> ButtonRefIds;



	public SearchMachineReferBean(String machineReferId, List<SearchButtonReferBean> buttonRefIds) {
		MachineReferId = machineReferId;
		ButtonRefIds = buttonRefIds;
	}

	public SearchMachineReferBean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getMachineReferId() {
		return MachineReferId;
	}

	public void setMachineReferId(String machineReferId) {
		MachineReferId = machineReferId;
	}

	public List<SearchButtonReferBean> getButtonRefIds() {
		return ButtonRefIds;
	}

	public void setButtonRefIds(List<SearchButtonReferBean> buttonRefIds) {
		ButtonRefIds = buttonRefIds;
	}


	@Override
	public String toString() {
		return "SearchMachineReferBean{" +
				"MachineReferId='" + MachineReferId + '\'' +
				", ButtonRefIds=" + ButtonRefIds +
				'}';
	}
}
