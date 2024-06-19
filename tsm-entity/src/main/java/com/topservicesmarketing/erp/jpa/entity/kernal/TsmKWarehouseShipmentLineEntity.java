package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 19/06/2024 19:19:59.
 */
@Entity
@Table(name = "tsm_kWarehouseShipmentLine")
public class TsmKWarehouseShipmentLineEntity {

    private Integer id;
    private String reference;
    private TsmKWarehouseShipmentEntity shipment;
    private TsmKProductEntity product;
    private String product_Name;
    private TsmKWarehouseLocatorEntity locator;
    private Integer quantityExcepted;
    private Integer quantityScanned;
    private Integer lineNumber;
    private Integer salesOrderLine;
    private String altText;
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

    @OneToOne
    @JoinColumn(name = "shipment")
    public TsmKWarehouseShipmentEntity getShipment() {
        return shipment;
    }

    public void setShipment(TsmKWarehouseShipmentEntity shipment) {
        this.shipment = shipment;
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
    @Column(name = "product_name")
    public String getProduct_Name() {
        return product_Name;
    }

    public void setProduct_Name(String productName) {
        this.product_Name = productName;
    }

    @OneToOne
    @JoinColumn(name = "locator")
    public TsmKWarehouseLocatorEntity getLocator() {
        return locator;
    }

    public void setLocator(TsmKWarehouseLocatorEntity locator) {
        this.locator = locator;
    }

    @Basic
    @Column(name = "quantity_excepted")
    public Integer getQuantityExcepted() {
        return quantityExcepted;
    }

    public void setQuantityExcepted(Integer quantityExcepted) {
        this.quantityExcepted = quantityExcepted;
    }

    @Basic
    @Column(name = "quantity_scanned")
    public Integer getQuantityScanned() {
        return quantityScanned;
    }

    public void setQuantityScanned(Integer quantityScanned) {
        this.quantityScanned = quantityScanned;
    }

    @Basic
    @Column(name = "line_number")
    public Integer getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(Integer lineNumber) {
        this.lineNumber = lineNumber;
    }

    @Basic
    @Column(name = "sales_order_line")
    public Integer getSalesOrderLine() {
        return salesOrderLine;
    }

    public void setSalesOrderLine(Integer salesOrderLine) {
        this.salesOrderLine = salesOrderLine;
    }

    @Basic
    @Column(name = "alt_text")
    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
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
        TsmKWarehouseShipmentLineEntity that = (TsmKWarehouseShipmentLineEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(shipment, that.shipment) &&
                Objects.equals(product, that.product) &&
                Objects.equals(product_Name, that.product_Name) &&
                Objects.equals(locator, that.locator) &&
                Objects.equals(quantityExcepted, that.quantityExcepted) &&
                Objects.equals(quantityScanned, that.quantityScanned) &&
                Objects.equals(lineNumber, that.lineNumber) &&
                Objects.equals(salesOrderLine, that.salesOrderLine) &&
                Objects.equals(altText, that.altText) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, shipment, product, product_Name, locator, quantityExcepted, quantityScanned, lineNumber, salesOrderLine, altText, active, made, revised, purged);
    }
}