package com.topservicesmarketing.erp.jpa.entity.kernal;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductTypeEntity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kProduct")
public class TsmKProductEntity {

    public enum WeightClass {
         kg , g , lb , oz ;
    }

    public enum VolumnClass {
         mL , L ;
    }

    public enum StockStatus {
         F2_3D , IN_STOCK , OUT_OF_STOCK , PRE_ORDER ;
    }

    private Integer id;
    private String reference;
    private String name;
    private String information;
    private String photo;
    private TsmLProductTypeEntity productType;
    private TsmKClientEntity client;
    private TsmKClientEntity clientAgent;
    private String barCode;
    private String sku;
    private BigDecimal price;
    private BigDecimal weight;
    private WeightClass weightClass;
    private BigDecimal volumn;
    private VolumnClass volumnClass;
    private Integer stockQuantity;
    private StockStatus stockStatus;
    private Integer analyticsClick;
    private Integer analyticsDetails;
    private Integer analyticsPurchaseAdd;
    private Integer analyticsPurchaseRemove;
    private Integer readonly;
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
    @Column(name = "information")
    public String getInformation() {
        return information;
    }

    public void setInformation(String information) {
        this.information = information;
    }

    @Basic
    @Column(name = "photo")
    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    @OneToOne
    @JoinColumn(name = "product_type")
    public TsmLProductTypeEntity getProductType() {
        return productType;
    }

    public void setProductType(TsmLProductTypeEntity productType) {
        this.productType = productType;
    }

    @OneToOne
    @JoinColumn(name = "client")
    public TsmKClientEntity getClient() {
        return client;
    }

    public void setClient(TsmKClientEntity client) {
        this.client = client;
    }

    @OneToOne
    @JoinColumn(name = "client_agent")
    public TsmKClientEntity getClientAgent() {
        return clientAgent;
    }

    public void setClientAgent(TsmKClientEntity clientAgent) {
        this.clientAgent = clientAgent;
    }

    @Basic
    @Column(name = "bar_code")
    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
    }

    @Basic
    @Column(name = "sku")
    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    @Basic
    @Column(name = "price")
    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Basic
    @Column(name = "weight")
    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "weight_class", columnDefinition = "enum('kg','g','lb','oz')")
    public WeightClass getWeightClass() {
        return weightClass;
    }

    public void setWeightClass(WeightClass weightClass) {
        this.weightClass = weightClass;
    }

    @Basic
    @Column(name = "volumn")
    public BigDecimal getVolumn() {
        return volumn;
    }

    public void setVolumn(BigDecimal volumn) {
        this.volumn = volumn;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "volumn_class", columnDefinition = "enum('mL','L')")
    public VolumnClass getVolumnClass() {
        return volumnClass;
    }

    public void setVolumnClass(VolumnClass volumnClass) {
        this.volumnClass = volumnClass;
    }

    @Basic
    @Column(name = "stock_quantity")
    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "stock_status", columnDefinition = "enum('F2_3D','IN_STOCK','OUT_OF_STOCK','PRE_ORDER')")
    public StockStatus getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(StockStatus stockStatus) {
        this.stockStatus = stockStatus;
    }

    @Basic
    @Column(name = "analytics_click")
    public Integer getAnalyticsClick() {
        return analyticsClick;
    }

    public void setAnalyticsClick(Integer analyticsClick) {
        this.analyticsClick = analyticsClick;
    }

    @Basic
    @Column(name = "analytics_details")
    public Integer getAnalyticsDetails() {
        return analyticsDetails;
    }

    public void setAnalyticsDetails(Integer analyticsDetails) {
        this.analyticsDetails = analyticsDetails;
    }

    @Basic
    @Column(name = "analytics_purchase_add")
    public Integer getAnalyticsPurchaseAdd() {
        return analyticsPurchaseAdd;
    }

    public void setAnalyticsPurchaseAdd(Integer analyticsPurchaseAdd) {
        this.analyticsPurchaseAdd = analyticsPurchaseAdd;
    }

    @Basic
    @Column(name = "analytics_purchase_remove")
    public Integer getAnalyticsPurchaseRemove() {
        return analyticsPurchaseRemove;
    }

    public void setAnalyticsPurchaseRemove(Integer analyticsPurchaseRemove) {
        this.analyticsPurchaseRemove = analyticsPurchaseRemove;
    }

    @Basic
    @Column(name = "readonly")
    public Integer getReadonly() {
        return readonly;
    }

    public void setReadonly(Integer readonly) {
        this.readonly = readonly;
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
        TsmKProductEntity that = (TsmKProductEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(name, that.name) &&
                Objects.equals(information, that.information) &&
                Objects.equals(photo, that.photo) &&
                Objects.equals(productType, that.productType) &&
                Objects.equals(client, that.client) &&
                Objects.equals(clientAgent, that.clientAgent) &&
                Objects.equals(barCode, that.barCode) &&
                Objects.equals(sku, that.sku) &&
                Objects.equals(price, that.price) &&
                Objects.equals(weight, that.weight) &&
                weightClass == that.weightClass &&
                Objects.equals(volumn, that.volumn) &&
                volumnClass == that.volumnClass &&
                Objects.equals(stockQuantity, that.stockQuantity) &&
                stockStatus == that.stockStatus &&
                Objects.equals(analyticsClick, that.analyticsClick) &&
                Objects.equals(analyticsDetails, that.analyticsDetails) &&
                Objects.equals(analyticsPurchaseAdd, that.analyticsPurchaseAdd) &&
                Objects.equals(analyticsPurchaseRemove, that.analyticsPurchaseRemove) &&
                Objects.equals(readonly, that.readonly) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
}

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, name, information, photo, productType, client, clientAgent, barCode, sku, price, weight, weightClass, volumn, volumnClass, stockQuantity, stockStatus, analyticsClick, analyticsDetails, analyticsPurchaseAdd, analyticsPurchaseRemove, readonly, active, made, revised, purged);
    }
}