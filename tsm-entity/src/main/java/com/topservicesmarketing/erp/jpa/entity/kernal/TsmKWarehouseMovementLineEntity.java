package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 19/06/2024 19:19:59.
 */
@Entity
@Table(name = "tsm_kWarehouseMovementLine")
public class TsmKWarehouseMovementLineEntity {

    private Integer id;
    private String reference;
    private TsmKWarehouseMovementEntity movement;
    private Integer product;
    private String product_Name;
    private Integer quantityIn;
    private Integer quantityOut;
    private Integer quantity;
    private TsmKWarehouseLocatorEntity locator;
    private String locatorName;
    private TsmKWarehouseLocatorEntity locatorTo;
    private String locatorToName;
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
    @JoinColumn(name = "movement")
    public TsmKWarehouseMovementEntity getMovement() {
        return movement;
    }

    public void setMovement(TsmKWarehouseMovementEntity movement) {
        this.movement = movement;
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
    @Column(name = "product_name")
    public String getProduct_Name() {
        return product_Name;
    }

    public void setProduct_Name(String productName) {
        this.product_Name = productName;
    }

    @Basic
    @Column(name = "quantity_in")
    public Integer getQuantityIn() {
        return quantityIn;
    }

    public void setQuantityIn(Integer quantityIn) {
        this.quantityIn = quantityIn;
    }

    @Basic
    @Column(name = "quantity_out")
    public Integer getQuantityOut() {
        return quantityOut;
    }

    public void setQuantityOut(Integer quantityOut) {
        this.quantityOut = quantityOut;
    }

    @Basic
    @Column(name = "quantity")
    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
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
    @Column(name = "locator_name")
    public String getLocatorName() {
        return locatorName;
    }

    public void setLocatorName(String locatorName) {
        this.locatorName = locatorName;
    }

    @OneToOne
    @JoinColumn(name = "locator_to")
    public TsmKWarehouseLocatorEntity getLocatorTo() {
        return locatorTo;
    }

    public void setLocatorTo(TsmKWarehouseLocatorEntity locatorTo) {
        this.locatorTo = locatorTo;
    }

    @Basic
    @Column(name = "locator_to_name")
    public String getLocatorToName() {
        return locatorToName;
    }

    public void setLocatorToName(String locatorToName) {
        this.locatorToName = locatorToName;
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
        TsmKWarehouseMovementLineEntity that = (TsmKWarehouseMovementLineEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(movement, that.movement) &&
                Objects.equals(product, that.product) &&
                Objects.equals(product_Name, that.product_Name) &&
                Objects.equals(quantityIn, that.quantityIn) &&
                Objects.equals(quantityOut, that.quantityOut) &&
                Objects.equals(quantity, that.quantity) &&
                Objects.equals(locator, that.locator) &&
                Objects.equals(locatorName, that.locatorName) &&
                Objects.equals(locatorTo, that.locatorTo) &&
                Objects.equals(locatorToName, that.locatorToName) &&
                Objects.equals(altText, that.altText) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, movement, product, product_Name, quantityIn, quantityOut, quantity, locator, locatorName, locatorTo, locatorToName, altText, active, made, revised, purged);
    }
}