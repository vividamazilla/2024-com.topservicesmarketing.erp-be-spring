package com.topservicesmarketing.erp.common.vo.SearchBean;

import java.io.Serializable;

public class SearchButtonReferBean implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	String ButtonReferId;


	public SearchButtonReferBean(String buttonReferId) {
		ButtonReferId = buttonReferId;
	}

	public SearchButtonReferBean() {
		super();
		// TODO Auto-generated constructor stub
	}


	public String getButtonReferId() {
		return ButtonReferId;
	}

	public void setButtonReferId(String buttonReferId) {
		ButtonReferId = buttonReferId;
	}

	@Override
	public String toString() {
		return "SearchButtonReferBean{" +
				"ButtonReferId='" + ButtonReferId + '\'' +
				'}';
	}
}
