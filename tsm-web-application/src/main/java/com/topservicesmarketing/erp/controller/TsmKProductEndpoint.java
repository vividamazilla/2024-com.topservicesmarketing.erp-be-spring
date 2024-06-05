package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKProductService;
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
@RequestMapping("/product")
@Api(value = "TsmKProduct API Endpoint", description = "TsmKProduct API Endpoint")
public class TsmKProductEndpoint {

    @Autowired
    TsmKProductService tsmKProductService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKProduct")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKProductDto> create(@RequestBody List<TsmKProductDto> dto) {
      for (TsmKProductDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKProductService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKProduct")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKProductDto> update(@RequestBody List<TsmKProductDto> dto) {
      for (TsmKProductDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKProductService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKProductService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKProduct")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKProductDto> delete(@RequestBody List<TsmKProductDto> dto) {
      for (TsmKProductDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKProductService.find(i.getReference());
          }
          i = tsmKProductService.find(i.getId());
      }
      dto = tsmKProductService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKProduct")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKProductDto find(@RequestBody TsmKProductDto dto) {
      if (dto.getId() != null) {
          TsmKProductDto that = tsmKProductService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKProductDto that = tsmKProductService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKProduct list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKProductDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKProductDto> dtoPage = tsmKProductService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKProduct list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKProductDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductDto TsmKProductDto) {
      Page<TsmKProductDto> dtoPage = tsmKProductService.findByExampleOrderByIdDesc(TsmKProductDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKProduct list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKProductDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductDto TsmKProductDto) throws ParseException {
      Page<TsmKProductDto> dtoPage = tsmKProductService.findByExampleOrderByIdDesc(TsmKProductDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }
}