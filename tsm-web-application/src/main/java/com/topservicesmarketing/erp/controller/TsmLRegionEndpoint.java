package com.topservicesmarketing.erp.controller;


import com.topservicesmarketing.erp.dto.miscellaneous.TsmLRegionDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLRegionService;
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
@RequestMapping("/region")
@Api(value = "TsmLRegion API Endpoint", description = "TsmLRegion API Endpoint")
public class TsmLRegionEndpoint {

      @Autowired
      TsmLRegionService tsmLRegionService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmLRegion")
      public List<TsmLRegionDto> create(@RequestBody List<TsmLRegionDto> dto) {
          for (TsmLRegionDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLRegionService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmLRegion")
      public List<TsmLRegionDto> update(@RequestBody List<TsmLRegionDto> dto) {
          for (TsmLRegionDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmLRegionService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLRegionService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmLRegion")
      public List<TsmLRegionDto> delete(@RequestBody List<TsmLRegionDto> dto) {
          for (TsmLRegionDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmLRegionService.find(i.getReference());
              }
              i = tsmLRegionService.find(i.getId());
          }
          dto = tsmLRegionService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmLRegion")
      public TsmLRegionDto find(@RequestBody TsmLRegionDto dto) {
          if (dto.getId() != null) {
              TsmLRegionDto that = tsmLRegionService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmLRegionDto that = tsmLRegionService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLRegion list")
      public Page<TsmLRegionDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
          Page<TsmLRegionDto> dtoPage = tsmLRegionService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLRegion list")
      public Page<TsmLRegionDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLRegionDto TsmLRegionDto) {
          Page<TsmLRegionDto> dtoPage = tsmLRegionService.findByExampleOrderByIdDesc(TsmLRegionDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLRegion list")
      public Page<TsmLRegionDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLRegionDto TsmLRegionDto) throws ParseException {
          Page<TsmLRegionDto> dtoPage = tsmLRegionService.findByExampleOrderByIdDesc(TsmLRegionDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}