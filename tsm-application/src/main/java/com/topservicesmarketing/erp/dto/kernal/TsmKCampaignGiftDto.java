package com.topservicesmarketing.erp.dto.kernal;

import javax.validation.constraints.NotNull;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignGiftEntity;




/**
 * Created by Tree.Yip on 11/06/2024 08:45:11.
 */
public class TsmKCampaignGiftDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmKCampaignDto campaign;
    private String name;
    private TsmKProductDto gift;
    private TsmKCampaignGiftEntity.GiftCondition giftCondition;
    private TsmKCampaignGiftEntity.GiftMode giftMode;
    private Integer reqReceipt;
    private String altText;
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

    public TsmKCampaignDto getCampaign() {
        return campaign;
    }

    public void setCampaign(TsmKCampaignDto campaign) {
        this.campaign = campaign;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public TsmKProductDto getGift() {
        return gift;
    }

    public void setGift(TsmKProductDto gift) {
        this.gift = gift;
    }

    public TsmKCampaignGiftEntity.GiftCondition getGiftCondition() {
        return giftCondition;
    }

    public void setGiftCondition(TsmKCampaignGiftEntity.GiftCondition giftCondition) {
        this.giftCondition = giftCondition;
    }

    public TsmKCampaignGiftEntity.GiftMode getGiftMode() {
        return giftMode;
    }

    public void setGiftMode(TsmKCampaignGiftEntity.GiftMode giftMode) {
        this.giftMode = giftMode;
    }

    public Integer getReqReceipt() {
        return reqReceipt;
    }

    public void setReqReceipt(Integer reqReceipt) {
        this.reqReceipt = reqReceipt;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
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