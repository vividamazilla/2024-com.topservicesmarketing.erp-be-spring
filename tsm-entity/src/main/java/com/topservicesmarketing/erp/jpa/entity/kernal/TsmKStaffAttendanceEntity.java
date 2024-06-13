package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kStaffAttendance")
public class TsmKStaffAttendanceEntity {

    public enum ClockType {
        CLOCK_IN , CLOCK_OUT ;
    }

    public enum GeoSystem {
        GOOGLE , BAIDU , AUTONAVI ;
    }

    private Integer id;
    private String reference;
    private TsmKUserEntity user;
    private TsmKStaffRosterEntity staffRoster;
    private TsmKCampaignEntity campaign;
    private TsmKCampaignZoneEntity campaignZone;
    private Timestamp clock;
    private ClockType clockType;
    private BigDecimal geoLatitude;
    private BigDecimal geoLongitude;
    private GeoSystem geoSystem;
    private String photo;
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
    @JoinColumn(name = "staff_roster")
    public TsmKStaffRosterEntity getStaffRoster() {
        return staffRoster;
    }

    public void setStaffRoster(TsmKStaffRosterEntity staffRoster) {
        this.staffRoster = staffRoster;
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

    @Basic
    @Column(name = "clock")
    public Timestamp getClock() {
        return clock;
    }

    public void setClock(Timestamp clock) {
        this.clock = clock;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "clock_type", columnDefinition = "enum('CLOCK_IN','CLOCK_OUT')")
    public ClockType getClockType() {
        return clockType;
    }

    public void setClockType(ClockType clockType) {
        this.clockType = clockType;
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
    @Column(name = "photo")
    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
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
        TsmKStaffAttendanceEntity that = (TsmKStaffAttendanceEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(user, that.user) &&
                Objects.equals(staffRoster, that.staffRoster) &&
                Objects.equals(campaign, that.campaign) &&
                Objects.equals(campaignZone, that.campaignZone) &&
                Objects.equals(clock, that.clock) &&
                clockType == that.clockType &&
                Objects.equals(geoLatitude, that.geoLatitude) &&
                Objects.equals(geoLongitude, that.geoLongitude) &&
                geoSystem == that.geoSystem &&
                Objects.equals(photo, that.photo) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
}

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, user, staffRoster, campaign, campaignZone, clock, clockType, geoLatitude, geoLongitude, geoSystem, photo, active, made, revised, purged);
    }
}