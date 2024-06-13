package com.topservicesmarketing.erp.dto.kernal;

import javax.validation.constraints.NotNull;
import java.sql.Date;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:11.
 */
public class TsmKStoreZoneDto {

    @NotNull
    private Integer id;
    private String reference;
    private String name;
    private TsmKMerchantDealDto merchantDeal;
    private TsmKMerchantDto merchant;
    private TsmKStoreDto store;
    private Date activeFrom;
    private Date activeTil;
    private String photo;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public TsmKMerchantDealDto getMerchantDeal() {
        return merchantDeal;
    }

    public void setMerchantDeal(TsmKMerchantDealDto merchantDeal) {
        this.merchantDeal = merchantDeal;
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

    public Date getActiveFrom() {
        return activeFrom;
    }

    public void setActiveFrom(Date activeFrom) {
        this.activeFrom = activeFrom;
    }

    public Date getActiveTil() {
        return activeTil;
    }

    public void setActiveTil(Date activeTil) {
        this.activeTil = activeTil;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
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