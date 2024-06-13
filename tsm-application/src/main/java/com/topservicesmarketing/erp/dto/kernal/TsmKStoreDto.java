package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.dto.miscellaneous.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:11.
 */
public class TsmKStoreDto {

    @NotNull
    private Integer id;
    private String reference;
    private String name;
    private String information;
    private String addressLine;
    private String tel;
    private TsmLRegionDto region;
    private TsmKMerchantDto merchant;
    private TsmKUserDto salesFollowUp;
    private BigDecimal geoLatitude;
    private BigDecimal geoLongitude;
    private TsmKStoreEntity.GeoSystem geoSystem;
    private Integer geoPin;
    private TsmLStoreGradeDto storeGrade;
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

    public String getInformation() {
        return information;
    }

    public void setInformation(String information) {
        this.information = information;
    }

    public String getAddressLine() {
        return addressLine;
    }

    public void setAddressLine(String addressLine) {
        this.addressLine = addressLine;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public TsmLRegionDto getRegion() {
        return region;
    }

    public void setRegion(TsmLRegionDto region) {
        this.region = region;
    }

    public TsmKMerchantDto getMerchant() {
        return merchant;
    }

    public void setMerchant(TsmKMerchantDto merchant) {
        this.merchant = merchant;
    }

    public TsmKUserDto getSalesFollowUp() {
        return salesFollowUp;
    }

    public void setSalesFollowUp(TsmKUserDto salesFollowUp) {
        this.salesFollowUp = salesFollowUp;
    }

    public BigDecimal getGeoLatitude() {
        return geoLatitude;
    }

    public void setGeoLatitude(BigDecimal geoLatitude) {
        this.geoLatitude = geoLatitude;
    }

    public BigDecimal getGeoLongitude() {
        return geoLongitude;
    }

    public void setGeoLongitude(BigDecimal geoLongitude) {
        this.geoLongitude = geoLongitude;
    }

    public TsmKStoreEntity.GeoSystem getGeoSystem() {
        return geoSystem;
    }

    public void setGeoSystem(TsmKStoreEntity.GeoSystem geoSystem) {
        this.geoSystem = geoSystem;
    }

    public Integer getGeoPin() {
        return geoPin;
    }

    public void setGeoPin(Integer geoPin) {
        this.geoPin = geoPin;
    }

    public TsmLStoreGradeDto getStoreGrade() {
        return storeGrade;
    }

    public void setStoreGrade(TsmLStoreGradeDto storeGrade) {
        this.storeGrade = storeGrade;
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