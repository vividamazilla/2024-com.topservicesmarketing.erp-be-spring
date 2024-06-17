package com.topservicesmarketing.erp.controller;


import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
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
//@RequestMapping("/storeZone")
@Api(value = "TsmKStoreZone API Endpoint", description = "TsmKStoreZone API Endpoint")
public class TsmKStoreZoneEndpoint {

//    @Autowired
//    TsmKStoreZoneService tsmKStoreZoneService;
//
//    @Autowired
//    TsmKMerchantDealService tsmKMerchantDealService;
//
//    @Autowired
//    TsmKMerchantService tsmKMerchantService;
//
//    @Autowired
//    TsmKStoreService tsmKStoreService;
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKStoreZone")
//    public List<TsmKStoreZoneDto> create(@RequestBody List<TsmKStoreZoneDto> dto) {
//        for (TsmKStoreZoneDto i:dto) {
//            if (i.getId() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (i.getReference() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKStoreZoneService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKStoreZone")
//    public List<TsmKStoreZoneDto> update(@RequestBody List<TsmKStoreZoneDto> dto) {
//        for (TsmKStoreZoneDto i:dto) {
//            if (i.getReference() == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (tsmKStoreZoneService.find(i.getReference()) == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKStoreZoneService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKStoreZone")
//    public List<TsmKStoreZoneDto> delete(@RequestBody List<TsmKStoreZoneDto> dto) {
//        for (TsmKStoreZoneDto i:dto) {
//            if (i.getId() == null) {
//                if (i.getReference() == null) {
//                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//                }
//                i = tsmKStoreZoneService.find(i.getReference());
//            }
//            i = tsmKStoreZoneService.find(i.getId());
//        }
//        dto = tsmKStoreZoneService.remove(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKStoreZone")
//    public TsmKStoreZoneDto find(@RequestBody TsmKStoreZoneDto dto) {
//        if (dto.getId() != null) {
//            TsmKStoreZoneDto that = tsmKStoreZoneService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmKStoreZoneDto that = tsmKStoreZoneService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }
//
//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreZone list")
//    public Page<TsmKStoreZoneDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmKStoreZoneDto> dtoPage = tsmKStoreZoneService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/merchantDeal/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreZone list")
//    public Page<TsmKStoreZoneDto> fetchMerchantDeal(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDealDto merchantDeal) {
//        if (merchantDeal.getId() != null) {
//            TsmKMerchantDealDto that = tsmKMerchantDealService.find(merchantDeal.getId());
//            if (that != null) {
//                merchantDeal = that;
//            }
//        } else if (merchantDeal.getReference() != null) {
//            TsmKMerchantDealDto that = tsmKMerchantDealService.find(merchantDeal.getReference());
//            if (that != null) {
//                merchantDeal = that;
//            }
//        }
//        Page<TsmKStoreZoneDto> dtoPage = tsmKStoreZoneService.findByMerchantDealActivePurgedIsNullOrderByIdDesc(merchantDeal, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/merchant/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreZone list")
//    public Page<TsmKStoreZoneDto> fetchMerchant(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDto merchant) {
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
//        Page<TsmKStoreZoneDto> dtoPage = tsmKStoreZoneService.findByMerchantActivePurgedIsNullOrderByIdDesc(merchant, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/store/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreZone list")
//    public Page<TsmKStoreZoneDto> fetchStore(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreDto store) {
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
//        Page<TsmKStoreZoneDto> dtoPage = tsmKStoreZoneService.findByStoreActivePurgedIsNullOrderByIdDesc(store, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreZone list")
//    public Page<TsmKStoreZoneDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreZoneDto TsmKStoreZoneDto) {
//        Page<TsmKStoreZoneDto> dtoPage = tsmKStoreZoneService.findByExampleOrderByIdDesc(TsmKStoreZoneDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStoreZone list")
//    public Page<TsmKStoreZoneDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                 @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreZoneDto TsmKStoreZoneDto) throws ParseException {
//        Page<TsmKStoreZoneDto> dtoPage = tsmKStoreZoneService.findByExampleOrderByIdDesc(TsmKStoreZoneDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}