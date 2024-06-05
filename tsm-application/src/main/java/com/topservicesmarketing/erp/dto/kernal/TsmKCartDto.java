package com.topservicesmarketing.erp.dto.kernal;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmKCartDto {

    @NotNull
    private Integer id;
    private String reference;
    private Integer product;
    private Integer quantity;
    private Integer merchant;
    private Integer store;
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

    public Integer getProduct() {
        return product;
    }

    public void setProduct(Integer product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getMerchant() {
        return merchant;
    }

    public void setMerchant(Integer merchant) {
        this.merchant = merchant;
    }

    public Integer getStore() {
        return store;
    }

    public void setStore(Integer store) {
        this.store = store;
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