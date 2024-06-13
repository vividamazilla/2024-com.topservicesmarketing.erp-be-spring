package com.topservicesmarketing.erp.jpa.entity.kernal;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLRegionEntity;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLStoreGradeEntity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kStore")
public class TsmKStoreEntity {

    public enum GeoSystem {
        GOOGLE , BAIDU , AUTONAVI ;
    }

    private Integer id;
    private String reference;
    private String name;
    private String information;
    private String addressLine;
    private String tel;
    private TsmLRegionEntity region;
    private TsmKMerchantEntity merchant;
    private TsmKUserEntity salesFollowUp;
    private BigDecimal geoLatitude;
    private BigDecimal geoLongitude;
    private GeoSystem geoSystem;
    private Integer geoPin;
    private TsmLStoreGradeEntity storeGrade;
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

    @OneToOne
    @JoinColumn(name = "region")
    public TsmLRegionEntity getRegion() {
        return region;
    }

    public void setRegion(TsmLRegionEntity region) {
        this.region = region;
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
    @JoinColumn(name = "sales_follow_up")
    public TsmKUserEntity getSalesFollowUp() {
        return salesFollowUp;
    }

    public void setSalesFollowUp(TsmKUserEntity salesFollowUp) {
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

    @OneToOne
    @JoinColumn(name = "store_grade")
    public TsmLStoreGradeEntity getStoreGrade() {
        return storeGrade;
    }

    public void setStoreGrade(TsmLStoreGradeEntity storeGrade) {
        this.storeGrade = storeGrade;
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
        TsmKStoreEntity that = (TsmKStoreEntity) o;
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
                Objects.equals(storeGrade, that.storeGrade) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, name, information, addressLine, tel, region, merchant, salesFollowUp, geoLatitude, geoLongitude, geoSystem, geoPin, storeGrade, active, made, revised, purged);
    }
}