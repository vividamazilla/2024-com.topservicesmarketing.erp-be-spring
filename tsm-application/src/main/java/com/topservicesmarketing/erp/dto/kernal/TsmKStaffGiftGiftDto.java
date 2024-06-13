package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffGiftGiftEntity;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:11.
 */
public class TsmKStaffGiftGiftDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmKUserDto user;
    private TsmKCampaignDto campaign;
    private TsmKCampaignZoneDto campaignZone;
    private TsmKCampaignGiftDto campaignGift;
    private Long giftDatetime;
    private String giftProof;
    private BigDecimal geoLatitude;
    private BigDecimal geoLongitude;
    private TsmKStaffGiftGiftEntity.GeoSystem geoSystem;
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

    public TsmKUserDto getUser() {
        return user;
    }

    public void setUser(TsmKUserDto user) {
        this.user = user;
    }

    public TsmKCampaignDto getCampaign() {
        return campaign;
    }

    public void setCampaign(TsmKCampaignDto campaign) {
        this.campaign = campaign;
    }

    public TsmKCampaignZoneDto getCampaignZone() {
        return campaignZone;
    }

    public void setCampaignZone(TsmKCampaignZoneDto campaignZone) {
        this.campaignZone = campaignZone;
    }

    public TsmKCampaignGiftDto getCampaignGift() {
        return campaignGift;
    }

    public void setCampaignGift(TsmKCampaignGiftDto campaignGift) {
        this.campaignGift = campaignGift;
    }

    public Long getGiftDatetime() {
        return giftDatetime;
    }

    public void setGiftDatetime(Long giftDatetime) {
        this.giftDatetime = giftDatetime;
    }

    public String getGiftProof() {
        return giftProof;
    }

    public void setGiftProof(String giftProof) {
        this.giftProof = giftProof;
    }

    public BigDecimal getGeoLatitude() {
        return geoLatitude;
    }

    public void setGeoLatitude(BigDecimal geoLatitude) {
        this.geoLatitude = geoLatitude;
    }

    public BigDecimal getGeoLongitude() {
        return geoLongitude;
    }

    public void setGeoLongitude(BigDecimal geoLongitude) {
        this.geoLongitude = geoLongitude;
    }

    public TsmKStaffGiftGiftEntity.GeoSystem getGeoSystem() {
        return geoSystem;
    }

    public void setGeoSystem(TsmKStaffGiftGiftEntity.GeoSystem geoSystem) {
        this.geoSystem = geoSystem;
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