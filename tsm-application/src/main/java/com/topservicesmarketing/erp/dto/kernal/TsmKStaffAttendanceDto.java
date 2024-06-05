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
    private Integer user;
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

    public Integer getUser() {
        return user;
    }

    public void setUser(Integer user) {
        this.user = user;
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