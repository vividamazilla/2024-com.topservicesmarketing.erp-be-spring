package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.xtras.TsmXExceptionDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.xtras.TsmXExceptionService;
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
@RequestMapping("/exception")
@Api(value = "TsmXException API Endpoint", description = "TsmXException API Endpoint")
public class TsmXExceptionEndpoint {

      @Autowired
      TsmXExceptionService tsmXExceptionService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmXException")
      public List<TsmXExceptionDto> create(@RequestBody List<TsmXExceptionDto> dto) {
          for (TsmXExceptionDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmXExceptionService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmXException")
      public List<TsmXExceptionDto> update(@RequestBody List<TsmXExceptionDto> dto) {
          for (TsmXExceptionDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmXExceptionService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmXExceptionService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmXException")
      public List<TsmXExceptionDto> delete(@RequestBody List<TsmXExceptionDto> dto) {
          for (TsmXExceptionDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmXExceptionService.find(i.getReference());
              }
              i = tsmXExceptionService.find(i.getId());
          }
          dto = tsmXExceptionService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmXException")
      public TsmXExceptionDto find(@RequestBody TsmXExceptionDto dto) {
          if (dto.getId() != null) {
              TsmXExceptionDto that = tsmXExceptionService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmXExceptionDto that = tsmXExceptionService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

//      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmXException list")
//      public Page<TsmXExceptionDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//          Page<TsmXExceptionDto> dtoPage = tsmXExceptionService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//          return dtoPage;
//      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmXException list")
      public Page<TsmXExceptionDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmXExceptionDto TsmXExceptionDto) {
          Page<TsmXExceptionDto> dtoPage = tsmXExceptionService.findByExampleOrderByIdDesc(TsmXExceptionDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmXException list")
      public Page<TsmXExceptionDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmXExceptionDto TsmXExceptionDto) throws ParseException {
          Page<TsmXExceptionDto> dtoPage = tsmXExceptionService.findByExampleOrderByIdDesc(TsmXExceptionDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}