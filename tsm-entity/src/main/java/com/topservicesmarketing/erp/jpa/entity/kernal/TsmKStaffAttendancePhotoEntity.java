package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.Objects;

/**
 * Created by Tree.Yip on 03/11/2024 21:58:05.
 */
@Entity
@Table(name = "tsm_kStaffAttendancePhoto")
public class TsmKStaffAttendancePhotoEntity {

    private Integer id;
    private String reference;
    private Integer staffAttendance;
    private String photo;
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
    @Column(name = "staff_attendance")
    public Integer getStaffAttendance() {
        return staffAttendance;
    }

    public void setStaffAttendance(Integer staffAttendance) {
        this.staffAttendance = staffAttendance;
    }

    @Basic
    @Column(name = "photo")
    public String getPhoto() {
      return photo;
    }

    public void setPhoto(String photo) {
      this.photo = photo;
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
      TsmKStaffAttendancePhotoEntity that = (TsmKStaffAttendancePhotoEntity) o;
      return
              Objects.equals(id, that.id) &&
              Objects.equals(reference, that.reference) &&
              Objects.equals(staffAttendance, that.staffAttendance) &&
              Objects.equals(photo, that.photo) &&
              Objects.equals(made, that.made) &&
              Objects.equals(revised, that.revised) &&
              Objects.equals(purged, that.purged) &&
              true;
    }

    @Override
    public int hashCode() {
      return Objects.hash(id, reference, staffAttendance, photo, made, revised, purged);
    }
}