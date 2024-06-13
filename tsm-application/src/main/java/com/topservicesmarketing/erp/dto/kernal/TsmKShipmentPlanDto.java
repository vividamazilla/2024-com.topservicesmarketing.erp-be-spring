package com.topservicesmarketing.erp.dto.kernal;

import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:11.
 */
public class TsmKShipmentPlanDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmKCampaignDto user;
    private TsmKCampaignDto campaign;
    private TsmKMerchantDto merchant;
    private TsmKStoreDto store;
    private TsmKStoreZoneDto storeZone;
    private TsmKProductDto product;
    private Integer quantity;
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

    public TsmKCampaignDto getUser() {
        return user;
    }

    public void setUser(TsmKCampaignDto user) {
        this.user = user;
    }

    public TsmKCampaignDto getCampaign() {
        return campaign;
    }

    public void setCampaign(TsmKCampaignDto campaign) {
        this.campaign = campaign;
    }

    public TsmKMerchantDto getMerchant() {
        return merchant;
    }

    public void setMerchant(TsmKMerchantDto merchant) {
        this.merchant = merchant;
    }

    public TsmKStoreDto getStore() {
        return store;
    }

    public void setStore(TsmKStoreDto store) {
        this.store = store;
    }

    public TsmKStoreZoneDto getStoreZone() {
        return storeZone;
    }

    public void setStoreZone(TsmKStoreZoneDto storeZone) {
        this.storeZone = storeZone;
    }

    public TsmKProductDto getProduct() {
        return product;
    }

    public void setProduct(TsmKProductDto product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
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