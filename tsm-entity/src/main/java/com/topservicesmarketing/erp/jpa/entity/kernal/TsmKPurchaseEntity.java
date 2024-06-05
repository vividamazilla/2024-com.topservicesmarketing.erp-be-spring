package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kPurchase")
public class TsmKPurchaseEntity {

    private Integer id;
    private String reference;
    private Integer merchant;
    private BigDecimal total;
    private BigDecimal discount;
    private BigDecimal grandTotal;
    private Integer paymentStatus;
    private Integer deliverToStore;
    private Timestamp delvierEstimated;
    private Integer deliverStatus;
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
    @Column(name = "merchant")
    public Integer getMerchant() {
        return merchant;
    }

    public void setMerchant(Integer merchant) {
        this.merchant = merchant;
    }

    @Basic
    @Column(name = "total")
    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    @Basic
    @Column(name = "discount")
    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    @Basic
    @Column(name = "grand_total")
    public BigDecimal getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(BigDecimal grandTotal) {
        this.grandTotal = grandTotal;
    }

    @Basic
    @Column(name = "payment_status")
    public Integer getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(Integer paymentStatus) {
        this.paymentStatus = paymentStatus;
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
    @Column(name = "delvier_estimated")
    public Timestamp getDelvierEstimated() {
        return delvierEstimated;
    }

    public void setDelvierEstimated(Timestamp delvierEstimated) {
        this.delvierEstimated = delvierEstimated;
    }

    @Basic
    @Column(name = "deliver_status")
    public Integer getDeliverStatus() {
        return deliverStatus;
    }

    public void setDeliverStatus(Integer deliverStatus) {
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
        TsmKPurchaseEntity that = (TsmKPurchaseEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(merchant, that.merchant) &&
                Objects.equals(total, that.total) &&
                Objects.equals(discount, that.discount) &&
                Objects.equals(grandTotal, that.grandTotal) &&
                Objects.equals(paymentStatus, that.paymentStatus) &&
                Objects.equals(deliverToStore, that.deliverToStore) &&
                Objects.equals(delvierEstimated, that.delvierEstimated) &&
                Objects.equals(deliverStatus, that.deliverStatus) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, merchant, total, discount, grandTotal, paymentStatus, deliverToStore, delvierEstimated, deliverStatus, made, revised, purged);
    }
}