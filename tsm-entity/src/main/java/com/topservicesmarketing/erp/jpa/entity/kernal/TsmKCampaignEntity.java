package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kCampaign")
public class TsmKCampaignEntity {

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
    private Timestamp made;
    private Timestamp revised;
    private Timestamp purged;
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    @Basic
    @Column(name = "reference")
    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    @Basic
    @Column(name = "name")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Basic
    @Column(name = "product_vendor")
    public Integer getProductVendor() {
        return productVendor;
    }

    public void setProductVendor(Integer productVendor) {
        this.productVendor = productVendor;
    }

    @Basic
    @Column(name = "product")
    public Integer getProduct() {
        return product;
    }

    public void setProduct(Integer product) {
        this.product = product;
    }

    @Basic
    @Column(name = "active_from")
    public Date getActiveFrom() {
        return activeFrom;
    }

    public void setActiveFrom(Date activeFrom) {
        this.activeFrom = activeFrom;
    }

    @Basic
    @Column(name = "active_til")
    public Date getActiveTil() {
        return activeTil;
    }

    public void setActiveTil(Date activeTil) {
        this.activeTil = activeTil;
    }

    @Basic
    @Column(name = "merchant")
    public Integer getMerchant() {
        return merchant;
    }

    public void setMerchant(Integer merchant) {
        this.merchant = merchant;
    }

    @Basic
    @Column(name = "merchant_store_grade")
    public Integer getMerchantStoreGrade() {
        return merchantStoreGrade;
    }

    public void setMerchantStoreGrade(Integer merchantStoreGrade) {
        this.merchantStoreGrade = merchantStoreGrade;
    }

    @Basic
    @Column(name = "target_stores")
    public Integer getTargetStores() {
        return targetStores;
    }

    public void setTargetStores(Integer targetStores) {
        this.targetStores = targetStores;
    }

    @Basic
    @Column(name = "target_sales_vol")
    public Integer getTargetSalesVol() {
        return targetSalesVol;
    }

    public void setTargetSalesVol(Integer targetSalesVol) {
        this.targetSalesVol = targetSalesVol;
    }

    @Basic
    @Column(name = "target_sales_value")
    public BigDecimal getTargetSalesValue() {
        return targetSalesValue;
    }

    public void setTargetSalesValue(BigDecimal targetSalesValue) {
        this.targetSalesValue = targetSalesValue;
    }

    @Basic
    @Column(name = "target_region")
    public Integer getTargetRegion() {
        return targetRegion;
    }

    public void setTargetRegion(Integer targetRegion) {
        this.targetRegion = targetRegion;
    }

    @Basic
    @Column(name = "active")
    public Integer getActive() {
        return active;
    }

    public void setActive(Integer active) {
        this.active = active;
    }

    @Basic
    @Column(name = "made")
    public Timestamp getMade() {
        return made;
    }

    public void setMade(Timestamp made) {
        this.made = made;
    }

    @Basic
    @Column(name = "revised")
    public Timestamp getRevised() {
        return revised;
    }

    public void setRevised(Timestamp revised) {
        this.revised = revised;
    }

    @Basic
    @Column(name = "purged")
    public Timestamp getPurged() {
        return purged;
    }

    public void setPurged(Timestamp purged) {
        this.purged = purged;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TsmKCampaignEntity that = (TsmKCampaignEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(name, that.name) &&
                Objects.equals(productVendor, that.productVendor) &&
                Objects.equals(product, that.product) &&
                Objects.equals(activeFrom, that.activeFrom) &&
                Objects.equals(activeTil, that.activeTil) &&
                Objects.equals(merchant, that.merchant) &&
                Objects.equals(merchantStoreGrade, that.merchantStoreGrade) &&
                Objects.equals(targetStores, that.targetStores) &&
                Objects.equals(targetSalesVol, that.targetSalesVol) &&
                Objects.equals(targetSalesValue, that.targetSalesValue) &&
                Objects.equals(targetRegion, that.targetRegion) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, name, productVendor, product, activeFrom, activeTil, merchant, merchantStoreGrade, targetStores, targetSalesVol, targetSalesValue, targetRegion, active, made, revised, purged);
    }
}