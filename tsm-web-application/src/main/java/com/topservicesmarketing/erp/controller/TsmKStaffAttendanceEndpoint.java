package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKStaffAttendanceDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKStaffAttendanceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

/**
 * Created by Tree.Yip on 24/04/2024 06:10:28.
 */
//@RestController
@RequestMapping("/staffAttendance")
@Api(value = "TsmKStaffAttendance API Endpoint", description = "TsmKStaffAttendance API Endpoint")
public class TsmKStaffAttendanceEndpoint {

    @Autowired
    TsmKStaffAttendanceService tsmKStaffAttendanceService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKStaffAttendance")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKStaffAttendanceDto> create(@RequestBody List<TsmKStaffAttendanceDto> dto) {
      for (TsmKStaffAttendanceDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKStaffAttendanceService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKStaffAttendance")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKStaffAttendanceDto> update(@RequestBody List<TsmKStaffAttendanceDto> dto) {
      for (TsmKStaffAttendanceDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKStaffAttendanceService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKStaffAttendanceService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKStaffAttendance")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKStaffAttendanceDto> delete(@RequestBody List<TsmKStaffAttendanceDto> dto) {
      for (TsmKStaffAttendanceDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKStaffAttendanceService.find(i.getReference());
          }
          i = tsmKStaffAttendanceService.find(i.getId());
      }
      dto = tsmKStaffAttendanceService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKStaffAttendance")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKStaffAttendanceDto find(@RequestBody TsmKStaffAttendanceDto dto) {
      if (dto.getId() != null) {
          TsmKStaffAttendanceDto that = tsmKStaffAttendanceService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKStaffAttendanceDto that = tsmKStaffAttendanceService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffAttendance list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKStaffAttendanceDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKStaffAttendanceDto> dtoPage = tsmKStaffAttendanceService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffAttendance list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKStaffAttendanceDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStaffAttendanceDto TsmKStaffAttendanceDto) {
      Page<TsmKStaffAttendanceDto> dtoPage = tsmKStaffAttendanceService.findByExampleOrderByIdDesc(TsmKStaffAttendanceDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffAttendance list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKStaffAttendanceDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStaffAttendanceDto TsmKStaffAttendanceDto) throws ParseException {
      Page<TsmKStaffAttendanceDto> dtoPage = tsmKStaffAttendanceService.findByExampleOrderByIdDesc(TsmKStaffAttendanceDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }
}