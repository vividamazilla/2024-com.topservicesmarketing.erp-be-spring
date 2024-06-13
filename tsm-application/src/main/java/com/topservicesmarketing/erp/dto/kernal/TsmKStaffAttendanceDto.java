package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffAttendanceEntity;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmKStaffAttendanceDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmKUserDto user;
    private TsmKStaffRosterDto staffRoster;
    private TsmKCampaignDto campaign;
    private TsmKCampaignZoneDto campaignZone;
    private Long clock;
    private TsmKStaffAttendanceEntity.ClockType clockType;
    private BigDecimal geoLatitude;
    private BigDecimal geoLongitude;
    private TsmKStaffAttendanceEntity.GeoSystem geoSystem;
    private String photo;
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

    public TsmKStaffRosterDto getStaffRoster() {
        return staffRoster;
    }

    public void setStaffRoster(TsmKStaffRosterDto staffRoster) {
        this.staffRoster = staffRoster;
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

    public Long getClock() {
        return clock;
    }

    public void setClock(Long clock) {
        this.clock = clock;
    }

    public TsmKStaffAttendanceEntity.ClockType getClockType() {
        return clockType;
    }

    public void setClockType(TsmKStaffAttendanceEntity.ClockType clockType) {
        this.clockType = clockType;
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

    public TsmKStaffAttendanceEntity.GeoSystem getGeoSystem() {
        return geoSystem;
    }

    public void setGeoSystem(TsmKStaffAttendanceEntity.GeoSystem geoSystem) {
        this.geoSystem = geoSystem;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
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