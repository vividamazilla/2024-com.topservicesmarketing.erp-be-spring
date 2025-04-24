package com.topservicesmarketing.erp.jpa.entity.kernal;

import com.topservicesmarketing.erp.jpa.entity.security.TsmKUserVisitable;
import com.topservicesmarketing.erp.jpa.entity.security.TsmKUserVisitor;

import javax.persistence.*;
import java.sql.*;
import java.util.Objects;

/**
 * Created by Tree.Yip on 24/04/2024 06:05:45.
 */
@Entity
@Table(name = "tsm_kUser")
public class TsmKUserEntity implements TsmKUserVisitable {

    public enum Identity {
        ADMIN, CLIENT , STAFF, SALES, PROMOTER, DRIVER, WAREHOUSE, FM;
    }

    private Integer id;
    private String reference;
    private String identifier;
    private String password;
    private Identity identity;
    private TsmKClientEntity client;
    private String name;
    private String email;
    private String contact;
    private Timestamp employedSince;
    private String locale;
    private Integer avatar;
    private Integer activated;
    private String altText;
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
    @Column(name = "identifier")
    public String getIdentifier() {
      return identifier;
    }

    public void setIdentifier(String identifier) {
      this.identifier = identifier;
    }

    @Basic
    @Column(name = "password")
    public String getPassword() {
      return password;
    }

    public void setPassword(String password) {
      this.password = password;
    }

    @Enumerated(EnumType.STRING)
    @Column(name = "identity", columnDefinition = "enum('ADMIN','CLIENT','STAFF','SALES','PROMOTER','DRIVER','WAREHOUSE','FM')")
    public Identity getIdentity() {
      return identity;
    }

    public void setIdentity(Identity identity) {
      this.identity = identity;
    }

    @OneToOne
    @JoinColumn(name = "client")
    public TsmKClientEntity getClient() {
      return client;
    }

    public void setClient(TsmKClientEntity client) {
      this.client = client;
    }

    @Basic
    @Column(name = "name")
    public String getName() {
      return name;
    }

    public void setName(String name) {
      this.name = name;
    }

    @Basic
    @Column(name = "email")
    public String getEmail() {
      return email;
    }

    public void setEmail(String email) {
      this.email = email;
    }

    @Basic
    @Column(name = "contact")
    public String getContact() {
      return contact;
    }

    public void setContact(String contact) {
      this.contact = contact;
    }

    @Basic
    @Column(name = "employed_since")
    public Timestamp getEmployedSince() {
      return employedSince;
    }

    public void setEmployedSince(Timestamp employedSince) {
      this.employedSince = employedSince;
    }

    @Basic
    @Column(name = "locale")
    public String getLocale() {
      return locale;
    }

    public void setLocale(String locale) {
      this.locale = locale;
    }

    @Basic
    @Column(name = "avatar")
    public Integer getAvatar() {
      return avatar;
    }

    public void setAvatar(Integer avatar) {
      this.avatar = avatar;
    }

    @Basic
    @Column(name = "activated")
    public Integer getActivated() {
      return activated;
    }

    public void setActivated(Integer activated) {
      this.activated = activated;
    }

    @Basic
    @Column(name = "alt_text")
    public String getAltText() {
      return altText;
    }

    public void setAltText(String altText) {
      this.altText = altText;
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
    public <R, E extends Throwable> R accept(TsmKUserVisitor<R, E> visitor) throws E {
      return visitor.visit(this);
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      TsmKUserEntity that = (TsmKUserEntity) o;
      return
              Objects.equals(id, that.id) &&
              Objects.equals(reference, that.reference) &&
              Objects.equals(identifier, that.identifier) &&
              Objects.equals(password, that.password) &&
              identity == that.identity &&
              Objects.equals(client, that.client) &&
              Objects.equals(name, that.name) &&
              Objects.equals(email, that.email) &&
              Objects.equals(contact, that.contact) &&
              Objects.equals(employedSince, that.employedSince) &&
              Objects.equals(locale, that.locale) &&
              Objects.equals(avatar, that.avatar) &&
              Objects.equals(activated, that.activated) &&
              Objects.equals(altText, that.altText) &&
              Objects.equals(active, that.active) &&
              Objects.equals(made, that.made) &&
              Objects.equals(revised, that.revised) &&
              Objects.equals(purged, that.purged) &&
              true;
}

    @Override
    public int hashCode() {
      return Objects.hash(id, reference, identifier, password, identity, client, name, email, contact, employedSince, locale, avatar, activated, altText, active, made, revised, purged);
    }
}