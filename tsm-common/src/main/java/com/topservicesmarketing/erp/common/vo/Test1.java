package com.topservicesmarketing.erp.common.vo;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.topservicesmarketing.erp.common.vo.QrcodeBean.BuildingJsonBean;
import com.topservicesmarketing.erp.common.vo.QrcodeBean.EstateJsonBean;
import com.topservicesmarketing.erp.common.vo.QrcodeBean.MachineJsonBean;
import com.topservicesmarketing.erp.common.vo.SearchBean.SearchBean;
import com.topservicesmarketing.erp.common.vo.SearchBean.SearchBuildingReferBean;
import com.topservicesmarketing.erp.common.vo.SearchBean.SearchButtonReferBean;
import com.topservicesmarketing.erp.common.vo.SearchBean.SearchMachineReferBean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;




public class Test1 {
	public void test() {
		List<EstateJsonBean> list=new ArrayList();
		EstateJsonBean ejb=new EstateJsonBean();
		ejb.setEstateNameStr("cccc");
		ejb.setEstateENameStr("1111");
		List<BuildingJsonBean>bjbs=new ArrayList();
		BuildingJsonBean bjb=new BuildingJsonBean();
		bjb.setBuildingNameStr("1111");
		bjb.setBuildingENameStr("1111");
		List<MachineJsonBean> machineJsonBeans=new ArrayList<>();
		MachineJsonBean mjb=new MachineJsonBean();
		String[] args=new String[3];
		args[0]="1111";
		args[1]="1112";
		args[2]="1111";
		mjb.setMachineNameStr("cccccc");
		mjb.setMachineENameStr("11wr");
		mjb.setArgs(args);
		MachineJsonBean mjb1=new MachineJsonBean();
		String[] args1=new String[3];
		args1[0]="1111";
		args1[1]="1112";
		args1[2]="1111";
		mjb1.setMachineNameStr("cccccc");
		mjb1.setMachineENameStr("1111");
		mjb1.setArgs(args);
		machineJsonBeans.add(mjb1);
		machineJsonBeans.add(mjb);
		bjb.setMachineJsonBeans(machineJsonBeans);
		bjbs.add(bjb);
		ejb.setBjbs_(bjbs);
		list.add(ejb);
		System.out.println(EstateJsonBeanUtil.toJson(list));
	}
	public void test2() {
		//1
		List<SearchBean> searchBean_List =new ArrayList<>();
		SearchBean searchBean=new SearchBean();

		List<SearchBuildingReferBean> building_list=new ArrayList<>();
		SearchBuildingReferBean searchBuildingReferBean=new SearchBuildingReferBean();
		List<SearchMachineReferBean> machineReferIds=new ArrayList<>();
		List<SearchButtonReferBean> buttonRefIds=new ArrayList<>();
		SearchButtonReferBean sbrf=new SearchButtonReferBean();
		sbrf.setButtonReferId("11111");
		buttonRefIds.add(sbrf);

		SearchMachineReferBean e11=new SearchMachineReferBean();
		e11.setMachineReferId("11111");
		e11.setButtonRefIds(buttonRefIds);
		List<SearchButtonReferBean> buttonRefIds1=new ArrayList<>();
		SearchButtonReferBean sbrf1=new SearchButtonReferBean();
		sbrf1.setButtonReferId("11111");
		buttonRefIds1.add(sbrf1);
		e11.setButtonRefIds(buttonRefIds1);
		machineReferIds.add(e11);
		SearchMachineReferBean e12=new SearchMachineReferBean();
		List<SearchButtonReferBean> buttonRefIds2=new ArrayList<>();

		e12.setMachineReferId("11111");
		machineReferIds.add(e12);
		searchBuildingReferBean.setMachineReferIds(machineReferIds);
		searchBuildingReferBean.setBuildingReferId("1111");

		building_list.add(searchBuildingReferBean);
		SearchBuildingReferBean e1=new SearchBuildingReferBean();

		e1.setBuildingReferId("1112");
		List<SearchMachineReferBean> machineReferIds1=new ArrayList<>();
		
		SearchMachineReferBean e111=new SearchMachineReferBean();
		e111.setMachineReferId("11111");
		machineReferIds1.add(e111);
		SearchMachineReferBean e121=new SearchMachineReferBean();
		e121.setMachineReferId("11111");
		machineReferIds1.add(e121);
		e1.setMachineReferIds(machineReferIds1);
		e1.setBuildingReferId("1111");
		building_list.add(e1);

		searchBean.setBuildingReferIds(building_list);
		searchBean.setEstateReferId("11111111");
		searchBean.setUserReferId("123456");
		searchBean_List.add(searchBean);

		Gson gson=new GsonBuilder().disableHtmlEscaping().disableInnerClassSerialization().create();
		String JsonStr=gson.toJson(searchBean_List);
		
		System.out.println("JsonStr:"+JsonStr);
		Map<String,String>map=new HashMap<>();
		map.put("pramStr", JsonStr);
		String JsonStr_=map.get("pramStr");
		List<SearchBean>sb_=gson.fromJson(JsonStr_, new TypeToken<List<SearchBean>>() {}.getType());
		System.out.println("sb_:"+sb_);
	}
	public static void main(String[] args) {
		new Test1().test();
		new Test1().test2();
	}
}
