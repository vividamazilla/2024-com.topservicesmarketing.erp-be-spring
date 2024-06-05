package com.topservicesmarketing.erp.dto.miscellaneous;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmLL10nDto {

    @NotNull
    private Integer id;
    private String reference;
    private String randition;
    private String enUS;
    private String zhHK;
    private String zhTW;
    private String zhHans;
    private Long made;
    private Long revised;
    private Long purged;
    
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getRandition() {
        return randition;
    }

    public void setRandition(String randition) {
        this.randition = randition;
    }

    public String getEnUS() {
        return enUS;
    }

    public void setEnUS(String enUS) {
        this.enUS = enUS;
    }

    public String getZhHK() {
        return zhHK;
    }

    public void setZhHK(String zhHK) {
        this.zhHK = zhHK;
    }

    public String getZhTW() {
        return zhTW;
    }

    public void setZhTW(String zhTW) {
        this.zhTW = zhTW;
    }

    public String getZhHans() {
        return zhHans;
    }

    public void setZhHans(String zhHans) {
        this.zhHans = zhHans;
    }

    public Long getMade() {
        return made;
    }

    public void setMade(Long made) {
        this.made = made;
    }

    public Long getRevised() {
        return revised;
    }

    public void setRevised(Long revised) {
        this.revised = revised;
    }

    public Long getPurged() {
        return purged;
    }

    public void setPurged(Long purged) {
        this.purged = purged;
    }
}