package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.Objects;

@Entity
@Table(name = "tsm_kCampaignProduct")
public class TsmKCampaignProductEntity {

    private Integer id;
    private String reference;
    private Integer campaign;
    private TsmKProductEntity product;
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

    @Basic
    @Column(name = "campaign")
    public Integer getCampaign() {
      return campaign;
    }

    public void setCampaign(Integer campaign) {
      this.campaign = campaign;
    }


    @OneToOne
    @JoinColumn(name = "product")
    public TsmKProductEntity getProduct() {
        return product;
    }

    public void setProduct(TsmKProductEntity product) {
        this.product = product;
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
      TsmKCampaignProductEntity that = (TsmKCampaignProductEntity) o;
      return
              Objects.equals(id, that.id) &&
                      Objects.equals(reference, that.reference) &&
                      Objects.equals(campaign, that.campaign) &&
                      Objects.equals(product, that.product) &&
                      Objects.equals(active, that.active) &&
                      Objects.equals(made, that.made) &&
                      Objects.equals(revised, that.revised) &&
                      Objects.equals(purged, that.purged) &&
                      true;
    }

    @Override
    public int hashCode() {
      return Objects.hash(id, reference, campaign, product, active, made, revised, purged);
    }
}
