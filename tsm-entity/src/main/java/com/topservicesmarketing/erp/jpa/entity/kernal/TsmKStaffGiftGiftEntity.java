package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Objects;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:26.
 */
@Entity
@Table(name = "tsm_kStaffGiftGift")
public class TsmKStaffGiftGiftEntity {

    public enum GeoSystem {
         GOOGLE , BAIDU , AUTONAVI ;
    }

    private Integer id;
    private String reference;
    private TsmKUserEntity user;
    private TsmKCampaignEntity campaign;
    private TsmKCampaignZoneEntity campaignZone;
    private TsmKCampaignGiftEntity campaignGift;
    private Timestamp giftDatetime;
    private String giftProof;
    private BigDecimal geoLatitude;
    private BigDecimal geoLongitude;
    private GeoSystem geoSystem;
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
    @JoinColumn(name = "campaign_zone")
    public TsmKCampaignZoneEntity getCampaignZone() {
        return campaignZone;
    }

    public void setCampaignZone(TsmKCampaignZoneEntity campaignZone) {
        this.campaignZone = campaignZone;
    }

    @OneToOne
    @JoinColumn(name = "campaign_gift")
    public TsmKCampaignGiftEntity getCampaignGift() {
        return campaignGift;
    }

    public void setCampaignGift(TsmKCampaignGiftEntity campaignGift) {
        this.campaignGift = campaignGift;
    }

    @Basic
    @Column(name = "gift_datetime")
    public Timestamp getGiftDatetime() {
        return giftDatetime;
    }

    public void setGiftDatetime(Timestamp giftDatetime) {
        this.giftDatetime = giftDatetime;
    }

    @Basic
    @Column(name = "gift_proof")
    public String getGiftProof() {
        return giftProof;
    }

    public void setGiftProof(String giftProof) {
        this.giftProof = giftProof;
    }

    @Basic
    @Column(name = "geo_latitude")
    public BigDecimal getGeoLatitude() {
        return geoLatitude;
    }

    public void setGeoLatitude(BigDecimal geoLatitude) {
        this.geoLatitude = geoLatitude;
    }

    @Basic
    @Column(name = "geo_longitude")
    public BigDecimal getGeoLongitude() {
        return geoLongitude;
    }

    public void setGeoLongitude(BigDecimal geoLongitude) {
        this.geoLongitude = geoLongitude;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "geo_system", columnDefinition = "enum('GOOGLE','BAIDU','AUTONAVI')")
    public GeoSystem getGeoSystem() {
        return geoSystem;
    }

    public void setGeoSystem(GeoSystem geoSystem) {
        this.geoSystem = geoSystem;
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
        TsmKStaffGiftGiftEntity that = (TsmKStaffGiftGiftEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(user, that.user) &&
                Objects.equals(campaign, that.campaign) &&
                Objects.equals(campaignZone, that.campaignZone) &&
                Objects.equals(campaignGift, that.campaignGift) &&
                Objects.equals(giftDatetime, that.giftDatetime) &&
                Objects.equals(giftProof, that.giftProof) &&
                Objects.equals(geoLatitude, that.geoLatitude) &&
                Objects.equals(geoLongitude, that.geoLongitude) &&
                geoSystem == that.geoSystem &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, user, campaign, campaignZone, campaignGift, giftDatetime, giftProof, geoLatitude, geoLongitude, geoSystem, active, made, revised, purged);
    }
}