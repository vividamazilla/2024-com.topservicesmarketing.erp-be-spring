package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLRegionDto;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmKCampaignDto {

    @NotNull
    private Integer id;
    private String reference;
    private String name;
    private TsmKProductDto product;
    private TsmKClientDto client;
    private TsmKClientDto clientAgent;
    private Date activeFrom;
    private Date activeTil;
    private TsmKMerchantDto merchant;
    private Integer targetStores;
    private Integer targetSalesVol;
    private BigDecimal targetSalesValue;
    private TsmLRegionDto targetRegion;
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

    public TsmKProductDto getProduct() {
        return product;
    }

    public void setProduct(TsmKProductDto product) {
        this.product = product;
    }

    public TsmKClientDto getClient() {
        return client;
    }

    public void setClient(TsmKClientDto client) {
        this.client = client;
    }

    public TsmKClientDto getClientAgent() {
        return clientAgent;
    }

    public void setClientAgent(TsmKClientDto clientAgent) {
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

    public TsmKMerchantDto getMerchant() {
        return merchant;
    }

    public void setMerchant(TsmKMerchantDto merchant) {
        this.merchant = merchant;
    }

    public Integer getTargetStores() {
        return targetStores;
    }

    public void setTargetStores(Integer targetStores) {
        this.targetStores = targetStores;
    }

    public Integer getTargetSalesVol() {
        return targetSalesVol;
    }

    public void setTargetSalesVol(Integer targetSalesVol) {
        this.targetSalesVol = targetSalesVol;
    }

    public BigDecimal getTargetSalesValue() {
        return targetSalesValue;
    }

    public void setTargetSalesValue(BigDecimal targetSalesValue) {
        this.targetSalesValue = targetSalesValue;
    }

    public TsmLRegionDto getTargetRegion() {
        return targetRegion;
    }

    public void setTargetRegion(TsmLRegionDto targetRegion) {
        this.targetRegion = targetRegion;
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