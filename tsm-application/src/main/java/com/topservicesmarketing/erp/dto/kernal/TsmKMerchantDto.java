package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLMerchantGradeDto;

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
    private TsmKUserDto salesReferrer;
    private TsmKUserDto salesFollowUp;
    private TsmKUserDto profile;
    private TsmLMerchantGradeDto merchantGrade;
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

    public TsmKUserDto getSalesReferrer() {
        return salesReferrer;
    }

    public void setSalesReferrer(TsmKUserDto salesReferrer) {
        this.salesReferrer = salesReferrer;
    }

    public TsmKUserDto getSalesFollowUp() {
        return salesFollowUp;
    }

    public void setSalesFollowUp(TsmKUserDto salesFollowUp) {
        this.salesFollowUp = salesFollowUp;
    }

    public TsmKUserDto getProfile() {
        return profile;
    }

    public void setProfile(TsmKUserDto profile) {
        this.profile = profile;
    }

    public TsmLMerchantGradeDto getMerchantGrade() {
        return merchantGrade;
    }

    public void setMerchantGrade(TsmLMerchantGradeDto merchantGrade) {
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