package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Objects;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:26.
 */
@Entity
@Table(name = "tsm_kStaffRoster")
public class TsmKStaffRosterEntity {

    public enum Duty {
        PROMOTION , SETUP_DISPLAY ;
    }

    private Integer id;
    private String reference;
    private TsmKUserEntity user;
    private TsmKCampaignEntity campaign;
    private TsmKCampaignZoneEntity campaignZone;
    private Date dutyDate;
    private Time dutyTimeFrom;
    private Time dutyTimeTil;
    private Duty duty;
    private Integer active;
    private Timestamp made;
    private Timestamp revised;
    private Timestamp purged;
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    public Integer getId() {
      return id;
    }

    public void setId(Integer id) {
      this.id = id;
    }

    @Basic
    @Column(name = "reference")
    public String getReference() {
      return reference;
    }

    public void setReference(String reference) {
      this.reference = reference;
    }

    @OneToOne
    @JoinColumn(name = "user")
    public TsmKUserEntity getUser() {
      return user;
    }

    public void setUser(TsmKUserEntity user) {
      this.user = user;
    }

    @OneToOne
    @JoinColumn(name = "campaign")
    public TsmKCampaignEntity getCampaign() {
      return campaign;
    }

    public void setCampaign(TsmKCampaignEntity campaign) {
      this.campaign = campaign;
    }

    @OneToOne
    @JoinColumn(name = "campaign_zone")
    public TsmKCampaignZoneEntity getCampaignZone() {
      return campaignZone;
    }

    public void setCampaignZone(TsmKCampaignZoneEntity campaignZone) {
      this.campaignZone = campaignZone;
    }

    @Basic
    @Column(name = "duty_date")
    public Date getDutyDate() {
      return dutyDate;
    }

    public void setDutyDate(Date dutyDate) {
      this.dutyDate = dutyDate;
    }

    @Basic
    @Column(name = "duty_time_from")
    public Time getDutyTimeFrom() {
      return dutyTimeFrom;
    }

    public void setDutyTimeFrom(Time dutyTimeFrom) {
      this.dutyTimeFrom = dutyTimeFrom;
    }

    @Basic
    @Column(name = "duty_time_til")
    public Time getDutyTimeTil() {
      return dutyTimeTil;
    }

    public void setDutyTimeTil(Time dutyTimeTil) {
      this.dutyTimeTil = dutyTimeTil;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "duty", columnDefinition = "enum('PROMOTION','SETUP_DISPLAY')")
    public Duty getDuty() {
        return duty;
    }

    public void setDuty(Duty duty) {
        this.duty = duty;
    }

    @Basic
    @Column(name = "active")
    public Integer getActive() {
      return active;
    }

    public void setActive(Integer active) {
      this.active = active;
    }

    @Basic
    @Column(name = "made")
    public Timestamp getMade() {
      return made;
    }

    public void setMade(Timestamp made) {
      this.made = made;
    }

    @Basic
    @Column(name = "revised")
    public Timestamp getRevised() {
      return revised;
    }

    public void setRevised(Timestamp revised) {
      this.revised = revised;
    }

    @Basic
    @Column(name = "purged")
    public Timestamp getPurged() {
      return purged;
    }

    public void setPurged(Timestamp purged) {
      this.purged = purged;
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      TsmKStaffRosterEntity that = (TsmKStaffRosterEntity) o;
      return
              Objects.equals(id, that.id) &&
              Objects.equals(reference, that.reference) &&
              Objects.equals(user, that.user) &&
              Objects.equals(campaign, that.campaign) &&
              Objects.equals(campaignZone, that.campaignZone) &&
              Objects.equals(dutyDate, that.dutyDate) &&
              Objects.equals(dutyTimeFrom, that.dutyTimeFrom) &&
              Objects.equals(dutyTimeTil, that.dutyTimeTil) &&
              Objects.equals(active, that.active) &&
              Objects.equals(made, that.made) &&
              Objects.equals(revised, that.revised) &&
              Objects.equals(purged, that.purged) &&
              true;
    }

    @Override
    public int hashCode() {
      return Objects.hash(id, reference, user, campaign, campaignZone, dutyDate, dutyTimeFrom, dutyTimeTil, active, made, revised, purged);
    }
}