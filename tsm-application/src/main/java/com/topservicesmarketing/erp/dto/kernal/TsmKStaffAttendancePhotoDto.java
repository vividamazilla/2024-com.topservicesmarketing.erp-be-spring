package com.topservicesmarketing.erp.dto.kernal;

import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 03/11/2024 22:02:27.
 */
public class TsmKStaffAttendancePhotoDto {

    @NotNull
    private Integer id;
    private String reference;
    private Integer StaffAttendance;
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

    public Integer getStaffAttendance() {
      return StaffAttendance;
    }

    public void setStaffAttendance(Integer StaffAttendance) {
      this.StaffAttendance = StaffAttendance;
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