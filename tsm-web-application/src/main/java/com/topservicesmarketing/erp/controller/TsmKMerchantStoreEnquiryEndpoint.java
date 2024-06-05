package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantStoreEnquiryDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantStoreEnquiryService;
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
@RequestMapping("/merchantStoreEnquiry")
@Api(value = "TsmKMerchantStoreEnquiry API Endpoint", description = "TsmKMerchantStoreEnquiry API Endpoint")
public class TsmKMerchantStoreEnquiryEndpoint {

    @Autowired
    TsmKMerchantStoreEnquiryService tsmKMerchantStoreEnquiryService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKMerchantStoreEnquiry")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantStoreEnquiryDto> create(@RequestBody List<TsmKMerchantStoreEnquiryDto> dto) {
      for (TsmKMerchantStoreEnquiryDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKMerchantStoreEnquiryService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKMerchantStoreEnquiry")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantStoreEnquiryDto> update(@RequestBody List<TsmKMerchantStoreEnquiryDto> dto) {
      for (TsmKMerchantStoreEnquiryDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKMerchantStoreEnquiryService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKMerchantStoreEnquiryService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKMerchantStoreEnquiry")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantStoreEnquiryDto> delete(@RequestBody List<TsmKMerchantStoreEnquiryDto> dto) {
      for (TsmKMerchantStoreEnquiryDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKMerchantStoreEnquiryService.find(i.getReference());
          }
          i = tsmKMerchantStoreEnquiryService.find(i.getId());
      }
      dto = tsmKMerchantStoreEnquiryService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKMerchantStoreEnquiry")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKMerchantStoreEnquiryDto find(@RequestBody TsmKMerchantStoreEnquiryDto dto) {
      if (dto.getId() != null) {
          TsmKMerchantStoreEnquiryDto that = tsmKMerchantStoreEnquiryService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKMerchantStoreEnquiryDto that = tsmKMerchantStoreEnquiryService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantStoreEnquiry list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantStoreEnquiryDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKMerchantStoreEnquiryDto> dtoPage = tsmKMerchantStoreEnquiryService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantStoreEnquiry list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantStoreEnquiryDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantStoreEnquiryDto TsmKMerchantStoreEnquiryDto) {
      Page<TsmKMerchantStoreEnquiryDto> dtoPage = tsmKMerchantStoreEnquiryService.findByExampleOrderByIdDesc(TsmKMerchantStoreEnquiryDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantStoreEnquiry list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantStoreEnquiryDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantStoreEnquiryDto TsmKMerchantStoreEnquiryDto) throws ParseException {
      Page<TsmKMerchantStoreEnquiryDto> dtoPage = tsmKMerchantStoreEnquiryService.findByExampleOrderByIdDesc(TsmKMerchantStoreEnquiryDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }
}