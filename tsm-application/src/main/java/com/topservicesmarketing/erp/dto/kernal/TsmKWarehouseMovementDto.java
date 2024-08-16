package com.topservicesmarketing.erp.dto.kernal;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.validation.constraints.NotNull;

/**
 * Created by Tree.Yip on 19/06/2024 19:19:32.
 */
public class TsmKWarehouseMovementDto {

    @NotNull
    private Integer id;
    private String reference;
    private String documentNumber;
    private Date movementDate;
    private Integer lineCount;
    private Integer complete;
    private String altText;
    private Integer user;
    private List<TsmKWarehouseMovementLineDto> lines;
    private List<TsmKWarehouseMovementLineDto> inLines;
    private List<TsmKWarehouseMovementLineDto> outLines;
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

    public Date getMovementDate() {
        return movementDate;
    }

    public void setMovementDate(Date movementDate) {
        this.movementDate = movementDate;
    }

    public Integer getLineCount() {
        return lineCount;
    }

    public void setLineCount(Integer lineCount) {
        this.lineCount = lineCount;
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

    public List<TsmKWarehouseMovementLineDto> getInLines() {
        return inLines;
    }

    public void setInLines(List<TsmKWarehouseMovementLineDto> inLines) {
        this.inLines = inLines;
    }

    public List<TsmKWarehouseMovementLineDto> getOutLines() {
        return outLines;
    }

    public void setOutLines(List<TsmKWarehouseMovementLineDto> outLines) {
        this.outLines = outLines;
    }

    public List<TsmKWarehouseMovementLineDto> getLines() {
        return lines;
    }

    public void setLines(List<TsmKWarehouseMovementLineDto> lines) {
        this.lines = lines;
        this.inLines = new ArrayList<>();
        this.outLines = new ArrayList<>();
        if (lines != null) for (TsmKWarehouseMovementLineDto dto: lines) {
            if (dto.getQuantityIn() != null && dto.getQuantityIn() > 0) {
                inLines.add(dto);
            } else if (dto.getQuantityOut() != null && dto.getQuantityOut() > 0) {
                outLines.add(dto);
            }
        }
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

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ"); // ISO 8601 format
        return "{"
                + "\"id\": " + id + ", "
                + "\"reference\": \"" + reference + "\", "
                + "\"documentNumber\": \"" + documentNumber + "\", "
                + "\"movementDate\": \"" + (movementDate != null ? sdf.format(movementDate) : null) + "\", "
                + "\"lineCount\": " + lineCount + ", "
                + "\"complete\": " + complete + ", "
                + "\"altText\": \"" + altText + "\", "
                + "\"user\": " + user + ", "
                + "\"lines\": " + toJsonArray(lines) + ", "
                + "\"outLines\": " + toJsonArray(outLines) + ", "
                + "\"inLines\": " + toJsonArray(inLines) + ", "
                + "\"active\": " + active + ", "
                + "\"made\": " + (made != null ? made : "null") + ", "
                + "\"revised\": " + (revised != null ? revised : "null") + ", "
                + "\"purged\": " + (purged != null ? purged : "null")
                + "}";
    }

    private String toJsonArray(List<TsmKWarehouseMovementLineDto> list) {
        if (list == null) return "null";
        return "[" + list.stream()
                .map(Object::toString)
                .collect(Collectors.joining(", ")) + "]";
    }
}