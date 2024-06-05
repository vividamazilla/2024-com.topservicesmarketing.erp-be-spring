package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKDealAttachmentDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKDealAttachmentService;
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
@RequestMapping("/dealAttachment")
@Api(value = "TsmKDealAttachment API Endpoint", description = "TsmKDealAttachment API Endpoint")
public class TsmKDealAttachmentEndpoint {

    @Autowired
    TsmKDealAttachmentService tsmKDealAttachmentService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKDealAttachment")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKDealAttachmentDto> create(@RequestBody List<TsmKDealAttachmentDto> dto) {
      for (TsmKDealAttachmentDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKDealAttachmentService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKDealAttachment")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKDealAttachmentDto> update(@RequestBody List<TsmKDealAttachmentDto> dto) {
      for (TsmKDealAttachmentDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKDealAttachmentService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKDealAttachmentService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKDealAttachment")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKDealAttachmentDto> delete(@RequestBody List<TsmKDealAttachmentDto> dto) {
      for (TsmKDealAttachmentDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKDealAttachmentService.find(i.getReference());
          }
          i = tsmKDealAttachmentService.find(i.getId());
      }
      dto = tsmKDealAttachmentService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKDealAttachment")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKDealAttachmentDto find(@RequestBody TsmKDealAttachmentDto dto) {
      if (dto.getId() != null) {
          TsmKDealAttachmentDto that = tsmKDealAttachmentService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKDealAttachmentDto that = tsmKDealAttachmentService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKDealAttachment list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKDealAttachmentDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKDealAttachmentDto> dtoPage = tsmKDealAttachmentService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKDealAttachment list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKDealAttachmentDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKDealAttachmentDto TsmKDealAttachmentDto) {
      Page<TsmKDealAttachmentDto> dtoPage = tsmKDealAttachmentService.findByExampleOrderByIdDesc(TsmKDealAttachmentDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKDealAttachment list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKDealAttachmentDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKDealAttachmentDto TsmKDealAttachmentDto) throws ParseException {
      Page<TsmKDealAttachmentDto> dtoPage = tsmKDealAttachmentService.findByExampleOrderByIdDesc(TsmKDealAttachmentDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }
}