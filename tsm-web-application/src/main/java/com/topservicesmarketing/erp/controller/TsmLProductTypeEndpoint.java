package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductTypeDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLProductTypeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

/**
 * Created by Tree.Yip on 11/06/2024 08:44:49.
 */
@RestController
@RequestMapping("/productType")
@Api(value = "TsmLProductType API Endpoint", description = "TsmLProductType API Endpoint")
public class TsmLProductTypeEndpoint {

      @Autowired
      TsmLProductTypeService tsmLProductTypeService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmLProductType")
      public List<TsmLProductTypeDto> create(@RequestBody List<TsmLProductTypeDto> dto) {
          for (TsmLProductTypeDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLProductTypeService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmLProductType")
      public List<TsmLProductTypeDto> update(@RequestBody List<TsmLProductTypeDto> dto) {
          for (TsmLProductTypeDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmLProductTypeService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLProductTypeService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmLProductType")
      public List<TsmLProductTypeDto> delete(@RequestBody List<TsmLProductTypeDto> dto) {
          for (TsmLProductTypeDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmLProductTypeService.find(i.getReference());
              }
              i = tsmLProductTypeService.find(i.getId());
          }
          dto = tsmLProductTypeService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmLProductType")
      public TsmLProductTypeDto find(@RequestBody TsmLProductTypeDto dto) {
          if (dto.getId() != null) {
              TsmLProductTypeDto that = tsmLProductTypeService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmLProductTypeDto that = tsmLProductTypeService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLProductType list")
      public Page<TsmLProductTypeDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
          Page<TsmLProductTypeDto> dtoPage = tsmLProductTypeService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLProductType list")
      public Page<TsmLProductTypeDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLProductTypeDto TsmLProductTypeDto) {
          Page<TsmLProductTypeDto> dtoPage = tsmLProductTypeService.findByExampleOrderByIdDesc(TsmLProductTypeDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLProductType list")
      public Page<TsmLProductTypeDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLProductTypeDto TsmLProductTypeDto) throws ParseException {
          Page<TsmLProductTypeDto> dtoPage = tsmLProductTypeService.findByExampleOrderByIdDesc(TsmLProductTypeDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}