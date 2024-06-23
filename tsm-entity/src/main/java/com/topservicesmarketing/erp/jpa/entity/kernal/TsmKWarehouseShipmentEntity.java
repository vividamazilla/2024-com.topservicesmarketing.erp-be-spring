package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.*;
import java.util.List;
import java.util.Objects;

/**
 * Created by Tree.Yip on 19/06/2024 19:19:59.
 */
@Entity
@Table(name = "tsm_kWarehouseShipment")
public class TsmKWarehouseShipmentEntity {

    private Integer id;
    private String reference;
    private String documentNumber;
    private Date shipmentDate;
    private Integer lineCount;
    private TsmKStoreEntity store;
    private String store_Name;
    private Integer complete;
    private String altText;
    private Integer user;
    private List<TsmKWarehouseShipmentLineEntity> lines;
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
    @Column(name = "shipment_date")
    public Date getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(Date shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

    @Basic
    @Column(name = "line_count")
    public Integer getLineCount() {
        return lineCount;
    }

    public void setLineCount(Integer lineCount) {
        this.lineCount = lineCount;
    }

    @OneToOne
    @JoinColumn(name = "store")
    public TsmKStoreEntity getStore() {
        return store;
    }

    public void setStore(TsmKStoreEntity store) {
        this.store = store;
    }

    @Basic
    @Column(name = "store_name")
    public String getStore_Name() {
        return store_Name;
    }

    public void setStore_Name(String storeName) {
        this.store_Name = storeName;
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
            name = "tsm_kWarehouseShipmentLine",
            joinColumns = @JoinColumn(name = "shipment", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "id", referencedColumnName = "id"))
    public List<TsmKWarehouseShipmentLineEntity> getLines() {
        return lines;
    }

    public void setLines(List<TsmKWarehouseShipmentLineEntity> lines) {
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
        TsmKWarehouseShipmentEntity that = (TsmKWarehouseShipmentEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(documentNumber, that.documentNumber) &&
                Objects.equals(shipmentDate, that.shipmentDate) &&
                Objects.equals(lineCount, that.lineCount) &&
                Objects.equals(store, that.store) &&
                Objects.equals(store_Name, that.store_Name) &&
                Objects.equals(complete, that.complete) &&
                Objects.equals(altText, that.altText) &&
                Objects.equals(user, that.user) &&
                Objects.equals(lines, that.lines) &&
                Objects.equals(active, that.active) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, documentNumber, shipmentDate, lineCount, store, store_Name, complete, altText, user, active, lines, made, revised, purged);
    }
}