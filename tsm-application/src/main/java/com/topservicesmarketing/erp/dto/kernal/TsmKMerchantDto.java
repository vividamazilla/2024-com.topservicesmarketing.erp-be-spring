package com.topservicesmarketing.erp.dto.kernal;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmKMerchantDto {

    @NotNull
    private Integer id;
    private String reference;
    private String name;
    private Integer salesReferrer;
    private Integer salesFollowUp;
    private Integer profile;
    private Integer merchantGrade;
    private Integer active;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSalesReferrer() {
        return salesReferrer;
    }

    public void setSalesReferrer(Integer salesReferrer) {
        this.salesReferrer = salesReferrer;
    }

    public Integer getSalesFollowUp() {
        return salesFollowUp;
    }

    public void setSalesFollowUp(Integer salesFollowUp) {
        this.salesFollowUp = salesFollowUp;
    }

    public Integer getProfile() {
        return profile;
    }

    public void setProfile(Integer profile) {
        this.profile = profile;
    }

    public Integer getMerchantGrade() {
        return merchantGrade;
    }

    public void setMerchantGrade(Integer merchantGrade) {
        this.merchantGrade = merchantGrade;
    }

    public Integer getActive() {
        return active;
    }

    public void setActive(Integer active) {
        this.active = active;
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