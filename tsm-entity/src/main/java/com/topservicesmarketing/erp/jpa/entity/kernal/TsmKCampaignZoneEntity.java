package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kCampaignZone")
public class TsmKCampaignZoneEntity {

    private Integer id;
    private String reference;
    private TsmKCampaignEntity campaign;
    private String name;
    private TsmKMerchantEntity merchant;
    private TsmKStoreEntity store;
    private TsmKStoreZoneEntity storeZone;
    private TsmKProductEntity product;
    private TsmKClientEntity client;
    private TsmKClientEntity clientAgent;
    private Date activeFrom;
    private Date activeTil;
    private String photo;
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
    @JoinColumn(name = "campaign")
    public TsmKCampaignEntity getCampaign() {
        return campaign;
    }

    public void setCampaign(TsmKCampaignEntity campaign) {
        this.campaign = campaign;
    }

    @Basic
    @Column(name = "name")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
    @Column(name = "active_from")
    public Date getActiveFrom() {
        return activeFrom;
    }

    public void setActiveFrom(Date activeFrom) {
        this.activeFrom = activeFrom;
    }

    @Basic
    @Column(name = "active_til")
    public Date getActiveTil() {
        return activeTil;
    }

    public void setActiveTil(Date activeTil) {
        this.activeTil = activeTil;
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
        TsmKCampaignZoneEntity that = (TsmKCampaignZoneEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(campaign, that.campaign) &&
                Objects.equals(name, that.name) &&
                Objects.equals(merchant, that.merchant) &&
                Objects.equals(store, that.store) &&
                Objects.equals(storeZone, that.storeZone) &&
                Objects.equals(product, that.product) &&
                Objects.equals(client, that.client) &&
                Objects.equals(clientAgent, that.clientAgent) &&
                Objects.equals(activeFrom, that.activeFrom) &&
                Objects.equals(activeTil, that.activeTil) &&
                Objects.equals(photo, that.photo) &&
                Objects.equals(altText, that.altText) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
}

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, campaign, name, merchant, store, storeZone, product, client, clientAgent, activeFrom, activeTil, photo, altText, active, made, revised, purged);
    }
}