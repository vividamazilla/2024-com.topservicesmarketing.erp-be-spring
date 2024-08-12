package com.topservicesmarketing.erp.dto.kernal;

import java.sql.Date;
import java.util.List;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 19/06/2024 19:19:32.
 */
public class TsmKWarehouseStocktakeDto {

    @NotNull
    private Integer id;
    private String reference;
    private String documentNumber;
    private Date stocktakeDate;
    private Integer lineCount;
    private TsmKWarehouseDto warehouse;
    private String warehouse_Name;
    private List<TsmKWarehouseStocktakeLineDto> lines;
    private Integer complete;
    private String altText;
    private Integer user;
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

    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public Date getStocktakeDate() {
        return stocktakeDate;
    }

    public void setStocktakeDate(Date stocktakeDate) {
        this.stocktakeDate = stocktakeDate;
    }

    public Integer getLineCount() {
        return lineCount;
    }

    public void setLineCount(Integer lineCount) {
        this.lineCount = lineCount;
    }

    public TsmKWarehouseDto getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(TsmKWarehouseDto warehouse) {
        this.warehouse = warehouse;
    }

    public String getWarehouse_Name() {
        return warehouse_Name;
    }

    public void setWarehouse_Name(String warehouse_Name) {
        this.warehouse_Name = warehouse_Name;
    }

    public List<TsmKWarehouseStocktakeLineDto> getLines() {
        return lines;
    }

    public void setLines(List<TsmKWarehouseStocktakeLineDto> lines) {
        this.lines = lines;
    }

    public Integer getComplete() {
        return complete;
    }

    public void setComplete(Integer complete) {
        this.complete = complete;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
    }

    public Integer getUser() {
        return user;
    }

    public void setUser(Integer user) {
        this.user = user;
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