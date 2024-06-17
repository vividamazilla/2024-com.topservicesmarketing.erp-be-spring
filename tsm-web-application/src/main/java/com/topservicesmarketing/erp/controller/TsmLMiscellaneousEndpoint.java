package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.miscellaneous.*;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.miscellaneous.*;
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
@RequestMapping("/misc")
@Api(value = "TsmL API Endpoint", description = "TsmL API Endpoint")
public class TsmLMiscellaneousEndpoint {

    @Autowired
    TsmLCountryService tsmLCountryService;

    @Autowired
    TsmLDeliverStatusService tsmLDeliverStatusService;

    @Autowired
    TsmLMerchantGradeService tsmLMerchantGradeService;

    @Autowired
    TsmLPaymentStatusService tsmLPaymentStatusService;

    @Autowired
    TsmLProductTypeService tsmLProductTypeService;

    @Autowired
    TsmLRegionService tsmLRegionService;

    @Autowired
    TsmLStoreGradeService tsmLStoreGradeService;

    @RequestMapping(value = "/country", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLCountry list")
    public List<TsmLCountryDto> fetchCountry() {
        List<TsmLCountryDto> dtoList = tsmLCountryService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoList;
    }

    @RequestMapping(value = "/status/deliver", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLDeliverStatus list")
    public List<TsmLDeliverStatusDto> fetchDeliverStatus() {
        List<TsmLDeliverStatusDto> dtoPage = tsmLDeliverStatusService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoPage;
    }

    @RequestMapping(value = "/grade/merchant", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLMerchantGrade list")
    public List<TsmLMerchantGradeDto> fetch() {
        List<TsmLMerchantGradeDto> dtoList = tsmLMerchantGradeService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoList;
    }

    @RequestMapping(value = "/status/payment", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLPaymentStatus list")
    public List<TsmLPaymentStatusDto> fetchPaymentStatus() {
        List<TsmLPaymentStatusDto> dtoList = tsmLPaymentStatusService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoList;
    }

    @RequestMapping(value = "/type/product", method = RequestMethod.GET)
    @ApiOperation("Find the TsmLProductType")
    public List<TsmLProductTypeDto> fetchProductType() {
        List<TsmLProductTypeDto> dtoList = tsmLProductTypeService.findByActivePurgedIsNullOrderByIdDesc(1);
      return dtoList;
    }

    @RequestMapping(value = "/region", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLRegion list")
    public List<TsmLRegionDto> fetchRegion() {
        List<TsmLRegionDto> dtoList = tsmLRegionService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoList;
    }

    @RequestMapping(value = "/grade/store", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmLStoreGrade list")
    public List<TsmLStoreGradeDto> fetchStoreGrade() {
        List<TsmLStoreGradeDto> dtoList = tsmLStoreGradeService.findByActivePurgedIsNullOrderByIdDesc(1);
        return dtoList;
    }

}