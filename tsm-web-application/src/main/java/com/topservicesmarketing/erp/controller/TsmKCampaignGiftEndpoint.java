package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.exception.*;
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
//@RequestMapping("/campaignGift")
@Api(value = "TsmKCampaignGift API Endpoint", description = "TsmKCampaignGift API Endpoint")
public class TsmKCampaignGiftEndpoint {

//    @Autowired
//    TsmKCampaignGiftService tsmKCampaignGiftService;
//
//    @Autowired
//    TsmKCampaignService tsmKCampaignService;
//
//    @Autowired
//    TsmKProductService tsmKProductService;
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKCampaignGift")
//    public List<TsmKCampaignGiftDto> create(@RequestBody List<TsmKCampaignGiftDto> dto) {
//        for (TsmKCampaignGiftDto i:dto) {
//            if (i.getId() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (i.getReference() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKCampaignGiftService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKCampaignGift")
//    public List<TsmKCampaignGiftDto> update(@RequestBody List<TsmKCampaignGiftDto> dto) {
//        for (TsmKCampaignGiftDto i:dto) {
//            if (i.getReference() == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (tsmKCampaignGiftService.find(i.getReference()) == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKCampaignGiftService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKCampaignGift")
//    public List<TsmKCampaignGiftDto> delete(@RequestBody List<TsmKCampaignGiftDto> dto) {
//        for (TsmKCampaignGiftDto i:dto) {
//            if (i.getId() == null) {
//                if (i.getReference() == null) {
//                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//                }
//                i = tsmKCampaignGiftService.find(i.getReference());
//            }
//            i = tsmKCampaignGiftService.find(i.getId());
//        }
//        dto = tsmKCampaignGiftService.remove(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKCampaignGift")
//    public TsmKCampaignGiftDto find(@RequestBody TsmKCampaignGiftDto dto) {
//        if (dto.getId() != null) {
//            TsmKCampaignGiftDto that = tsmKCampaignGiftService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmKCampaignGiftDto that = tsmKCampaignGiftService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }
//
//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaignGift list")
//    public Page<TsmKCampaignGiftDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmKCampaignGiftDto> dtoPage = tsmKCampaignGiftService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/campaign/{campaign}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaignGift list")
//    public Page<TsmKCampaignGiftDto> fetchCampaign(@PathVariable Integer page, @PathVariable Integer size, @PathVariable Integer campaign) {
////          if (campaign.getId() != null) {
////              TsmKCampaignDto that = tsmKCampaignService.find(campaign.getId());
////              if (that != null) {
////                  campaign = that;
////              }
////          } else if (campaign.getReference() != null) {
////              TsmKCampaignDto that = tsmKCampaignService.find(campaign.getReference());
////              if (that != null) {
////                  campaign = that;
////              }
////          }
////          if (tsmKCampaignService.find(campaign) != null){
////
////          }
//
//        Page<TsmKCampaignGiftDto> dtoPage = tsmKCampaignGiftService.findByCampaignActivePurgedIsNullOrderByIdDesc(campaign, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/gift/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaignGift list")
//    public Page<TsmKCampaignGiftDto> fetchGift(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductDto gift) {
//        if (gift.getId() != null) {
//            TsmKProductDto that = tsmKProductService.find(gift.getId());
//            if (that != null) {
//                gift = that;
//            }
//        } else if (gift.getReference() != null) {
//            TsmKProductDto that = tsmKProductService.find(gift.getReference());
//            if (that != null) {
//                gift = that;
//            }
//        }
//        Page<TsmKCampaignGiftDto> dtoPage = tsmKCampaignGiftService.findByGiftActivePurgedIsNullOrderByIdDesc(gift, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaignGift list")
//    public Page<TsmKCampaignGiftDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignGiftDto TsmKCampaignGiftDto) {
//        Page<TsmKCampaignGiftDto> dtoPage = tsmKCampaignGiftService.findByExampleOrderByIdDesc(TsmKCampaignGiftDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaignGift list")
//    public Page<TsmKCampaignGiftDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                 @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignGiftDto TsmKCampaignGiftDto) throws ParseException {
//        Page<TsmKCampaignGiftDto> dtoPage = tsmKCampaignGiftService.findByExampleOrderByIdDesc(TsmKCampaignGiftDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}