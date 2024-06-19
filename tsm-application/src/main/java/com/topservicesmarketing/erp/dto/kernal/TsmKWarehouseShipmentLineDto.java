package com.topservicesmarketing.erp.dto.kernal;

import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 19/06/2024 19:19:32.
 */
public class TsmKWarehouseShipmentLineDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmKWarehouseShipmentDto shipment;
    private TsmKProductDto product;
    private String product_Name;
    private TsmKWarehouseLocatorDto locator;
    private Integer quantityExcepted;
    private Integer quantityScanned;
    private Integer lineNumber;
    private Integer salesOrderLine;
    private String altText;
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

    public TsmKWarehouseShipmentDto getShipment() {
        return shipment;
    }

    public void setShipment(TsmKWarehouseShipmentDto shipment) {
        this.shipment = shipment;
    }

    public TsmKProductDto getProduct() {
        return product;
    }

    public void setProduct(TsmKProductDto product) {
        this.product = product;
    }

    public String getProduct_Name() {
        return product_Name;
    }

    public void setProduct_Name(String product_Name) {
        this.product_Name = product_Name;
    }

    public TsmKWarehouseLocatorDto getLocator() {
        return locator;
    }

    public void setLocator(TsmKWarehouseLocatorDto locator) {
        this.locator = locator;
    }

    public Integer getQuantityExcepted() {
        return quantityExcepted;
    }

    public void setQuantityExcepted(Integer quantityExcepted) {
        this.quantityExcepted = quantityExcepted;
    }

    public Integer getQuantityScanned() {
        return quantityScanned;
    }

    public void setQuantityScanned(Integer quantityScanned) {
        this.quantityScanned = quantityScanned;
    }

    public Integer getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(Integer lineNumber) {
        this.lineNumber = lineNumber;
    }

    public Integer getSalesOrderLine() {
        return salesOrderLine;
    }

    public void setSalesOrderLine(Integer salesOrderLine) {
        this.salesOrderLine = salesOrderLine;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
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