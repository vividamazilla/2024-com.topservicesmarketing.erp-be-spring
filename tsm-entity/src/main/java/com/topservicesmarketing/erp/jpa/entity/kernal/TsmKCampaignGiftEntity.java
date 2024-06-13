package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Objects;

@Entity
@Table(name = "tsm_kCampaignGift")
public class TsmKCampaignGiftEntity {

    public enum GiftCondition{
        PURCHASE, REACH_AMOUNT, REACH_QTY
    }

    public enum GiftMode{
        BEFORE_CHECKOUT, AFTER_CHECKOUT
    }

    private Integer id;
    private String reference;
    private TsmKCampaignEntity campaign;
    private String name;
    private TsmKProductEntity gift;
    private GiftCondition giftCondition;
    private GiftMode giftMode;
    private Integer reqReceipt;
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
    @JoinColumn(name = "campaign")
    public TsmKCampaignEntity getCampaign() {
        return campaign;
    }

    public void setCampaign(TsmKCampaignEntity campaign) {
        this.campaign = campaign;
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
    @JoinColumn(name = "gift")
    public TsmKProductEntity getGift() {
        return gift;
    }

    public void setGift(TsmKProductEntity gift) {
        this.gift = gift;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "gift_condition", columnDefinition = "enum('PURCHASE','REACH_AMOUNT','REACH_QTY')")
    public GiftCondition getGiftCondition() {
        return giftCondition;
    }

    public void setGiftCondition(GiftCondition giftCondition) {
        this.giftCondition = giftCondition;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "gift_mode", columnDefinition = "enum('BEFORE_CHECKOUT','AFTER_CHECKOUT')")
    public GiftMode getGiftMode() {
        return giftMode;
    }

    public void setGiftMode(GiftMode giftMode) {
        this.giftMode = giftMode;
    }

    @Basic
    @Column(name = "req_receipt")
    public Integer getReqReceipt() {
        return reqReceipt;
    }

    public void setReqReceipt(Integer reqReceipt) {
        this.reqReceipt = reqReceipt;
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
        TsmKCampaignGiftEntity that = (TsmKCampaignGiftEntity) o;
        return
                Objects.equals(id, that.id) &&
                        Objects.equals(reference, that.reference) &&
                        Objects.equals(campaign, that.campaign) &&
                        Objects.equals(name, that.name) &&
                        Objects.equals(gift, that.gift) &&
                        giftCondition == that.giftCondition &&
                        giftMode == that.giftMode &&
                        Objects.equals(reqReceipt, that.reqReceipt) &&
                        Objects.equals(altText, that.altText) &&
                        Objects.equals(active, that.active) &&
                        Objects.equals(made, that.made) &&
                        Objects.equals(revised, that.revised) &&
                        Objects.equals(purged, that.purged) &&
                        true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, campaign, name, gift, giftCondition, giftMode, reqReceipt, altText, active, made, revised, purged);
    }
}
