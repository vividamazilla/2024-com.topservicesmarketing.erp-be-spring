package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantStoreEntity;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmKMerchantStoreDto {

    @NotNull
    private Integer id;
    private String reference;
    private String name;
    private String information;
    private String addressLine;
    private String tel;
    private Integer region;
    private Integer merchant;
    private Integer salesFollowUp;
    private BigDecimal geoLatitude;
    private BigDecimal geoLongitude;
    private TsmKMerchantStoreEntity.GeoSystem geoSystem;
    private Integer geoPin;
    private Integer merchantStoreGrade;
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

    public Integer getRegion() {
        return region;
    }

    public void setRegion(Integer region) {
        this.region = region;
    }

    public Integer getMerchant() {
        return merchant;
    }

    public void setMerchant(Integer merchant) {
        this.merchant = merchant;
    }

    public Integer getSalesFollowUp() {
        return salesFollowUp;
    }

    public void setSalesFollowUp(Integer salesFollowUp) {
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

    public TsmKMerchantStoreEntity.GeoSystem getGeoSystem() {
        return geoSystem;
    }

    public void setGeoSystem(TsmKMerchantStoreEntity.GeoSystem geoSystem) {
        this.geoSystem = geoSystem;
    }

    public Integer getGeoPin() {
        return geoPin;
    }

    public void setGeoPin(Integer geoPin) {
        this.geoPin = geoPin;
    }

    public Integer getMerchantStoreGrade() {
        return merchantStoreGrade;
    }

    public void setMerchantStoreGrade(Integer merchantStoreGrade) {
        this.merchantStoreGrade = merchantStoreGrade;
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