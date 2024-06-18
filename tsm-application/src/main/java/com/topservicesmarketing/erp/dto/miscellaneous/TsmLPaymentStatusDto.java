package com.topservicesmarketing.erp.dto.miscellaneous;

import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 24/04/2024 06:07:27.
 */
public class TsmLPaymentStatusDto {

    @NotNull
    private Integer id;
    private String reference;
    private String name;
    private Integer active;
    private Long made;
    private Long revised;
    private Long purged;

    public TsmLPaymentStatusDto() {
    }

    public TsmLPaymentStatusDto(Integer id) {
        this.id = id;
    }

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