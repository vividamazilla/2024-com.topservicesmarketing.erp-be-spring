package com.topservicesmarketing.erp.jpa.entity.miscellaneous;

import javax.persistence.*;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_lL10n")
public class TsmLL10nEntity {

    private Integer id;
    private String reference;
    private String randition;
    private String enUS;
    private String zhHK;
    private String zhTW;
    private String zhHans;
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
    @Column(name = "randition")
    public String getRandition() {
        return randition;
    }

    public void setRandition(String randition) {
        this.randition = randition;
    }

    @Basic
    @Column(name = "en_US")
    public String getEnUS() {
        return enUS;
    }

    public void setEnUS(String enUS) {
        this.enUS = enUS;
    }

    @Basic
    @Column(name = "zh_HK")
    public String getZhHK() {
        return zhHK;
    }

    public void setZhHK(String zhHK) {
        this.zhHK = zhHK;
    }

    @Basic
    @Column(name = "zh_TW")
    public String getZhTW() {
        return zhTW;
    }

    public void setZhTW(String zhTW) {
        this.zhTW = zhTW;
    }

    @Basic
    @Column(name = "zh_Hans")
    public String getZhHans() {
        return zhHans;
    }

    public void setZhHans(String zhHans) {
        this.zhHans = zhHans;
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
        TsmLL10nEntity that = (TsmLL10nEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(randition, that.randition) &&
                Objects.equals(enUS, that.enUS) &&
                Objects.equals(zhHK, that.zhHK) &&
                Objects.equals(zhTW, that.zhTW) &&
                Objects.equals(zhHans, that.zhHans) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, randition, enUS, zhHK, zhTW, zhHans, made, revised, purged);
    }
}