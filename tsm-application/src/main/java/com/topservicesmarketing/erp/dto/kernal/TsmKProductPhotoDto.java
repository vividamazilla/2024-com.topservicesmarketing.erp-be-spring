package com.topservicesmarketing.erp.dto.kernal;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmKProductPhotoDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmKProductDto product;
    private String photo;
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

    public TsmKProductDto getProduct() {
        return product;
    }

    public void setProduct(TsmKProductDto product) {
        this.product = product;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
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