package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKPurchaseProductDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKPurchaseProductService;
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
@RequestMapping("/purchaseProduct")
@Api(value = "TsmKPurchaseProduct API Endpoint", description = "TsmKPurchaseProduct API Endpoint")
public class TsmKPurchaseProductEndpoint {

    @Autowired
    TsmKPurchaseProductService tsmKPurchaseProductService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKPurchaseProduct")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKPurchaseProductDto> create(@RequestBody List<TsmKPurchaseProductDto> dto) {
      for (TsmKPurchaseProductDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKPurchaseProductService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKPurchaseProduct")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKPurchaseProductDto> update(@RequestBody List<TsmKPurchaseProductDto> dto) {
      for (TsmKPurchaseProductDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKPurchaseProductService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKPurchaseProductService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKPurchaseProduct")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKPurchaseProductDto> delete(@RequestBody List<TsmKPurchaseProductDto> dto) {
      for (TsmKPurchaseProductDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKPurchaseProductService.find(i.getReference());
          }
          i = tsmKPurchaseProductService.find(i.getId());
      }
      dto = tsmKPurchaseProductService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKPurchaseProduct")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKPurchaseProductDto find(@RequestBody TsmKPurchaseProductDto dto) {
      if (dto.getId() != null) {
          TsmKPurchaseProductDto that = tsmKPurchaseProductService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKPurchaseProductDto that = tsmKPurchaseProductService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKPurchaseProduct list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKPurchaseProductDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKPurchaseProductDto> dtoPage = tsmKPurchaseProductService.findAllByPurgedIsNullOrderByIdDesc(page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKPurchaseProduct list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKPurchaseProductDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKPurchaseProductDto TsmKPurchaseProductDto) {
      Page<TsmKPurchaseProductDto> dtoPage = tsmKPurchaseProductService.findByExampleOrderByIdDesc(TsmKPurchaseProductDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKPurchaseProduct list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKPurchaseProductDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKPurchaseProductDto TsmKPurchaseProductDto) throws ParseException {
      Page<TsmKPurchaseProductDto> dtoPage = tsmKPurchaseProductService.findByExampleOrderByIdDesc(TsmKPurchaseProductDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }
}