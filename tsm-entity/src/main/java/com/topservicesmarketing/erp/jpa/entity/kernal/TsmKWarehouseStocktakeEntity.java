package com.topservicesmarketing.erp.jpa.entity.kernal;

import javax.persistence.*;
import java.sql.*;
import java.util.List;
import java.util.Objects;

/**
 * Created by Tree.Yip on 19/06/2024 19:19:59.
 */
@Entity
@Table(name = "tsm_kWarehouseStocktake")
public class TsmKWarehouseStocktakeEntity {

    private Integer id;
    private String reference;
    private String documentNumber;
    private Date stocktakeDate;
    private Integer lineCount;
    private TsmKWarehouseEntity warehouse;
    private String warehouse_Name;
    private Integer complete;
    private String altText;
    private Integer user;
    private Integer active;
    private List<TsmKWarehouseStocktakeLineEntity> lines;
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
    @Column(name = "stocktake_date")
    public Date getStocktakeDate() {
        return stocktakeDate;
    }

    public void setStocktakeDate(Date stocktakeDate) {
        this.stocktakeDate = stocktakeDate;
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
    @JoinColumn(name = "warehouse")
    public TsmKWarehouseEntity getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(TsmKWarehouseEntity warehouse) {
        this.warehouse = warehouse;
    }

    @Basic
    @Column(name = "warehouse_name")
    public String getWarehouse_Name() {
        return warehouse_Name;
    }

    public void setWarehouse_Name(String warehouseName) {
        this.warehouse_Name = warehouseName;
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

    @Basic
    @Column(name = "active")
    public Integer getActive() {
        return active;
    }

    public void setActive(Integer active) {
        this.active = active;
    }

    @OneToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "tsm_kWarehouseStocktakeLine",
            joinColumns = @JoinColumn(name = "stocktake", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "id", referencedColumnName = "id"))
    public List<TsmKWarehouseStocktakeLineEntity> getLines() {
        return lines;
    }

    public void setLines(List<TsmKWarehouseStocktakeLineEntity> lines) {
        this.lines = lines;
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
        TsmKWarehouseStocktakeEntity that = (TsmKWarehouseStocktakeEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                Objects.equals(documentNumber, that.documentNumber) &&
                Objects.equals(stocktakeDate, that.stocktakeDate) &&
                Objects.equals(lineCount, that.lineCount) &&
                Objects.equals(warehouse, that.warehouse) &&
                Objects.equals(warehouse_Name, that.warehouse_Name) &&
                Objects.equals(complete, that.complete) &&
                Objects.equals(altText, that.altText) &&
                Objects.equals(user, that.user) &&
                Objects.equals(active, that.active) &&
                Objects.equals(lines, that.lines) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, documentNumber, stocktakeDate, lineCount, warehouse, warehouse_Name, complete, altText, lines, user, active, made, revised, purged);
    }
}