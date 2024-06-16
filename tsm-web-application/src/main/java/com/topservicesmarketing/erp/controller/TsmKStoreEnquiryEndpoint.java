package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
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
//@RequestMapping("/storeEnquiry")
@Api(value = "TsmKStoreEnquiry API Endpoint", description = "TsmKStoreEnquiry API Endpoint")
public class TsmKStoreEnquiryEndpoint {

//    @Autowired
//    TsmKStoreEnquiryService tsmKStoreEnquiryService;
//
//    @Autowired
//    TsmKUserService tsmKUserService;
//
//    @Autowired
//    TsmKMerchantService tsmKMerchantService;
//
//    @Autowired
//    TsmKStoreService tsmKStoreService;
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKStoreEnquiry")
//    public List<TsmKStoreEnquiryDto> create(@RequestBody List<TsmKStoreEnquiryDto> dto) {
//        for (TsmKStoreEnquiryDto i:dto) {
//            if (i.getId() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (i.getReference() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKStoreEnquiryService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKStoreEnquiry")
//    public List<TsmKStoreEnquiryDto> update(@RequestBody List<TsmKStoreEnquiryDto> dto) {
//        for (TsmKStoreEnquiryDto i:dto) {
//            if (i.getReference() == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (tsmKStoreEnquiryService.find(i.getReference()) == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKStoreEnquiryService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKStoreEnquiry")
//    public List<TsmKStoreEnquiryDto> delete(@RequestBody List<TsmKStoreEnquiryDto> dto) {
//        for (TsmKStoreEnquiryDto i:dto) {
//            if (i.getId() == null) {
//                if (i.getReference() == null) {
//                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//                }
//                i = tsmKStoreEnquiryService.find(i.getReference());
//            }
//            i = tsmKStoreEnquiryService.find(i.getId());
//        }
//        dto = tsmKStoreEnquiryService.remove(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKStoreEnquiry")
//    public TsmKStoreEnquiryDto find(@RequestBody TsmKStoreEnquiryDto dto) {
//        if (dto.getId() != null) {
//            TsmKStoreEnquiryDto that = tsmKStoreEnquiryService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmKStoreEnquiryDto that = tsmKStoreEnquiryService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }
//
//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreEnquiry list")
//    public Page<TsmKStoreEnquiryDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmKStoreEnquiryDto> dtoPage = tsmKStoreEnquiryService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/user/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreEnquiry list")
//    public Page<TsmKStoreEnquiryDto> fetchUser(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto user) {
//        if (user.getId() != null) {
//            TsmKUserDto that = tsmKUserService.find(user.getId());
//            if (that != null) {
//                user = that;
//            }
//        } else if (user.getReference() != null) {
//            TsmKUserDto that = tsmKUserService.find(user.getReference());
//            if (that != null) {
//                user = that;
//            }
//        }
//        Page<TsmKStoreEnquiryDto> dtoPage = tsmKStoreEnquiryService.findByUserActivePurgedIsNullOrderByIdDesc(user, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/merchant/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreEnquiry list")
//    public Page<TsmKStoreEnquiryDto> fetchMerchant(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDto merchant) {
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
//        Page<TsmKStoreEnquiryDto> dtoPage = tsmKStoreEnquiryService.findByMerchantActivePurgedIsNullOrderByIdDesc(merchant, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/store/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreEnquiry list")
//    public Page<TsmKStoreEnquiryDto> fetchStore(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreDto store) {
//        if (store.getId() != null) {
//            TsmKStoreDto that = tsmKStoreService.find(store.getId());
//            if (that != null) {
//                store = that;
//            }
//        } else if (store.getReference() != null) {
//            TsmKStoreDto that = tsmKStoreService.find(store.getReference());
//            if (that != null) {
//                store = that;
//            }
//        }
//        Page<TsmKStoreEnquiryDto> dtoPage = tsmKStoreEnquiryService.findByStoreActivePurgedIsNullOrderByIdDesc(store, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreEnquiry list")
//    public Page<TsmKStoreEnquiryDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreEnquiryDto TsmKStoreEnquiryDto) {
//        Page<TsmKStoreEnquiryDto> dtoPage = tsmKStoreEnquiryService.findByExampleOrderByIdDesc(TsmKStoreEnquiryDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreEnquiry list")
//    public Page<TsmKStoreEnquiryDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                 @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreEnquiryDto TsmKStoreEnquiryDto) throws ParseException {
//        Page<TsmKStoreEnquiryDto> dtoPage = tsmKStoreEnquiryService.findByExampleOrderByIdDesc(TsmKStoreEnquiryDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}