package com.topservicesmarketing.erp.dto.kernal;

import javax.validation.constraints.NotNull;
import java.sql.Date;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmKCampaignZoneDto {

    @NotNull
    private Integer id;
    private String reference;
    private Integer campaign;
    private String name;
    private Integer merchant;
    private TsmKStoreDto store;
    private TsmKStoreZoneDto storeZone;
    private Integer posDisplay;
    private TsmKProductDto product;
    private Integer client;
    private Integer clientAgent;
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

    public Integer getCampaign() {
      return campaign;
    }

    public void setCampaign(Integer campaign) {
      this.campaign = campaign;
    }

    public String getName() {
      return name;
    }

    public void setName(String name) {
      this.name = name;
    }

    public Integer getMerchant() {
      return merchant;
    }

    public void setMerchant(Integer merchant) {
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

    public Integer getPosDisplay() {
        return posDisplay;
    }

    public void setPosDisplay(Integer posDisplay) {
        this.posDisplay = posDisplay;
    }

    public TsmKProductDto getProduct() {
      return product;
    }

    public void setProduct(TsmKProductDto product) {
      this.product = product;
    }

    public Integer getClient() {
      return client;
    }

    public void setClient(Integer client) {
      this.client = client;
    }

    public Integer getClientAgent() {
      return clientAgent;
    }

    public void setClientAgent(Integer clientAgent) {
      this.clientAgent = clientAgent;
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