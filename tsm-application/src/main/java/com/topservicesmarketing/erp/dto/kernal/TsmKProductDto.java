package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductTypeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmKProductDto {

    @NotNull
    private Integer id;
    private String reference;
    private String name;
    private String information;
    private String photo;
    private TsmLProductTypeDto productType;
    private TsmKClientDto client;
    private TsmKClientDto clientAgent;
    private String barCode;
    private String sku;
    private BigDecimal price;
    private BigDecimal weight;
    private TsmKProductEntity.WeightClass weightClass;
    private BigDecimal volumn;
    private TsmKProductEntity.VolumnClass volumnClass;
    private Integer stockQuantity;
    private TsmKProductEntity.StockStatus stockStatus;
    private Integer analyticsClick;
    private Integer analyticsDetails;
    private Integer analyticsPurchaseAdd;
    private Integer analyticsPurchaseRemove;
    private Integer readonly;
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

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public TsmLProductTypeDto getProductType() {
        return productType;
    }

    public void setProductType(TsmLProductTypeDto productType) {
        this.productType = productType;
    }

    public TsmKClientDto getClient() {
        return client;
    }

    public void setClient(TsmKClientDto client) {
        this.client = client;
    }

    public TsmKClientDto getClientAgent() {
        return clientAgent;
    }

    public void setClientAgent(TsmKClientDto clientAgent) {
        this.clientAgent = clientAgent;
    }

    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public TsmKProductEntity.WeightClass getWeightClass() {
        return weightClass;
    }

    public void setWeightClass(TsmKProductEntity.WeightClass weightClass) {
        this.weightClass = weightClass;
    }

    public BigDecimal getVolumn() {
        return volumn;
    }

    public void setVolumn(BigDecimal volumn) {
        this.volumn = volumn;
    }

    public TsmKProductEntity.VolumnClass getVolumnClass() {
        return volumnClass;
    }

    public void setVolumnClass(TsmKProductEntity.VolumnClass volumnClass) {
        this.volumnClass = volumnClass;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public TsmKProductEntity.StockStatus getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(TsmKProductEntity.StockStatus stockStatus) {
        this.stockStatus = stockStatus;
    }

    public Integer getAnalyticsClick() {
        return analyticsClick;
    }

    public void setAnalyticsClick(Integer analyticsClick) {
        this.analyticsClick = analyticsClick;
    }

    public Integer getAnalyticsDetails() {
        return analyticsDetails;
    }

    public void setAnalyticsDetails(Integer analyticsDetails) {
        this.analyticsDetails = analyticsDetails;
    }

    public Integer getAnalyticsPurchaseAdd() {
        return analyticsPurchaseAdd;
    }

    public void setAnalyticsPurchaseAdd(Integer analyticsPurchaseAdd) {
        this.analyticsPurchaseAdd = analyticsPurchaseAdd;
    }

    public Integer getAnalyticsPurchaseRemove() {
        return analyticsPurchaseRemove;
    }

    public void setAnalyticsPurchaseRemove(Integer analyticsPurchaseRemove) {
        this.analyticsPurchaseRemove = analyticsPurchaseRemove;
    }

    public Integer getReadonly() {
        return readonly;
    }

    public void setReadonly(Integer readonly) {
        this.readonly = readonly;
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