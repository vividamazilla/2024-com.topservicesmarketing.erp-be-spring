package com.topservicesmarketing.erp.dto.kernal;

import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:11.
 */
public class TsmKClientDto {

    @NotNull
    private Integer id;
    private String reference;
    private String name;
    private TsmKUserDto salesFollowUp;
    private TsmKUserDto profile;
    private String contactEmail;
    private String contact;
    private String contactPerson;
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

    public TsmKUserDto getSalesFollowUp() {
        return salesFollowUp;
    }

    public void setSalesFollowUp(TsmKUserDto salesFollowUp) {
        this.salesFollowUp = salesFollowUp;
    }

    public TsmKUserDto getProfile() {
        return profile;
    }

    public void setProfile(TsmKUserDto profile) {
        this.profile = profile;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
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