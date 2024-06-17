package com.topservicesmarketing.erp.dto.xtras;

import com.topservicesmarketing.erp.jpa.entity.xtras.TsmXExceptionEntity;
import javax.validation.constraints.NotNull;
import org.modelmapper.ModelMapper;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public class TsmXExceptionDto {

    @NotNull
    private Integer id;
    private String reference;
    private TsmXExceptionEntity.Severity severity;
    private Integer code;
    private String message;
    private String localized;
    private String stacktrace;
    private String endpoint;
    private String header;
    private String query;
    private String dto;
    private String remote;
    private Integer purge;
    private List<String> hints;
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

    public TsmXExceptionEntity.Severity getSeverity() {
      return severity;
    }

    public void setSeverity(TsmXExceptionEntity.Severity severity) {
      this.severity = severity;
    }

    public Integer getCode() {
      return code;
    }

    public void setCode(Integer code) {
      this.code = code;
    }

    public String getMessage() {
      return message;
    }

    public void setMessage(String message) {
      this.message = message;
    }

    public String getLocalized() {
      return localized;
    }

    public void setLocalized(String localized) {
      this.localized = localized;
    }

    public String getStacktrace() {
      return stacktrace;
    }

    public void setStacktrace(String stacktrace) {
      this.stacktrace = stacktrace;
    }

    public String getEndpoint() {
      return endpoint;
    }

    public void setEndpoint(String endpoint) {
      this.endpoint = endpoint;
    }

    public String getHeader() {
      return header;
    }

    public void setHeader(String header) {
      this.header = header;
    }

    public String getQuery() {
      return query;
    }

    public void setQuery(String query) {
      this.query = query;
    }

    public String getDto() {
      return dto;
    }

    public void setDto(String dto) {
      this.dto = dto;
    }

    public String getRemote() {
      return remote;
    }

    public void setRemote(String remote) {
      this.remote = remote;
    }

    public Integer getPurge() {
      return purge;
    }

    public void setPurge(Integer purge) {
      this.purge = purge;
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

    public TsmXExceptionDto setHints(List<String> hints) {
        this.hints = hints;
        return this;
    }

    public TsmXExceptionDto setHint(String hint) {
        if (this.hints == null) {
            this.hints = new ArrayList<String>();
        }
        this.hints.add(hint);
        return this;
    }

    public TsmXExceptionTinyDto getTiny() {
        TsmXExceptionTinyDto tiny = new TsmXExceptionTinyDto();
        new ModelMapper().map(this, tiny);
        return tiny;
    }
}
