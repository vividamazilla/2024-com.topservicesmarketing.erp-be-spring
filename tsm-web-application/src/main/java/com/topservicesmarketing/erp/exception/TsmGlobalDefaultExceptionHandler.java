package com.topservicesmarketing.erp.exception;

import com.topservicesmarketing.erp.dto.xtras.TsmXExceptionDto;
import com.topservicesmarketing.erp.dto.xtras.TsmXExceptionTinyDto;
import com.topservicesmarketing.erp.jpa.entity.xtras.TsmXExceptionEntity;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.topservicesmarketing.erp.service.xtras.TsmXExceptionService;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import javax.servlet.http.HttpServletRequest;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
@ControllerAdvice
public class TsmGlobalDefaultExceptionHandler {

//    @Autowired
//    TsmXExceptionService tsmXExceptionService;
//
//    @Autowired
//    @Value("#{tsmExceptionDatabase}")
//    private Boolean tsmExceptionDatabase;
//
//    @Autowired
//    @Value("#{tsmException2Frontend}")
//    private Boolean tsmException2Frontend;
//
//    @ExceptionHandler(TsmException.class)
//    @ResponseStatus(HttpStatus.BAD_REQUEST)
//    public @ResponseBody
//    TsmXExceptionTinyDto handleException(HttpServletRequest request, TsmException ex) {
//        ex.printStackTrace();
//        TsmXExceptionDto response = new TsmXExceptionDto();
//        response.setSeverity(TsmXExceptionEntity.Severity.MINOR);
//        response.setCode(ex.getCode() != null ? ex.getCode() : TsmErrors.TSM_INTERNAL_SERVER_ERROR.getCode());
//        response.setMessage(ex.getMessage());
//        response.setLocalized(ex.getLocalizedMessage());
//        response.setStacktrace(ExceptionUtils.getStackTrace(ex));
//        response.setEndpoint(request.getServletPath());
//        response.setHeader(request.getHeader("Authorization"));
//        response.setQuery(request.getQueryString());
//        response.setRemote((request.getHeader("X-FORWARDED-FOR") != null && request.getHeader("X-FORWARDED-FOR").length() > 0) ? request.getHeader("X-FORWARDED-FOR") : request.getRemoteAddr());
//        response.setHints(ex.getHints());
//
//        try {
//            response.setDto(new ObjectMapper().writeValueAsString(ex.getDto()));
//            response = tsmXExceptionService.save(response);
//            response = tsmXExceptionService.findOne(response.getId());
//        } catch (Exception ignore) {}
//
//        if (tsmException2Frontend) throw ex;
//        return response.getTiny();
//    }
//
//    @ExceptionHandler(AccessDeniedException.class)
//    @ResponseStatus(HttpStatus.FORBIDDEN)
//    public @ResponseBody
//    TsmXExceptionTinyDto handleException(HttpServletRequest request, AccessDeniedException ex) {
//        ex.printStackTrace();
//        TsmXExceptionDto response = new TsmXExceptionDto();
//        response.setSeverity(TsmXExceptionEntity.Severity.MAJOR);
//        response.setCode(TsmErrors.TSM_ACCESS_IS_DENIED.getCode());
//        response.setMessage(TsmErrors.TSM_ACCESS_IS_DENIED.name());
//        response.setLocalized(TsmErrors.TSM_ACCESS_IS_DENIED.name());
//        response.setStacktrace(ExceptionUtils.getStackTrace(ex));
//        response.setEndpoint(request.getServletPath());
//        response.setHeader(request.getHeader("Authorization"));
//        response.setQuery(request.getQueryString());
//        response.setRemote((request.getHeader("X-FORWARDED-FOR") != null && request.getHeader("X-FORWARDED-FOR").length() > 0) ? request.getHeader("X-FORWARDED-FOR") : request.getRemoteAddr());
//
//        if (tsmExceptionDatabase) {
//            try {
//                response = tsmXExceptionService.save(response);
//                response = tsmXExceptionService.findOne(response.getId());
//            } catch (Exception ignore) {}
//        }
//        return response.getTiny();
//    }
//
//    @ExceptionHandler(Exception.class)
//    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
//    public @ResponseBody
//    TsmXExceptionTinyDto handleException(HttpServletRequest request, Exception ex) {
//        ex.printStackTrace();
//        TsmXExceptionDto response = new TsmXExceptionDto();
//        response.setSeverity(TsmXExceptionEntity.Severity.MAJOR);
//        response.setCode(TsmErrors.TSM_INTERNAL_SERVER_ERROR.getCode());
//        response.setMessage(ex.getMessage());
//        response.setLocalized(ex.getLocalizedMessage());
//        response.setStacktrace(ExceptionUtils.getStackTrace(ex));
//        response.setEndpoint(request.getServletPath());
//        response.setHeader(request.getHeader("Authorization"));
//        response.setQuery(request.getQueryString());
//        response.setRemote((request.getHeader("X-FORWARDED-FOR") != null && request.getHeader("X-FORWARDED-FOR").length() > 0) ? request.getHeader("X-FORWARDED-FOR") : request.getRemoteAddr());
//
//        if (tsmExceptionDatabase) {
//            try {
//                response = tsmXExceptionService.save(response);
//                response = tsmXExceptionService.findOne(response.getId());
//            } catch (Exception ignore) {}
//        }
//
//        TsmException vex = new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//        if (tsmException2Frontend) throw vex;
//        return response.getTiny();
//    }
}
