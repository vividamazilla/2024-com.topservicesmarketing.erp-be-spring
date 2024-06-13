package com.topservicesmarketing.erp.jpa.entity.xtras;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.Objects;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
@Entity
@Table(name = "tsm_xException")
public class TsmXExceptionEntity {

    public enum Severity {
        MINOR , MAJOR ;
    }

    private Integer id;
    private String reference;
    private Severity severity;
    private String code;
    private String message;
    private String localized;
    private String stacktrace;
    private String endpoint;
    private String header;
    private String query;
    private String dto;
    private String remote;
    private Integer purge;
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

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", columnDefinition = "enum('MINOR','MAJOR')")
    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    @Basic
    @Column(name = "code")
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Basic
    @Column(name = "message")
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Basic
    @Column(name = "localized")
    public String getLocalized() {
        return localized;
    }

    public void setLocalized(String localized) {
        this.localized = localized;
    }

    @Basic
    @Column(name = "stacktrace")
    public String getStacktrace() {
        return stacktrace;
    }

    public void setStacktrace(String stacktrace) {
        this.stacktrace = stacktrace;
    }

    @Basic
    @Column(name = "endpoint")
    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    @Basic
    @Column(name = "header")
    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = header;
    }

    @Basic
    @Column(name = "query")
    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    @Basic
    @Column(name = "dto")
    public String getDto() {
        return dto;
    }

    public void setDto(String dto) {
        this.dto = dto;
    }

    @Basic
    @Column(name = "remote")
    public String getRemote() {
        return remote;
    }

    public void setRemote(String remote) {
        this.remote = remote;
    }

    @Basic
    @Column(name = "purge")
    public Integer getPurge() {
        return purge;
    }

    public void setPurge(Integer purge) {
        this.purge = purge;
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
        TsmXExceptionEntity that = (TsmXExceptionEntity) o;
        return
                Objects.equals(id, that.id) &&
                Objects.equals(reference, that.reference) &&
                severity == that.severity &&
                Objects.equals(code, that.code) &&
                Objects.equals(message, that.message) &&
                Objects.equals(localized, that.localized) &&
                Objects.equals(stacktrace, that.stacktrace) &&
                Objects.equals(endpoint, that.endpoint) &&
                Objects.equals(header, that.header) &&
                Objects.equals(query, that.query) &&
                Objects.equals(dto, that.dto) &&
                Objects.equals(remote, that.remote) &&
                Objects.equals(purge, that.purge) &&
                Objects.equals(made, that.made) &&
                Objects.equals(revised, that.revised) &&
                Objects.equals(purged, that.purged) &&
                true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, reference, severity, code, message, localized, stacktrace, endpoint, header, query, dto, remote, purge, made, revised, purged);
    }
}
