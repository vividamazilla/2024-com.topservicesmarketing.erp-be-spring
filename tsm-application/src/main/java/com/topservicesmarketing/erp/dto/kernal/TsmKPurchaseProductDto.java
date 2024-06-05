package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKPurchaseProductEntity;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmKPurchaseProductDto {

    @NotNull
    private Integer id;
    private String reference;
    private Integer purchase;
    private String name;
    private String information;
    private String photo;
    private Integer productType;
    private String sku;
    private BigDecimal weight;
    private TsmKPurchaseProductEntity.WeightClass weightClass;
    private BigDecimal volumn;
    private TsmKPurchaseProductEntity.VolumnClass volumnClass;
    private BigDecimal price;
    private Integer quantity;
    private Integer merchant;
    private Integer deliverToStore;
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

    public Integer getPurchase() {
        return purchase;
    }

    public void setPurchase(Integer purchase) {
        this.purchase = purchase;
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

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Integer getProductType() {
        return productType;
    }

    public void setProductType(Integer productType) {
        this.productType = productType;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public TsmKPurchaseProductEntity.WeightClass getWeightClass() {
        return weightClass;
    }

    public void setWeightClass(TsmKPurchaseProductEntity.WeightClass weightClass) {
        this.weightClass = weightClass;
    }

    public BigDecimal getVolumn() {
        return volumn;
    }

    public void setVolumn(BigDecimal volumn) {
        this.volumn = volumn;
    }

    public TsmKPurchaseProductEntity.VolumnClass getVolumnClass() {
        return volumnClass;
    }

    public void setVolumnClass(TsmKPurchaseProductEntity.VolumnClass volumnClass) {
        this.volumnClass = volumnClass;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getMerchant() {
        return merchant;
    }

    public void setMerchant(Integer merchant) {
        this.merchant = merchant;
    }

    public Integer getDeliverToStore() {
        return deliverToStore;
    }

    public void setDeliverToStore(Integer deliverToStore) {
        this.deliverToStore = deliverToStore;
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