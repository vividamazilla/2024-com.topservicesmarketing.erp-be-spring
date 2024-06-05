package com.topservicesmarketing.erp.common.vo.QrcodeBean;

import java.util.ArrayList;
import java.util.List;

public class MachineJsonBean extends BaseJsonBean{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String MachineNameStr;
	String MachineENameStr;
	
	StringBuffer MachineNameStrs=new StringBuffer();
	
	
	String Args[]=new String[3];
	List<String>MachineJsonBeanList=new ArrayList<String>();
	public String getMachineNameStr() {
		return MachineNameStr;
	}

	public void setMachineNameStr(String machineNameStr) {
		
		MachineNameStr = machineNameStr;
	}

	public String getMachineENameStr() {
		return MachineENameStr;
	}

	public void setMachineENameStr(String machineENameStr) {
		MachineENameStr = machineENameStr;
	}

	public StringBuffer getMachineNameStrs() {
		MachineNameStrs.append(MachineNameStr);
		MachineNameStrs.append(SpitStr);
		MachineNameStrs.append(MachineENameStr);
		return MachineNameStrs;
	}

	public String[] getArgs() {
		return Args;
	}

	public void setArgs(String[] args) {
		if(args.length>=3) {
			Args=new String[args.length];
		for (int i = 0; i < args.length; i++) {
			Args[i]=args[i];
		}}
	}

	public List<String> getMachineJsonBeanList() {
		MachineJsonBeanList.add(getMachineNameStrs().toString());
		for (String arg : Args) {
			MachineJsonBeanList.add(arg);
		}
		return MachineJsonBeanList;
	}

	

	
	
}