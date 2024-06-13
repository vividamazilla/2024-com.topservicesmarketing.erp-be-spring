package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLPaymentStatusDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLPaymentStatusService;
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
@RequestMapping("/paymentStatus")
@Api(value = "TsmLPaymentStatus API Endpoint", description = "TsmLPaymentStatus API Endpoint")
public class TsmLPaymentStatusEndpoint {

      @Autowired
      TsmLPaymentStatusService tsmLPaymentStatusService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmLPaymentStatus")
      public List<TsmLPaymentStatusDto> create(@RequestBody List<TsmLPaymentStatusDto> dto) {
          for (TsmLPaymentStatusDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLPaymentStatusService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmLPaymentStatus")
      public List<TsmLPaymentStatusDto> update(@RequestBody List<TsmLPaymentStatusDto> dto) {
          for (TsmLPaymentStatusDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmLPaymentStatusService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLPaymentStatusService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmLPaymentStatus")
      public List<TsmLPaymentStatusDto> delete(@RequestBody List<TsmLPaymentStatusDto> dto) {
          for (TsmLPaymentStatusDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmLPaymentStatusService.find(i.getReference());
              }
              i = tsmLPaymentStatusService.find(i.getId());
          }
          dto = tsmLPaymentStatusService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmLPaymentStatus")
      public TsmLPaymentStatusDto find(@RequestBody TsmLPaymentStatusDto dto) {
          if (dto.getId() != null) {
              TsmLPaymentStatusDto that = tsmLPaymentStatusService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmLPaymentStatusDto that = tsmLPaymentStatusService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLPaymentStatus list")
      public Page<TsmLPaymentStatusDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
          Page<TsmLPaymentStatusDto> dtoPage = tsmLPaymentStatusService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLPaymentStatus list")
      public Page<TsmLPaymentStatusDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLPaymentStatusDto TsmLPaymentStatusDto) {
          Page<TsmLPaymentStatusDto> dtoPage = tsmLPaymentStatusService.findByExampleOrderByIdDesc(TsmLPaymentStatusDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLPaymentStatus list")
      public Page<TsmLPaymentStatusDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLPaymentStatusDto TsmLPaymentStatusDto) throws ParseException {
          Page<TsmLPaymentStatusDto> dtoPage = tsmLPaymentStatusService.findByExampleOrderByIdDesc(TsmLPaymentStatusDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}