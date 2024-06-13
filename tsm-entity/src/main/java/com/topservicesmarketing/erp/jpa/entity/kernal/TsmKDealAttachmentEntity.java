package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kDealAttachment")
public class TsmKDealAttachmentEntity {

    private Integer id;
    private String reference;
    private TsmKMerchantDealEntity deal;
    private String attachment;
    private String altText;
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
    @JoinColumn(name = "deal")
    public TsmKMerchantDealEntity getDeal() {
        return deal;
    }

    public void setDeal(TsmKMerchantDealEntity deal) {
        this.deal = deal;
    }

    @Basic
    @Column(name = "attachment")
    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    @Basic
    @Column(name = "alt_text")
    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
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
        TsmKDealAttachmentEntity that = (TsmKDealAttachmentEntity) o;
        return
                Objects.equals(id, that.id) &&
                        Objects.equals(reference, that.reference) &&
                        Objects.equals(deal, that.deal) &&
                        Objects.equals(attachment, that.attachment) &&
                        Objects.equals(altText, that.altText) &&
                        Objects.equals(active, that.active) &&
                        Objects.equals(made, that.made) &&
                        Objects.equals(revised, that.revised) &&
                        Objects.equals(purged, that.purged) &&
                        true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, deal, attachment, altText, active, made, revised, purged);
    }
}