package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLMerchantGradeDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantService;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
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
//@RequestMapping("/merchant")
@Api(value = "TsmKMerchant API Endpoint", description = "TsmKMerchant API Endpoint")
public class TsmKMerchantEndpoint {

//    @Autowired
//    TsmKMerchantService tsmKMerchantService;
//
//    @Autowired
//    TsmKUserService tsmKUserService;
//
//    @Autowired
//    TsmLMerchantGradeService tsmLMerchantGradeService;
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKMerchant")
//    public List<TsmKMerchantDto> create(@RequestBody List<TsmKMerchantDto> dto) {
//        for (TsmKMerchantDto i:dto) {
//            if (i.getId() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (i.getReference() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKMerchantService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKMerchant")
//    public List<TsmKMerchantDto> update(@RequestBody List<TsmKMerchantDto> dto) {
//        for (TsmKMerchantDto i:dto) {
//            if (i.getReference() == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (tsmKMerchantService.find(i.getReference()) == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKMerchantService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKMerchant")
//    public List<TsmKMerchantDto> delete(@RequestBody List<TsmKMerchantDto> dto) {
//        for (TsmKMerchantDto i:dto) {
//            if (i.getId() == null) {
//                if (i.getReference() == null) {
//                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//                }
//                i = tsmKMerchantService.find(i.getReference());
//            }
//            i = tsmKMerchantService.find(i.getId());
//        }
//        dto = tsmKMerchantService.remove(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKMerchant")
//    public TsmKMerchantDto find(@RequestBody TsmKMerchantDto dto) {
//        if (dto.getId() != null) {
//            TsmKMerchantDto that = tsmKMerchantService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmKMerchantDto that = tsmKMerchantService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }
//
//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchant list")
//    public Page<TsmKMerchantDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmKMerchantDto> dtoPage = tsmKMerchantService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/salesReferrer/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchant list")
//    public Page<TsmKMerchantDto> fetchSalesReferrer(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto salesReferrer) {
//        if (salesReferrer.getId() != null) {
//            TsmKUserDto that = tsmKUserService.find(salesReferrer.getId());
//            if (that != null) {
//                salesReferrer = that;
//            }
//        } else if (salesReferrer.getReference() != null) {
//            TsmKUserDto that = tsmKUserService.find(salesReferrer.getReference());
//            if (that != null) {
//                salesReferrer = that;
//            }
//        }
//        Page<TsmKMerchantDto> dtoPage = tsmKMerchantService.findBySalesReferrerActivePurgedIsNullOrderByIdDesc(salesReferrer, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/salesFollowUp/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchant list")
//    public Page<TsmKMerchantDto> fetchSalesFollowUp(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto salesFollowUp) {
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
//        Page<TsmKMerchantDto> dtoPage = tsmKMerchantService.findBySalesFollowUpActivePurgedIsNullOrderByIdDesc(salesFollowUp, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/merchantGrade/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchant list")
//    public Page<TsmKMerchantDto> fetchMerchantGrade(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLMerchantGradeDto merchantGrade) {
//        if (merchantGrade.getId() != null) {
//            TsmLMerchantGradeDto that = tsmLMerchantGradeService.find(merchantGrade.getId());
//            if (that != null) {
//                merchantGrade = that;
//            }
//        } else if (merchantGrade.getReference() != null) {
//            TsmLMerchantGradeDto that = tsmLMerchantGradeService.find(merchantGrade.getReference());
//            if (that != null) {
//                merchantGrade = that;
//            }
//        }
//        Page<TsmKMerchantDto> dtoPage = tsmKMerchantService.findByMerchantGradeActivePurgedIsNullOrderByIdDesc(merchantGrade, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchant list")
//    public Page<TsmKMerchantDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDto TsmKMerchantDto) {
//        Page<TsmKMerchantDto> dtoPage = tsmKMerchantService.findByExampleOrderByIdDesc(TsmKMerchantDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchant list")
//    public Page<TsmKMerchantDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                 @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDto TsmKMerchantDto) throws ParseException {
//        Page<TsmKMerchantDto> dtoPage = tsmKMerchantService.findByExampleOrderByIdDesc(TsmKMerchantDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}