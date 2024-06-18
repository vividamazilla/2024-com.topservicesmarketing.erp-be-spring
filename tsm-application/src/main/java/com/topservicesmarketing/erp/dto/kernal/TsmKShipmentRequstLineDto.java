package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLDeliverStatusDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductTypeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKShipmentRequstLineEntity;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:11.
 */
public class TsmKShipmentRequstLineDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmKShipmentRequestDto shipmentRequest;
    private TsmKProductDto product;
    private String name;
    private String information;
    private String photo;
    private TsmLProductTypeDto productType;
    private String sku;
    private BigDecimal weight;
    private TsmKShipmentRequstLineEntity.WeightClass weightClass;
    private BigDecimal volumn;
    private TsmKShipmentRequstLineEntity.VolumnClass volumnClass;
    private BigDecimal price;
    private Integer quantity;
    private Long delvierEstimated;
    private TsmLDeliverStatusDto deliverStatus;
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

    public TsmKShipmentRequestDto getShipmentRequest() {
      return shipmentRequest;
    }

    public void setShipmentRequest(TsmKShipmentRequestDto shipmentRequest) {
      this.shipmentRequest = shipmentRequest;
    }

    public TsmKProductDto getProduct() {
      return product;
    }

    public void setProduct(TsmKProductDto product) {
      this.product = product;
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

    public TsmKShipmentRequstLineEntity.WeightClass getWeightClass() {
      return weightClass;
    }

    public void setWeightClass(TsmKShipmentRequstLineEntity.WeightClass weightClass) {
      this.weightClass = weightClass;
    }

    public BigDecimal getVolumn() {
      return volumn;
    }

    public void setVolumn(BigDecimal volumn) {
      this.volumn = volumn;
    }

    public TsmKShipmentRequstLineEntity.VolumnClass getVolumnClass() {
      return volumnClass;
    }

    public void setVolumnClass(TsmKShipmentRequstLineEntity.VolumnClass volumnClass) {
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

    public Long getDelvierEstimated() {
      return delvierEstimated;
    }

    public void setDelvierEstimated(Long delvierEstimated) {
      this.delvierEstimated = delvierEstimated;
    }

    public TsmLDeliverStatusDto getDeliverStatus() {
      return deliverStatus;
    }

    public void setDeliverStatus(TsmLDeliverStatusDto deliverStatus) {
      this.deliverStatus = deliverStatus;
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