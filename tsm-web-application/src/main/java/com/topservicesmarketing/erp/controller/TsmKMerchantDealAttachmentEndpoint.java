package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDealAttachmentDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantDealAttachmentService;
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
@RequestMapping("/merchantDealAttachment")
@Api(value = "TsmKMerchantDealAttachment API Endpoint", description = "TsmKMerchantDealAttachment API Endpoint")
public class TsmKMerchantDealAttachmentEndpoint {

    @Autowired
    TsmKMerchantDealAttachmentService tsmKMerchantDealAttachmentService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKMerchantDealAttachment")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantDealAttachmentDto> create(@RequestBody List<TsmKMerchantDealAttachmentDto> dto) {
      for (TsmKMerchantDealAttachmentDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKMerchantDealAttachmentService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKMerchantDealAttachment")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantDealAttachmentDto> update(@RequestBody List<TsmKMerchantDealAttachmentDto> dto) {
      for (TsmKMerchantDealAttachmentDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKMerchantDealAttachmentService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKMerchantDealAttachmentService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKMerchantDealAttachment")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantDealAttachmentDto> delete(@RequestBody List<TsmKMerchantDealAttachmentDto> dto) {
      for (TsmKMerchantDealAttachmentDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKMerchantDealAttachmentService.find(i.getReference());
          }
          i = tsmKMerchantDealAttachmentService.find(i.getId());
      }
      dto = tsmKMerchantDealAttachmentService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKMerchantDealAttachment")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKMerchantDealAttachmentDto find(@RequestBody TsmKMerchantDealAttachmentDto dto) {
      if (dto.getId() != null) {
          TsmKMerchantDealAttachmentDto that = tsmKMerchantDealAttachmentService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKMerchantDealAttachmentDto that = tsmKMerchantDealAttachmentService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantDealAttachment list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantDealAttachmentDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKMerchantDealAttachmentDto> dtoPage = tsmKMerchantDealAttachmentService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantDealAttachment list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantDealAttachmentDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDealAttachmentDto TsmKMerchantDealAttachmentDto) {
      Page<TsmKMerchantDealAttachmentDto> dtoPage = tsmKMerchantDealAttachmentService.findByExampleOrderByIdDesc(TsmKMerchantDealAttachmentDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantDealAttachment list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantDealAttachmentDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDealAttachmentDto TsmKMerchantDealAttachmentDto) throws ParseException {
      Page<TsmKMerchantDealAttachmentDto> dtoPage = tsmKMerchantDealAttachmentService.findByExampleOrderByIdDesc(TsmKMerchantDealAttachmentDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }
}