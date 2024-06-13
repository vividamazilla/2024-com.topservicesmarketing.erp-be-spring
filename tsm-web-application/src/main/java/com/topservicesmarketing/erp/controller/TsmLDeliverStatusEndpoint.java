package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLDeliverStatusDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;

import com.topservicesmarketing.erp.service.miscellaneous.TsmLDeliverStatusService;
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
@RequestMapping("/deliverStatus")
@Api(value = "TsmLDeliverStatus API Endpoint", description = "TsmLDeliverStatus API Endpoint")
public class TsmLDeliverStatusEndpoint {

      @Autowired
      TsmLDeliverStatusService tsmLDeliverStatusService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmLDeliverStatus")
      public List<TsmLDeliverStatusDto> create(@RequestBody List<TsmLDeliverStatusDto> dto) {
          for (TsmLDeliverStatusDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLDeliverStatusService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmLDeliverStatus")
      public List<TsmLDeliverStatusDto> update(@RequestBody List<TsmLDeliverStatusDto> dto) {
          for (TsmLDeliverStatusDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmLDeliverStatusService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLDeliverStatusService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmLDeliverStatus")
      public List<TsmLDeliverStatusDto> delete(@RequestBody List<TsmLDeliverStatusDto> dto) {
          for (TsmLDeliverStatusDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmLDeliverStatusService.find(i.getReference());
              }
              i = tsmLDeliverStatusService.find(i.getId());
          }
          dto = tsmLDeliverStatusService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmLDeliverStatus")
      public TsmLDeliverStatusDto find(@RequestBody TsmLDeliverStatusDto dto) {
          if (dto.getId() != null) {
              TsmLDeliverStatusDto that = tsmLDeliverStatusService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmLDeliverStatusDto that = tsmLDeliverStatusService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLDeliverStatus list")
      public Page<TsmLDeliverStatusDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
          Page<TsmLDeliverStatusDto> dtoPage = tsmLDeliverStatusService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLDeliverStatus list")
      public Page<TsmLDeliverStatusDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLDeliverStatusDto TsmLDeliverStatusDto) {
          Page<TsmLDeliverStatusDto> dtoPage = tsmLDeliverStatusService.findByExampleOrderByIdDesc(TsmLDeliverStatusDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLDeliverStatus list")
      public Page<TsmLDeliverStatusDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLDeliverStatusDto TsmLDeliverStatusDto) throws ParseException {
          Page<TsmLDeliverStatusDto> dtoPage = tsmLDeliverStatusService.findByExampleOrderByIdDesc(TsmLDeliverStatusDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}