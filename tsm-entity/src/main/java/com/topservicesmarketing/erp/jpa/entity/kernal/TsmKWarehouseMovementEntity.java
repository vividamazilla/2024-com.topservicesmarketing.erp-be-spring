package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.*;
import java.util.List;
import java.util.Objects;

/**
 * Created by Tree.Yip on 19/06/2024 19:19:59.
 */
@Entity
@Table(name = "tsm_kWarehouseMovement")
public class TsmKWarehouseMovementEntity {

    private Integer id;
    private String reference;
    private String documentNumber;
    private Date movementDate;
    private Integer lineCount;
    private Integer complete;
    private String altText;
    private Integer user;
    private List<TsmKWarehouseMovementLineEntity> lines;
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
    @Column(name = "document_number")
    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    @Basic
    @Column(name = "movement_date")
    public Date getMovementDate() {
        return movementDate;
    }

    public void setMovementDate(Date movementDate) {
        this.movementDate = movementDate;
    }

    @Basic
    @Column(name = "line_count")
    public Integer getLineCount() {
        return lineCount;
    }

    public void setLineCount(Integer lineCount) {
        this.lineCount = lineCount;
    }

    @Basic
    @Column(name = "complete")
    public Integer getComplete() {
        return complete;
    }

    public void setComplete(Integer complete) {
        this.complete = complete;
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
    @Column(name = "user")
    public Integer getUser() {
        return user;
    }

    public void setUser(Integer user) {
        this.user = user;
    }

    @OneToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "tsm_kWarehouseMovementLine",
            joinColumns = @JoinColumn(name = "movement", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "id", referencedColumnName = "id"))
    public List<TsmKWarehouseMovementLineEntity> getLines() {
        return lines;
    }

    public void setLines(List<TsmKWarehouseMovementLineEntity> lines) {
        this.lines = lines;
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
        TsmKWarehouseMovementEntity that = (TsmKWarehouseMovementEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(documentNumber, that.documentNumber) &&
                Objects.equals(movementDate, that.movementDate) &&
                Objects.equals(lineCount, that.lineCount) &&
                Objects.equals(complete, that.complete) &&
                Objects.equals(altText, that.altText) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, documentNumber, movementDate, lineCount, complete, altText, active, made, revised, purged);
    }
}