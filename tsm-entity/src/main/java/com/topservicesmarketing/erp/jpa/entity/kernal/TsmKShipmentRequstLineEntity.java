package com.topservicesmarketing.erp.jpa.entity.kernal;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLDeliverStatusEntity;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductTypeEntity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Objects;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:26.
 */
@Entity
@Table(name = "tsm_kShipmentRequstLine")
public class TsmKShipmentRequstLineEntity {

    public enum WeightClass {
       kg , g , lb , oz ;
    }

    public enum VolumnClass {
       mL , L ;
    }

    private Integer id;
    private String reference;
    private TsmKShipmentRequestEntity shipmentRequest;
    private TsmKProductEntity product;
    private String name;
    private String information;
    private String photo;
    private TsmLProductTypeEntity productType;
    private String sku;
    private BigDecimal weight;
    private WeightClass weightClass;
    private BigDecimal volumn;
    private VolumnClass volumnClass;
    private BigDecimal price;
    private Integer quantity;
    private Timestamp delvierEstimated;
    private TsmLDeliverStatusEntity deliverStatus;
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

    @OneToOne
    @JoinColumn(name = "shipment_request")
    public TsmKShipmentRequestEntity getShipmentRequest() {
      return shipmentRequest;
    }

    public void setShipmentRequest(TsmKShipmentRequestEntity shipmentRequest) {
      this.shipmentRequest = shipmentRequest;
    }

    @OneToOne
    @JoinColumn(name = "product")
    public TsmKProductEntity getProduct() {
      return product;
    }

    public void setProduct(TsmKProductEntity product) {
      this.product = product;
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
    @Column(name = "delvier_estimated")
    public Timestamp getDelvierEstimated() {
      return delvierEstimated;
    }

    public void setDelvierEstimated(Timestamp delvierEstimated) {
      this.delvierEstimated = delvierEstimated;
    }

    @OneToOne
    @JoinColumn(name = "deliver_status")
    public TsmLDeliverStatusEntity getDeliverStatus() {
      return deliverStatus;
    }

    public void setDeliverStatus(TsmLDeliverStatusEntity deliverStatus) {
      this.deliverStatus = deliverStatus;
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
      TsmKShipmentRequstLineEntity that = (TsmKShipmentRequstLineEntity) o;
      return
              Objects.equals(id, that.id) &&
              Objects.equals(reference, that.reference) &&
              Objects.equals(shipmentRequest, that.shipmentRequest) &&
              Objects.equals(product, that.product) &&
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
              Objects.equals(delvierEstimated, that.delvierEstimated) &&
              Objects.equals(deliverStatus, that.deliverStatus) &&
              Objects.equals(made, that.made) &&
              Objects.equals(revised, that.revised) &&
              Objects.equals(purged, that.purged) &&
              true;
    }

    @Override
    public int hashCode() {
      return Objects.hash(id, reference, shipmentRequest, product, name, information, photo, productType, sku, weight, weightClass, volumn, volumnClass, price, quantity, delvierEstimated, deliverStatus, made, revised, purged);
    }
}