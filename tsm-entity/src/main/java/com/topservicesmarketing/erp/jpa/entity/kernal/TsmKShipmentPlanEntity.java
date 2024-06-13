package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.Objects;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:26.
 */
@Entity
@Table(name = "tsm_kShipmentPlan")
public class TsmKShipmentPlanEntity {

    private Integer id;
    private String reference;
    private TsmKCampaignEntity user;
    private TsmKCampaignEntity campaign;
    private TsmKMerchantEntity merchant;
    private TsmKStoreEntity store;
    private TsmKStoreZoneEntity storeZone;
    private TsmKProductEntity product;
    private Integer quantity;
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
    public TsmKCampaignEntity getUser() {
        return user;
    }

    public void setUser(TsmKCampaignEntity user) {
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

    @OneToOne
    @JoinColumn(name = "product")
    public TsmKProductEntity getProduct() {
        return product;
    }

    public void setProduct(TsmKProductEntity product) {
        this.product = product;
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
        TsmKShipmentPlanEntity that = (TsmKShipmentPlanEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(user, that.user) &&
                Objects.equals(campaign, that.campaign) &&
                Objects.equals(merchant, that.merchant) &&
                Objects.equals(store, that.store) &&
                Objects.equals(storeZone, that.storeZone) &&
                Objects.equals(product, that.product) &&
                Objects.equals(quantity, that.quantity) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, user, campaign, merchant, store, storeZone, product, quantity, made, revised, purged);
    }
}