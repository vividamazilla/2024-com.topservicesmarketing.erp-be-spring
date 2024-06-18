package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kCampaignStocktake")
public class TsmKCampaignStocktakeEntity {

    private Integer id;
    private String reference;
    private TsmKCampaignEntity campaign;
    private TsmKCampaignZoneEntity campaignZone;
    private TsmKProductEntity product;
    private Integer quantity;
    private Timestamp stocktakeDatetime;
    private TsmKUserEntity user;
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

    @OneToOne
    @JoinColumn(name = "campaign_zone")
    public TsmKCampaignZoneEntity getCampaignZone() {
        return campaignZone;
    }

    public void setCampaignZone(TsmKCampaignZoneEntity campaignZone) {
        this.campaignZone = campaignZone;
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
    @Column(name = "stocktake_datetime")
    public Timestamp getStocktakeDatetime() {
        return stocktakeDatetime;
    }

    public void setStocktakeDatetime(Timestamp stocktakeDatetime) {
        this.stocktakeDatetime = stocktakeDatetime;
    }

    @OneToOne
    @JoinColumn(name = "user")
    public TsmKUserEntity getUser() {
        return user;
    }

    public void setUser(TsmKUserEntity user) {
        this.user = user;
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
      TsmKCampaignStocktakeEntity that = (TsmKCampaignStocktakeEntity) o;
      return
              Objects.equals(id, that.id) &&
              Objects.equals(reference, that.reference) &&
              Objects.equals(campaign, that.campaign) &&
              Objects.equals(campaignZone, that.campaignZone) &&
              Objects.equals(product, that.product) &&
              Objects.equals(quantity, that.quantity) &&
              Objects.equals(stocktakeDatetime, that.stocktakeDatetime) &&
              Objects.equals(user, that.user) &&
              Objects.equals(active, that.active) &&
              Objects.equals(made, that.made) &&
              Objects.equals(revised, that.revised) &&
              Objects.equals(purged, that.purged) &&
              true;
}

    @Override
    public int hashCode() {
      return Objects.hash(id, reference, campaign, campaignZone, product, quantity, stocktakeDatetime, user, active, made, revised, purged);
    }
}