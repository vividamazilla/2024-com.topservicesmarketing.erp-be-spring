package com.topservicesmarketing.erp.jpa.entity.kernal;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLMerchantGradeEntity;

import javax.persistence.*;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kMerchant")
public class TsmKMerchantEntity {

    private Integer id;
    private String reference;
    private String name;
    private TsmKUserEntity salesReferrer;
    private TsmKUserEntity salesFollowUp;
    private String profile;
    private TsmLMerchantGradeEntity merchantGrade;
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

    @OneToOne
    @JoinColumn(name = "sales_referrer")
    public TsmKUserEntity getSalesReferrer() {
        return salesReferrer;
    }

    public void setSalesReferrer(TsmKUserEntity salesReferrer) {
        this.salesReferrer = salesReferrer;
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
    @Column(name = "profile")
    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    @OneToOne
    @JoinColumn(name = "merchant_grade")
    public TsmLMerchantGradeEntity getMerchantGrade() {
        return merchantGrade;
    }

    public void setMerchantGrade(TsmLMerchantGradeEntity merchantGrade) {
        this.merchantGrade = merchantGrade;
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
        TsmKMerchantEntity that = (TsmKMerchantEntity) o;
        return
                Objects.equals(id, that.id) &&
                        Objects.equals(reference, that.reference) &&
                        Objects.equals(name, that.name) &&
                        Objects.equals(salesReferrer, that.salesReferrer) &&
                        Objects.equals(salesFollowUp, that.salesFollowUp) &&
                        Objects.equals(profile, that.profile) &&
                        Objects.equals(merchantGrade, that.merchantGrade) &&
                        Objects.equals(active, that.active) &&
                        Objects.equals(made, that.made) &&
                        Objects.equals(revised, that.revised) &&
                        Objects.equals(purged, that.purged) &&
                        true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, name, salesReferrer, salesFollowUp, profile, merchantGrade, active, made, revised, purged);
    }
}