package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantStoreDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantStoreService;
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
@RequestMapping("/merchantStore")
@Api(value = "TsmKMerchantStore API Endpoint", description = "TsmKMerchantStore API Endpoint")
public class TsmKMerchantStoreEndpoint {

    @Autowired
    TsmKMerchantStoreService tsmKMerchantStoreService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKMerchantStore")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantStoreDto> create(@RequestBody List<TsmKMerchantStoreDto> dto) {
      for (TsmKMerchantStoreDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKMerchantStoreService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKMerchantStore")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantStoreDto> update(@RequestBody List<TsmKMerchantStoreDto> dto) {
      for (TsmKMerchantStoreDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKMerchantStoreService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKMerchantStoreService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKMerchantStore")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantStoreDto> delete(@RequestBody List<TsmKMerchantStoreDto> dto) {
      for (TsmKMerchantStoreDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKMerchantStoreService.find(i.getReference());
          }
          i = tsmKMerchantStoreService.find(i.getId());
      }
      dto = tsmKMerchantStoreService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKMerchantStore")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKMerchantStoreDto find(@RequestBody TsmKMerchantStoreDto dto) {
      if (dto.getId() != null) {
          TsmKMerchantStoreDto that = tsmKMerchantStoreService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKMerchantStoreDto that = tsmKMerchantStoreService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantStore list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantStoreDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKMerchantStoreDto> dtoPage = tsmKMerchantStoreService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantStore list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantStoreDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantStoreDto TsmKMerchantStoreDto) {
      Page<TsmKMerchantStoreDto> dtoPage = tsmKMerchantStoreService.findByExampleOrderByIdDesc(TsmKMerchantStoreDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantStore list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantStoreDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantStoreDto TsmKMerchantStoreDto) throws ParseException {
      Page<TsmKMerchantStoreDto> dtoPage = tsmKMerchantStoreService.findByExampleOrderByIdDesc(TsmKMerchantStoreDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }
}