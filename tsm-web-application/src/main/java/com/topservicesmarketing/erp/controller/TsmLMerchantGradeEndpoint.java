package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLMerchantGradeDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLMerchantGradeService;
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
@RequestMapping("/merchantGrade")
@Api(value = "TsmLMerchantGrade API Endpoint", description = "TsmLMerchantGrade API Endpoint")
public class TsmLMerchantGradeEndpoint {

      @Autowired
      TsmLMerchantGradeService tsmLMerchantGradeService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmLMerchantGrade")
      public List<TsmLMerchantGradeDto> create(@RequestBody List<TsmLMerchantGradeDto> dto) {
          for (TsmLMerchantGradeDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLMerchantGradeService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmLMerchantGrade")
      public List<TsmLMerchantGradeDto> update(@RequestBody List<TsmLMerchantGradeDto> dto) {
          for (TsmLMerchantGradeDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmLMerchantGradeService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmLMerchantGradeService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmLMerchantGrade")
      public List<TsmLMerchantGradeDto> delete(@RequestBody List<TsmLMerchantGradeDto> dto) {
          for (TsmLMerchantGradeDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmLMerchantGradeService.find(i.getReference());
              }
              i = tsmLMerchantGradeService.find(i.getId());
          }
          dto = tsmLMerchantGradeService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmLMerchantGrade")
      public TsmLMerchantGradeDto find(@RequestBody TsmLMerchantGradeDto dto) {
          if (dto.getId() != null) {
              TsmLMerchantGradeDto that = tsmLMerchantGradeService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmLMerchantGradeDto that = tsmLMerchantGradeService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLMerchantGrade list")
      public Page<TsmLMerchantGradeDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
          Page<TsmLMerchantGradeDto> dtoPage = tsmLMerchantGradeService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLMerchantGrade list")
      public Page<TsmLMerchantGradeDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLMerchantGradeDto TsmLMerchantGradeDto) {
          Page<TsmLMerchantGradeDto> dtoPage = tsmLMerchantGradeService.findByExampleOrderByIdDesc(TsmLMerchantGradeDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmLMerchantGrade list")
      public Page<TsmLMerchantGradeDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLMerchantGradeDto TsmLMerchantGradeDto) throws ParseException {
          Page<TsmLMerchantGradeDto> dtoPage = tsmLMerchantGradeService.findByExampleOrderByIdDesc(TsmLMerchantGradeDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}