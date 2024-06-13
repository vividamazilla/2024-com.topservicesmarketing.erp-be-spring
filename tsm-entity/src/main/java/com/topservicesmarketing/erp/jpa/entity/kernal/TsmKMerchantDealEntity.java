package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kMerchantDeal")
public class TsmKMerchantDealEntity {

    private Integer id;
    private String reference;
    private TsmKMerchantEntity merchant;
    private String name;
    private String deal;
    private Date activeFrom;
    private Date activeTil;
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
    @JoinColumn(name = "merchant")
    public TsmKMerchantEntity getMerchant() {
        return merchant;
    }

    public void setMerchant(TsmKMerchantEntity merchant) {
        this.merchant = merchant;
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
    @Column(name = "deal")
    public String getDeal() {
        return deal;
    }

    public void setDeal(String deal) {
        this.deal = deal;
    }

    @Basic
    @Column(name = "active_from")
    public Date getActiveFrom() {
        return activeFrom;
    }

    public void setActiveFrom(Date activeFrom) {
        this.activeFrom = activeFrom;
    }

    @Basic
    @Column(name = "active_til")
    public Date getActiveTil() {
        return activeTil;
    }

    public void setActiveTil(Date activeTil) {
        this.activeTil = activeTil;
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
        TsmKMerchantDealEntity that = (TsmKMerchantDealEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(merchant, that.merchant) &&
                Objects.equals(name, that.name) &&
                Objects.equals(deal, that.deal) &&
                Objects.equals(activeFrom, that.activeFrom) &&
                Objects.equals(activeTil, that.activeTil) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, merchant, name, deal, activeFrom, activeTil, active, made, revised, purged);
    }
}