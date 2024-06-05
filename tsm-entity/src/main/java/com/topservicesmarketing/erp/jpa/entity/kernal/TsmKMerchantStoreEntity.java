package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kMerchantStore")
public class TsmKMerchantStoreEntity {

    public enum GeoSystem {
         GOOGLE , BAIDU , AUTONAVI ;
    }

    private Integer id;
    private String reference;
    private String name;
    private String information;
    private String addressLine;
    private String tel;
    private Integer region;
    private Integer merchant;
    private Integer salesFollowUp;
    private BigDecimal geoLatitude;
    private BigDecimal geoLongitude;
    private GeoSystem geoSystem;
    private Integer geoPin;
    private Integer merchantStoreGrade;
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

    @Basic
    @Column(name = "name")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Basic
    @Column(name = "information")
    public String getInformation() {
        return information;
    }

    public void setInformation(String information) {
        this.information = information;
    }

    @Basic
    @Column(name = "address_line")
    public String getAddressLine() {
        return addressLine;
    }

    public void setAddressLine(String addressLine) {
        this.addressLine = addressLine;
    }

    @Basic
    @Column(name = "tel")
    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    @Basic
    @Column(name = "region")
    public Integer getRegion() {
        return region;
    }

    public void setRegion(Integer region) {
        this.region = region;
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
    @Column(name = "sales_follow_up")
    public Integer getSalesFollowUp() {
        return salesFollowUp;
    }

    public void setSalesFollowUp(Integer salesFollowUp) {
        this.salesFollowUp = salesFollowUp;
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
    @Column(name = "geo_pin")
    public Integer getGeoPin() {
        return geoPin;
    }

    public void setGeoPin(Integer geoPin) {
        this.geoPin = geoPin;
    }

    @Basic
    @Column(name = "merchant_store_grade")
    public Integer getMerchantStoreGrade() {
        return merchantStoreGrade;
    }

    public void setMerchantStoreGrade(Integer merchantStoreGrade) {
        this.merchantStoreGrade = merchantStoreGrade;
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
        TsmKMerchantStoreEntity that = (TsmKMerchantStoreEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(name, that.name) &&
                Objects.equals(information, that.information) &&
                Objects.equals(addressLine, that.addressLine) &&
                Objects.equals(tel, that.tel) &&
                Objects.equals(region, that.region) &&
                Objects.equals(merchant, that.merchant) &&
                Objects.equals(salesFollowUp, that.salesFollowUp) &&
                Objects.equals(geoLatitude, that.geoLatitude) &&
                Objects.equals(geoLongitude, that.geoLongitude) &&
                geoSystem == that.geoSystem &&
                Objects.equals(geoPin, that.geoPin) &&
                Objects.equals(merchantStoreGrade, that.merchantStoreGrade) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, name, information, addressLine, tel, region, merchant, salesFollowUp, geoLatitude, geoLongitude, geoSystem, geoPin, merchantStoreGrade, active, made, revised, purged);
    }
}