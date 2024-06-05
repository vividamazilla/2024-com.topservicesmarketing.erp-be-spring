package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kPurchaseProduct")
public class TsmKPurchaseProductEntity {

    public enum WeightClass {
         kg , g , lb , oz ;
    }

    public enum VolumnClass {
         mL , L ;
    }

    private Integer id;
    private String reference;
    private Integer purchase;
    private String name;
    private String information;
    private String photo;
    private Integer productType;
    private String sku;
    private BigDecimal weight;
    private WeightClass weightClass;
    private BigDecimal volumn;
    private VolumnClass volumnClass;
    private BigDecimal price;
    private Integer quantity;
    private Integer merchant;
    private Integer deliverToStore;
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
    @Column(name = "purchase")
    public Integer getPurchase() {
        return purchase;
    }

    public void setPurchase(Integer purchase) {
        this.purchase = purchase;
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

    @Basic
    @Column(name = "product_type")
    public Integer getProductType() {
        return productType;
    }

    public void setProductType(Integer productType) {
        this.productType = productType;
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
    @Column(name = "price")
    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Basic
    @Column(name = "quantity")
    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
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
    @Column(name = "deliver_to_store")
    public Integer getDeliverToStore() {
        return deliverToStore;
    }

    public void setDeliverToStore(Integer deliverToStore) {
        this.deliverToStore = deliverToStore;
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
        TsmKPurchaseProductEntity that = (TsmKPurchaseProductEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(purchase, that.purchase) &&
                Objects.equals(name, that.name) &&
                Objects.equals(information, that.information) &&
                Objects.equals(photo, that.photo) &&
                Objects.equals(productType, that.productType) &&
                Objects.equals(sku, that.sku) &&
                Objects.equals(weight, that.weight) &&
                weightClass == that.weightClass &&
                Objects.equals(volumn, that.volumn) &&
                volumnClass == that.volumnClass &&
                Objects.equals(price, that.price) &&
                Objects.equals(quantity, that.quantity) &&
                Objects.equals(merchant, that.merchant) &&
                Objects.equals(deliverToStore, that.deliverToStore) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, purchase, name, information, photo, productType, sku, weight, weightClass, volumn, volumnClass, price, quantity, merchant, deliverToStore, made, revised, purged);
    }
}