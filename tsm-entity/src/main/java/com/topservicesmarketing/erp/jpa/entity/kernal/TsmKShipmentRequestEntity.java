package com.topservicesmarketing.erp.jpa.entity.kernal;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLDeliverStatusEntity;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLPaymentStatusEntity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Objects;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:26.
 */
@Entity
@Table(name = "tsm_kShipmentRequest")
public class TsmKShipmentRequestEntity {

    private Integer id;
    private String reference;
    private TsmKUserEntity user;
    private TsmKCampaignEntity campaign;
    private TsmKMerchantEntity merchant;
    private TsmKStoreEntity store;
    private TsmKStoreZoneEntity storeZone;
    private BigDecimal total;
    private BigDecimal discount;
    private BigDecimal grandTotal;
    private TsmLPaymentStatusEntity paymentStatus;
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
    @JoinColumn(name = "user")
    public TsmKUserEntity getUser() {
        return user;
    }

    public void setUser(TsmKUserEntity user) {
        this.user = user;
    }

    @OneToOne
    @JoinColumn(name = "campaign")
    public TsmKCampaignEntity getCampaign() {
        return campaign;
    }

    public void setCampaign(TsmKCampaignEntity campaign) {
        this.campaign = campaign;
    }

    @OneToOne
    @JoinColumn(name = "merchant")
    public TsmKMerchantEntity getMerchant() {
        return merchant;
    }

    public void setMerchant(TsmKMerchantEntity merchant) {
        this.merchant = merchant;
    }

    @OneToOne
    @JoinColumn(name = "store")
    public TsmKStoreEntity getStore() {
        return store;
    }

    public void setStore(TsmKStoreEntity store) {
        this.store = store;
    }

    @OneToOne
    @JoinColumn(name = "store_zone")
    public TsmKStoreZoneEntity getStoreZone() {
        return storeZone;
    }

    public void setStoreZone(TsmKStoreZoneEntity storeZone) {
        this.storeZone = storeZone;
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

    @OneToOne
    @JoinColumn(name = "payment_status")
    public TsmLPaymentStatusEntity getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(TsmLPaymentStatusEntity paymentStatus) {
        this.paymentStatus = paymentStatus;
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
        TsmKShipmentRequestEntity that = (TsmKShipmentRequestEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(user, that.user) &&
                Objects.equals(campaign, that.campaign) &&
                Objects.equals(merchant, that.merchant) &&
                Objects.equals(store, that.store) &&
                Objects.equals(storeZone, that.storeZone) &&
                Objects.equals(total, that.total) &&
                Objects.equals(discount, that.discount) &&
                Objects.equals(grandTotal, that.grandTotal) &&
                Objects.equals(paymentStatus, that.paymentStatus) &&
                Objects.equals(delvierEstimated, that.delvierEstimated) &&
                Objects.equals(deliverStatus, that.deliverStatus) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, user, campaign, merchant, store, storeZone, total, discount, grandTotal, paymentStatus, delvierEstimated, deliverStatus, made, revised, purged);
    }
}