package com.topservicesmarketing.erp.common.vo.QrcodeBean;

import java.util.ArrayList;
import java.util.List;


public class BuildingJsonBean extends BaseJsonBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	List<Object>BuildingJsonBeanList=new ArrayList<>();
	String BuildingNameStr;
	String BuildingENameStr;
	StringBuffer BuildingNameStrs=new StringBuffer();
	List<Integer> devlist;

	
	public String getBuildingENameStr() {
		return BuildingENameStr;
	}
	public void setBuildingENameStr(String buildingENameStr) {
		BuildingENameStr = buildingENameStr;
	}
	List<MachineJsonBean>MachineJsonBeans;
	
	public List<MachineJsonBean> getMachineJsonBeans() {
		return MachineJsonBeans;
	}
	public void setMachineJsonBeans(List<MachineJsonBean> machineJsonBeans) {
		MachineJsonBeans = machineJsonBeans;
	}
	public String getBuildingNameStr() {
		return BuildingNameStr;
	}
	public void setBuildingNameStr(String buildingNameStr) {
		BuildingNameStr = buildingNameStr;
	}
	
	public StringBuffer getBuildingNameStrs() {
		BuildingNameStrs.append(BuildingNameStr);
		BuildingNameStrs.append(SpitStr);
		BuildingNameStrs.append(BuildingENameStr);
		return BuildingNameStrs;
	}
	public List<Object> getBuildingJsonBeanList() {
		BuildingJsonBeanList.add(getBuildingNameStrs());
		for (MachineJsonBean mb : MachineJsonBeans) {
			BuildingJsonBeanList.add(mb.getMachineJsonBeanList());
		}
//		BuildingJsonBeanList.add(devlist);
		return BuildingJsonBeanList;
	}

	public List<Integer> getDevlist() {
		return devlist;
	}

	public void setDevlist(List<Integer> devlist) {
		this.devlist = devlist;
	}
}
