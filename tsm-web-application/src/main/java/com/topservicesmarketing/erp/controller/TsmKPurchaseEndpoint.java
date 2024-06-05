package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKPurchaseDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKPurchaseService;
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
@RequestMapping("/purchase")
@Api(value = "TsmKPurchase API Endpoint", description = "TsmKPurchase API Endpoint")
public class TsmKPurchaseEndpoint {

    @Autowired
    TsmKPurchaseService tsmKPurchaseService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKPurchase")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKPurchaseDto> create(@RequestBody List<TsmKPurchaseDto> dto) {
      for (TsmKPurchaseDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKPurchaseService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKPurchase")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKPurchaseDto> update(@RequestBody List<TsmKPurchaseDto> dto) {
      for (TsmKPurchaseDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKPurchaseService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKPurchaseService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKPurchase")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKPurchaseDto> delete(@RequestBody List<TsmKPurchaseDto> dto) {
      for (TsmKPurchaseDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKPurchaseService.find(i.getReference());
          }
          i = tsmKPurchaseService.find(i.getId());
      }
      dto = tsmKPurchaseService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKPurchase")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKPurchaseDto find(@RequestBody TsmKPurchaseDto dto) {
      if (dto.getId() != null) {
          TsmKPurchaseDto that = tsmKPurchaseService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKPurchaseDto that = tsmKPurchaseService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKPurchase list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKPurchaseDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKPurchaseDto> dtoPage = tsmKPurchaseService.findAllByPurgedIsNullOrderByIdDesc(page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKPurchase list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKPurchaseDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKPurchaseDto TsmKPurchaseDto) {
      Page<TsmKPurchaseDto> dtoPage = tsmKPurchaseService.findByExampleOrderByIdDesc(TsmKPurchaseDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKPurchase list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKPurchaseDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKPurchaseDto TsmKPurchaseDto) throws ParseException {
      Page<TsmKPurchaseDto> dtoPage = tsmKPurchaseService.findByExampleOrderByIdDesc(TsmKPurchaseDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }
}