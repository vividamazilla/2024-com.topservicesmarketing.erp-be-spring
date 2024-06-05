package com.topservicesmarketing.erp.exception;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmException extends RuntimeException {

    private static final long serialVersionUID = -7440479244526424143L;
    private TsmErrors error;
    private Integer code;
    private List<Object> dto;
    private List<String> hints;

    public TsmException(TsmErrors error) {
        super(error.name());
        this.error = error;
        this.code = error.getCode();
    }

    public TsmErrors getError() {
        return error;
    }

    public void setError(TsmErrors error) {
        this.error = error;
    }

    public Integer getCode() {
        return code;
    }

    public TsmException setCode(Integer code) {
        this.code = code;
        return this;
    }

    public List<Object> getDto() {
        return dto;
    }

    public TsmException setDto(Object dto) {
        if (this.dto == null) {
            this.dto = new ArrayList<Object>();
        }
        this.dto.add(dto);
        return this;
    }

    public List<String> getHints() {
        return hints;
    }

    public TsmException setHint(String hint) {
        if (this.hints == null) {
            this.hints = new ArrayList<String>();
        }
        this.hints.add(hint);
        return this;
    }
}
