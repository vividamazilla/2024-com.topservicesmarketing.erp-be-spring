package com.topservicesmarketing.erp.controller;


import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDealDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantDealService;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantService;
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
@RequestMapping("/merchantDeal")
@Api(value = "TsmKMerchantDeal API Endpoint", description = "TsmKMerchantDeal API Endpoint")
public class TsmKMerchantDealEndpoint {

      @Autowired
      TsmKMerchantDealService tsmKMerchantDealService;

      @Autowired
      TsmKMerchantService tsmKMerchantService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmKMerchantDeal")
      public List<TsmKMerchantDealDto> create(@RequestBody List<TsmKMerchantDealDto> dto) {
          for (TsmKMerchantDealDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKMerchantDealService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmKMerchantDeal")
      public List<TsmKMerchantDealDto> update(@RequestBody List<TsmKMerchantDealDto> dto) {
          for (TsmKMerchantDealDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmKMerchantDealService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKMerchantDealService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmKMerchantDeal")
      public List<TsmKMerchantDealDto> delete(@RequestBody List<TsmKMerchantDealDto> dto) {
          for (TsmKMerchantDealDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmKMerchantDealService.find(i.getReference());
              }
              i = tsmKMerchantDealService.find(i.getId());
          }
          dto = tsmKMerchantDealService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmKMerchantDeal")
      public TsmKMerchantDealDto find(@RequestBody TsmKMerchantDealDto dto) {
          if (dto.getId() != null) {
              TsmKMerchantDealDto that = tsmKMerchantDealService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmKMerchantDealDto that = tsmKMerchantDealService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKMerchantDeal list")
      public Page<TsmKMerchantDealDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
          Page<TsmKMerchantDealDto> dtoPage = tsmKMerchantDealService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/merchant/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKMerchantDeal list")
      public Page<TsmKMerchantDealDto> fetchMerchant(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDto merchant) {
          if (merchant.getId() != null) {
              TsmKMerchantDto that = tsmKMerchantService.find(merchant.getId());
              if (that != null) {
                  merchant = that;
              }
          } else if (merchant.getReference() != null) {
              TsmKMerchantDto that = tsmKMerchantService.find(merchant.getReference());
              if (that != null) {
                  merchant = that;
              }
          }
          Page<TsmKMerchantDealDto> dtoPage = tsmKMerchantDealService.findByMerchantActivePurgedIsNullOrderByIdDesc(merchant, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKMerchantDeal list")
      public Page<TsmKMerchantDealDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDealDto TsmKMerchantDealDto) {
          Page<TsmKMerchantDealDto> dtoPage = tsmKMerchantDealService.findByExampleOrderByIdDesc(TsmKMerchantDealDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKMerchantDeal list")
      public Page<TsmKMerchantDealDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDealDto TsmKMerchantDealDto) throws ParseException {
          Page<TsmKMerchantDealDto> dtoPage = tsmKMerchantDealService.findByExampleOrderByIdDesc(TsmKMerchantDealDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}