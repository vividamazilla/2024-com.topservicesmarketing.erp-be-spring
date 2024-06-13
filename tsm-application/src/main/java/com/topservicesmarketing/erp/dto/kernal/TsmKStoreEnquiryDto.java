package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreEnquiryEntity;

import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:11.
 */
public class TsmKStoreEnquiryDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmKStoreEnquiryEntity.Direction direction;
    private TsmKUserDto user;
    private TsmKMerchantDto merchant;
    private TsmKStoreDto store;
    private String message;
    private String attachment;
    private Integer read;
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

    public TsmKStoreEnquiryEntity.Direction getDirection() {
        return direction;
    }

    public void setDirection(TsmKStoreEnquiryEntity.Direction direction) {
        this.direction = direction;
    }

    public TsmKUserDto getUser() {
        return user;
    }

    public void setUser(TsmKUserDto user) {
        this.user = user;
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

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public Integer getRead() {
        return read;
    }

    public void setRead(Integer read) {
        this.read = read;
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