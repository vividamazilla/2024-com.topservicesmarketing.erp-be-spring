package com.topservicesmarketing.erp.dto.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffRosterEntity;

import javax.validation.constraints.NotNull;
import java.sql.Date;
import java.sql.Time;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:11.
 */
public class TsmKStaffRosterDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmKUserDto user;
    private TsmKCampaignDto campaign;
    private TsmKCampaignZoneDto campaignZone;
    private Date dutyDate;
    private Time dutyTimeFrom;
    private Time dutyTimeTil;
    private TsmKStaffRosterEntity.Duty duty;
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

    public TsmKCampaignZoneDto getCampaignZone() {
      return campaignZone;
    }

    public void setCampaignZone(TsmKCampaignZoneDto campaignZone) {
      this.campaignZone = campaignZone;
    }

    public Date getDutyDate() {
      return dutyDate;
    }

    public void setDutyDate(Date dutyDate) {
      this.dutyDate = dutyDate;
    }

    public Time getDutyTimeFrom() {
      return dutyTimeFrom;
    }

    public void setDutyTimeFrom(Time dutyTimeFrom) {
      this.dutyTimeFrom = dutyTimeFrom;
    }

    public Time getDutyTimeTil() {
      return dutyTimeTil;
    }

    public void setDutyTimeTil(Time dutyTimeTil) {
      this.dutyTimeTil = dutyTimeTil;
    }

    public TsmKStaffRosterEntity.Duty getDuty() {
        return duty;
    }

    public void setDuty(TsmKStaffRosterEntity.Duty duty) {
        this.duty = duty;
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