package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLStoreGradeDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLStoreGradeService;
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
@RequestMapping("/storeGrade")
@Api(value = "TsmLStoreGrade API Endpoint", description = "TsmLStoreGrade API Endpoint")
public class TsmLStoreGradeEndpoint {

      @Autowired
      TsmLStoreGradeService tsmLStoreGradeService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmLStoreGrade")
      public List<TsmLStoreGradeDto> create(@RequestBody List<TsmLStoreGradeDto> dto) {
          for (TsmLStoreGradeDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLStoreGradeService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmLStoreGrade")
      public List<TsmLStoreGradeDto> update(@RequestBody List<TsmLStoreGradeDto> dto) {
          for (TsmLStoreGradeDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmLStoreGradeService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLStoreGradeService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmLStoreGrade")
      public List<TsmLStoreGradeDto> delete(@RequestBody List<TsmLStoreGradeDto> dto) {
          for (TsmLStoreGradeDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmLStoreGradeService.find(i.getReference());
              }
              i = tsmLStoreGradeService.find(i.getId());
          }
          dto = tsmLStoreGradeService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmLStoreGrade")
      public TsmLStoreGradeDto find(@RequestBody TsmLStoreGradeDto dto) {
          if (dto.getId() != null) {
              TsmLStoreGradeDto that = tsmLStoreGradeService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmLStoreGradeDto that = tsmLStoreGradeService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLStoreGrade list")
      public Page<TsmLStoreGradeDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
          Page<TsmLStoreGradeDto> dtoPage = tsmLStoreGradeService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLStoreGrade list")
      public Page<TsmLStoreGradeDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLStoreGradeDto TsmLStoreGradeDto) {
          Page<TsmLStoreGradeDto> dtoPage = tsmLStoreGradeService.findByExampleOrderByIdDesc(TsmLStoreGradeDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLStoreGrade list")
      public Page<TsmLStoreGradeDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLStoreGradeDto TsmLStoreGradeDto) throws ParseException {
          Page<TsmLStoreGradeDto> dtoPage = tsmLStoreGradeService.findByExampleOrderByIdDesc(TsmLStoreGradeDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}