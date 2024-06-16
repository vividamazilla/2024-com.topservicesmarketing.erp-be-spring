package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKStoreDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLRegionDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLStoreGradeDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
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
//@RequestMapping("/store")
@Api(value = "TsmKStore API Endpoint", description = "TsmKStore API Endpoint")
public class TsmKStoreEndpoint {

//    @Autowired
//    TsmKStoreService tsmKStoreService;
//
//    @Autowired
//    TsmLRegionService tsmLRegionService;
//
//    @Autowired
//    TsmKMerchantService tsmKMerchantService;
//
//    @Autowired
//    TsmKUserService tsmKUserService;
//
//    @Autowired
//    TsmLStoreGradeService tsmLStoreGradeService;
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKStore")
//    public List<TsmKStoreDto> create(@RequestBody List<TsmKStoreDto> dto) {
//        for (TsmKStoreDto i:dto) {
//            if (i.getId() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (i.getReference() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKStoreService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKStore")
//    public List<TsmKStoreDto> update(@RequestBody List<TsmKStoreDto> dto) {
//        for (TsmKStoreDto i:dto) {
//            if (i.getReference() == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (tsmKStoreService.find(i.getReference()) == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKStoreService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKStore")
//    public List<TsmKStoreDto> delete(@RequestBody List<TsmKStoreDto> dto) {
//        for (TsmKStoreDto i:dto) {
//            if (i.getId() == null) {
//                if (i.getReference() == null) {
//                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//                }
//                i = tsmKStoreService.find(i.getReference());
//            }
//            i = tsmKStoreService.find(i.getId());
//        }
//        dto = tsmKStoreService.remove(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKStore")
//    public TsmKStoreDto find(@RequestBody TsmKStoreDto dto) {
//        if (dto.getId() != null) {
//            TsmKStoreDto that = tsmKStoreService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmKStoreDto that = tsmKStoreService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }
//
//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStore list")
//    public Page<TsmKStoreDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmKStoreDto> dtoPage = tsmKStoreService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/region/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStore list")
//    public Page<TsmKStoreDto> fetchRegion(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLRegionDto region) {
//        if (region.getId() != null) {
//            TsmLRegionDto that = tsmLRegionService.find(region.getId());
//            if (that != null) {
//                region = that;
//            }
//        } else if (region.getReference() != null) {
//            TsmLRegionDto that = tsmLRegionService.find(region.getReference());
//            if (that != null) {
//                region = that;
//            }
//        }
//        Page<TsmKStoreDto> dtoPage = tsmKStoreService.findByRegionActivePurgedIsNullOrderByIdDesc(region, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/merchant/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStore list")
//    public Page<TsmKStoreDto> fetchMerchant(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDto merchant) {
//        if (merchant.getId() != null) {
//            TsmKMerchantDto that = tsmKMerchantService.find(merchant.getId());
//            if (that != null) {
//                merchant = that;
//            }
//        } else if (merchant.getReference() != null) {
//            TsmKMerchantDto that = tsmKMerchantService.find(merchant.getReference());
//            if (that != null) {
//                merchant = that;
//            }
//        }
//        Page<TsmKStoreDto> dtoPage = tsmKStoreService.findByMerchantActivePurgedIsNullOrderByIdDesc(merchant, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/salesFollowUp/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStore list")
//    public Page<TsmKStoreDto> fetchSalesFollowUp(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto salesFollowUp) {
//        if (salesFollowUp.getId() != null) {
//            TsmKUserDto that = tsmKUserService.find(salesFollowUp.getId());
//            if (that != null) {
//                salesFollowUp = that;
//            }
//        } else if (salesFollowUp.getReference() != null) {
//            TsmKUserDto that = tsmKUserService.find(salesFollowUp.getReference());
//            if (that != null) {
//                salesFollowUp = that;
//            }
//        }
//        Page<TsmKStoreDto> dtoPage = tsmKStoreService.findBySalesFollowUpActivePurgedIsNullOrderByIdDesc(salesFollowUp, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/storeGrade/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStore list")
//    public Page<TsmKStoreDto> fetchStoreGrade(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLStoreGradeDto storeGrade) {
//        if (storeGrade.getId() != null) {
//            TsmLStoreGradeDto that = tsmLStoreGradeService.find(storeGrade.getId());
//            if (that != null) {
//                storeGrade = that;
//            }
//        } else if (storeGrade.getReference() != null) {
//            TsmLStoreGradeDto that = tsmLStoreGradeService.find(storeGrade.getReference());
//            if (that != null) {
//                storeGrade = that;
//            }
//        }
//        Page<TsmKStoreDto> dtoPage = tsmKStoreService.findByStoreGradeActivePurgedIsNullOrderByIdDesc(storeGrade, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStore list")
//    public Page<TsmKStoreDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreDto TsmKStoreDto) {
//        Page<TsmKStoreDto> dtoPage = tsmKStoreService.findByExampleOrderByIdDesc(TsmKStoreDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStore list")
//    public Page<TsmKStoreDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                 @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreDto TsmKStoreDto) throws ParseException {
//        Page<TsmKStoreDto> dtoPage = tsmKStoreService.findByExampleOrderByIdDesc(TsmKStoreDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}