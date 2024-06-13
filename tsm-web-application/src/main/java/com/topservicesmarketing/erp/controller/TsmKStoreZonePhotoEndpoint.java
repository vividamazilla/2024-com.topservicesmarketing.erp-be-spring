package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKStoreZoneDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKStoreZonePhotoDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKStoreZonePhotoService;
import com.topservicesmarketing.erp.service.kernal.TsmKStoreZoneService;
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
@RequestMapping("/storeZonePhoto")
@Api(value = "TsmKStoreZonePhoto API Endpoint", description = "TsmKStoreZonePhoto API Endpoint")
public class TsmKStoreZonePhotoEndpoint {

      @Autowired
      TsmKStoreZonePhotoService tsmKStoreZonePhotoService;

      @Autowired
      TsmKStoreZoneService tsmKStoreZoneService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmKStoreZonePhoto")
      public List<TsmKStoreZonePhotoDto> create(@RequestBody List<TsmKStoreZonePhotoDto> dto) {
          for (TsmKStoreZonePhotoDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKStoreZonePhotoService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmKStoreZonePhoto")
      public List<TsmKStoreZonePhotoDto> update(@RequestBody List<TsmKStoreZonePhotoDto> dto) {
          for (TsmKStoreZonePhotoDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmKStoreZonePhotoService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKStoreZonePhotoService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmKStoreZonePhoto")
      public List<TsmKStoreZonePhotoDto> delete(@RequestBody List<TsmKStoreZonePhotoDto> dto) {
          for (TsmKStoreZonePhotoDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmKStoreZonePhotoService.find(i.getReference());
              }
              i = tsmKStoreZonePhotoService.find(i.getId());
          }
          dto = tsmKStoreZonePhotoService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmKStoreZonePhoto")
      public TsmKStoreZonePhotoDto find(@RequestBody TsmKStoreZonePhotoDto dto) {
          if (dto.getId() != null) {
              TsmKStoreZonePhotoDto that = tsmKStoreZonePhotoService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmKStoreZonePhotoDto that = tsmKStoreZonePhotoService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

//      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKStoreZonePhoto list")
//      public Page<TsmKStoreZonePhotoDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//          Page<TsmKStoreZonePhotoDto> dtoPage = tsmKStoreZonePhotoService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/storeZone/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKStoreZonePhoto list")
//      public Page<TsmKStoreZonePhotoDto> fetchStoreZone(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreZoneDto storeZone) {
//          if (storeZone.getId() != null) {
//              TsmKStoreZoneDto that = tsmKStoreZoneService.find(storeZone.getId());
//              if (that != null) {
//                  storeZone = that;
//              }
//          } else if (storeZone.getReference() != null) {
//              TsmKStoreZoneDto that = tsmKStoreZoneService.find(storeZone.getReference());
//              if (that != null) {
//                  storeZone = that;
//              }
//          }
//          Page<TsmKStoreZonePhotoDto> dtoPage = tsmKStoreZonePhotoService.findByStoreZoneActivePurgedIsNullOrderByIdDesc(storeZone, 1, page, size);
//          return dtoPage;
//      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKStoreZonePhoto list")
      public Page<TsmKStoreZonePhotoDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreZonePhotoDto TsmKStoreZonePhotoDto) {
          Page<TsmKStoreZonePhotoDto> dtoPage = tsmKStoreZonePhotoService.findByExampleOrderByIdDesc(TsmKStoreZonePhotoDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKStoreZonePhoto list")
      public Page<TsmKStoreZonePhotoDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreZonePhotoDto TsmKStoreZonePhotoDto) throws ParseException {
          Page<TsmKStoreZonePhotoDto> dtoPage = tsmKStoreZonePhotoService.findByExampleOrderByIdDesc(TsmKStoreZonePhotoDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}