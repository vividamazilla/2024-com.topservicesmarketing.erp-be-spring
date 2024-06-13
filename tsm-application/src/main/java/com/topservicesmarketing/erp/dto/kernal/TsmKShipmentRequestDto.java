package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLDeliverStatusDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLPaymentStatusDto;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:11.
 */
public class TsmKShipmentRequestDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmKUserDto user;
    private TsmKCampaignDto campaign;
    private TsmKMerchantDto merchant;
    private TsmKStoreDto store;
    private TsmKStoreZoneDto storeZone;
    private BigDecimal total;
    private BigDecimal discount;
    private BigDecimal grandTotal;
    private TsmLPaymentStatusDto paymentStatus;
    private Long delvierEstimated;
    private TsmLDeliverStatusDto deliverStatus;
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

    public TsmKUserDto getUser() {
        return user;
    }

    public void setUser(TsmKUserDto user) {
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

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(BigDecimal grandTotal) {
        this.grandTotal = grandTotal;
    }

    public TsmLPaymentStatusDto getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(TsmLPaymentStatusDto paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Long getDelvierEstimated() {
        return delvierEstimated;
    }

    public void setDelvierEstimated(Long delvierEstimated) {
        this.delvierEstimated = delvierEstimated;
    }

    public TsmLDeliverStatusDto getDeliverStatus() {
        return deliverStatus;
    }

    public void setDeliverStatus(TsmLDeliverStatusDto deliverStatus) {
        this.deliverStatus = deliverStatus;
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