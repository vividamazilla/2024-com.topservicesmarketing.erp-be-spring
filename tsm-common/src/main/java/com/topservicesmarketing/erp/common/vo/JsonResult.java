package com.topservicesmarketing.erp.common.vo;

import java.io.Serializable;

public class JsonResult<T> implements Serializable {  
    /** 
     *  
     */  
    private static final long serialVersionUID = 1L;  
    public static final int SUCCESS = 0;  
    public static final int ERROR = 1;  
    public static final int FAIL = 2;  
    public static final String MESSAGE = "成功";  
      
      
    private int state;  
    private String message;  
    private T data;  
      
    //构造方法  
    public JsonResult() {  
        state = SUCCESS;  
        message = MESSAGE;  
    }  
    public JsonResult (T data){  
        state = SUCCESS;  
        this.data = data;  
    } 
    public JsonResult (int state,String  message){  
        this.state = state;  
        this.message = message;  
    }  
  
    public JsonResult (Throwable e){  
        state = ERROR;  
        this.message = e.getMessage();  
    }  
    //get AND set 方法  
    public int getState() {  
        return state;  
    }  
    public void setState(int state) {  
        this.state = state;  
    }  
    public String getMessage() {  
        return message;  
    }  
    public void setMessage(String message) {  
        this.message = message;  
    }  
    public T getData() {  
        return data;  
    }  
    public void setData(T data) {  
        this.data = data;  
    }  
    @Override  
    public String toString() {  
        return "JsonResult [state=" + state + ", message=" + message + ", data=" + data + "]";  
    }
	public JsonResult(int state, String message, T data) {
		super();
		this.state = state;
		this.message = message;
		this.data = data;
	}  
      
      
      

}
