package com.topservicesmarketing.erp.dto.kernal;

public class TsmKCampaignStocktakeDto {

    private Integer id;
    private String reference;
    private TsmKCampaignDto campaign;
    private TsmKCampaignZoneDto campaignZone;
    private TsmKProductDto product;
    private Integer quantity;
    private Long stocktakeDatetime;
    private TsmKUserDto user;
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

    public TsmKCampaignZoneDto getCampaignZone() {
        return campaignZone;
    }

    public void setCampaignZone(TsmKCampaignZoneDto campaignZone) {
        this.campaignZone = campaignZone;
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

    public Long getStocktakeDatetime() {
        return stocktakeDatetime;
    }

    public void setStocktakeDatetime(Long stocktakeDatetime) {
        this.stocktakeDatetime = stocktakeDatetime;
    }

    public TsmKUserDto getUser() {
        return user;
    }

    public void setUser(TsmKUserDto user) {
        this.user = user;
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
