package com.topservicesmarketing.erp.dto.kernal;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmKCampaignDto {

    @NotNull
    private Integer id;
    private String reference;
    private String name;
    private Integer productVendor;
    private Integer product;
    private Date activeFrom;
    private Date activeTil;
    private Integer merchant;
    private Integer merchantStoreGrade;
    private Integer targetStores;
    private Integer targetSalesVol;
    private BigDecimal targetSalesValue;
    private Integer targetRegion;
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

    public Integer getProductVendor() {
        return productVendor;
    }

    public void setProductVendor(Integer productVendor) {
        this.productVendor = productVendor;
    }

    public Integer getProduct() {
        return product;
    }

    public void setProduct(Integer product) {
        this.product = product;
    }

    public Date getActiveFrom() {
        return activeFrom;
    }

    public void setActiveFrom(Date activeFrom) {
        this.activeFrom = activeFrom;
    }

    public Date getActiveTil() {
        return activeTil;
    }

    public void setActiveTil(Date activeTil) {
        this.activeTil = activeTil;
    }

    public Integer getMerchant() {
        return merchant;
    }

    public void setMerchant(Integer merchant) {
        this.merchant = merchant;
    }

    public Integer getMerchantStoreGrade() {
        return merchantStoreGrade;
    }

    public void setMerchantStoreGrade(Integer merchantStoreGrade) {
        this.merchantStoreGrade = merchantStoreGrade;
    }

    public Integer getTargetStores() {
        return targetStores;
    }

    public void setTargetStores(Integer targetStores) {
        this.targetStores = targetStores;
    }

    public Integer getTargetSalesVol() {
        return targetSalesVol;
    }

    public void setTargetSalesVol(Integer targetSalesVol) {
        this.targetSalesVol = targetSalesVol;
    }

    public BigDecimal getTargetSalesValue() {
        return targetSalesValue;
    }

    public void setTargetSalesValue(BigDecimal targetSalesValue) {
        this.targetSalesValue = targetSalesValue;
    }

    public Integer getTargetRegion() {
        return targetRegion;
    }

    public void setTargetRegion(Integer targetRegion) {
        this.targetRegion = targetRegion;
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