package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLCountryDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;

import com.topservicesmarketing.erp.service.miscellaneous.TsmLCountryService;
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
@RequestMapping("/country")
@Api(value = "TsmLCountry API Endpoint", description = "TsmLCountry API Endpoint")
public class TsmLCountryEndpoint {

      @Autowired
      TsmLCountryService tsmLCountryService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmLCountry")
      public List<TsmLCountryDto> create(@RequestBody List<TsmLCountryDto> dto) {
          for (TsmLCountryDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLCountryService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmLCountry")
      public List<TsmLCountryDto> update(@RequestBody List<TsmLCountryDto> dto) {
          for (TsmLCountryDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmLCountryService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLCountryService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmLCountry")
      public List<TsmLCountryDto> delete(@RequestBody List<TsmLCountryDto> dto) {
          for (TsmLCountryDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmLCountryService.find(i.getReference());
              }
              i = tsmLCountryService.find(i.getId());
          }
          dto = tsmLCountryService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmLCountry")
      public TsmLCountryDto find(@RequestBody TsmLCountryDto dto) {
          if (dto.getId() != null) {
              TsmLCountryDto that = tsmLCountryService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmLCountryDto that = tsmLCountryService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLCountry list")
      public Page<TsmLCountryDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
          Page<TsmLCountryDto> dtoPage = tsmLCountryService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLCountry list")
      public Page<TsmLCountryDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLCountryDto TsmLCountryDto) {
          Page<TsmLCountryDto> dtoPage = tsmLCountryService.findByExampleOrderByIdDesc(TsmLCountryDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLCountry list")
      public Page<TsmLCountryDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLCountryDto TsmLCountryDto) throws ParseException {
          Page<TsmLCountryDto> dtoPage = tsmLCountryService.findByExampleOrderByIdDesc(TsmLCountryDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}