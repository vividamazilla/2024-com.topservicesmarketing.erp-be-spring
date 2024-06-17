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
//@RequestMapping("/staffGiftGift")
@Api(value = "TsmKStaffGiftGift API Endpoint", description = "TsmKStaffGiftGift API Endpoint")
public class TsmKStaffGiftGiftEndpoint {

//    @Autowired
//    TsmKStaffGiftGiftService tsmKStaffGiftGiftService;
//
//    @Autowired
//    TsmKUserService tsmKUserService;
//
//    @Autowired
//    TsmKCampaignService tsmKCampaignService;
//
//    @Autowired
//    TsmKCampaignZoneService tsmKCampaignZoneService;
//
//    @Autowired
//    TsmKCampaignGiftService tsmKCampaignGiftService;
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKStaffGiftGift")
//    public List<TsmKStaffGiftGiftDto> create(@RequestBody List<TsmKStaffGiftGiftDto> dto) {
//        for (TsmKStaffGiftGiftDto i:dto) {
//            if (i.getId() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (i.getReference() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKStaffGiftGiftService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKStaffGiftGift")
//    public List<TsmKStaffGiftGiftDto> update(@RequestBody List<TsmKStaffGiftGiftDto> dto) {
//        for (TsmKStaffGiftGiftDto i:dto) {
//            if (i.getReference() == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (tsmKStaffGiftGiftService.find(i.getReference()) == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKStaffGiftGiftService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKStaffGiftGift")
//    public List<TsmKStaffGiftGiftDto> delete(@RequestBody List<TsmKStaffGiftGiftDto> dto) {
//        for (TsmKStaffGiftGiftDto i:dto) {
//            if (i.getId() == null) {
//                if (i.getReference() == null) {
//                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//                }
//                i = tsmKStaffGiftGiftService.find(i.getReference());
//            }
//            i = tsmKStaffGiftGiftService.find(i.getId());
//        }
//        dto = tsmKStaffGiftGiftService.remove(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKStaffGiftGift")
//    public TsmKStaffGiftGiftDto find(@RequestBody TsmKStaffGiftGiftDto dto) {
//        if (dto.getId() != null) {
//            TsmKStaffGiftGiftDto that = tsmKStaffGiftGiftService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmKStaffGiftGiftDto that = tsmKStaffGiftGiftService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }
//
//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffGiftGift list")
//    public Page<TsmKStaffGiftGiftDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmKStaffGiftGiftDto> dtoPage = tsmKStaffGiftGiftService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/user/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffGiftGift list")
//    public Page<TsmKStaffGiftGiftDto> fetchUser(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto user) {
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
//        Page<TsmKStaffGiftGiftDto> dtoPage = tsmKStaffGiftGiftService.findByUserActivePurgedIsNullOrderByIdDesc(user, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/campaign/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffGiftGift list")
//    public Page<TsmKStaffGiftGiftDto> fetchCampaign(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto campaign) {
//        if (campaign.getId() != null) {
//            TsmKCampaignDto that = tsmKCampaignService.find(campaign.getId());
//            if (that != null) {
//                campaign = that;
//            }
//        } else if (campaign.getReference() != null) {
//            TsmKCampaignDto that = tsmKCampaignService.find(campaign.getReference());
//            if (that != null) {
//                campaign = that;
//            }
//        }
//        Page<TsmKStaffGiftGiftDto> dtoPage = tsmKStaffGiftGiftService.findByCampaignActivePurgedIsNullOrderByIdDesc(campaign, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/campaignZone/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffGiftGift list")
//    public Page<TsmKStaffGiftGiftDto> fetchCampaignZone(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignZoneDto campaignZone) {
//        if (campaignZone.getId() != null) {
//            TsmKCampaignZoneDto that = tsmKCampaignZoneService.find(campaignZone.getId());
//            if (that != null) {
//                campaignZone = that;
//            }
//        } else if (campaignZone.getReference() != null) {
//            TsmKCampaignZoneDto that = tsmKCampaignZoneService.find(campaignZone.getReference());
//            if (that != null) {
//                campaignZone = that;
//            }
//        }
//        Page<TsmKStaffGiftGiftDto> dtoPage = tsmKStaffGiftGiftService.findByCampaignZoneActivePurgedIsNullOrderByIdDesc(campaignZone, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/campaignGift/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffGiftGift list")
//    public Page<TsmKStaffGiftGiftDto> fetchCampaignGift(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignGiftDto campaignGift) {
//        if (campaignGift.getId() != null) {
//            TsmKCampaignGiftDto that = tsmKCampaignGiftService.find(campaignGift.getId());
//            if (that != null) {
//                campaignGift = that;
//            }
//        } else if (campaignGift.getReference() != null) {
//            TsmKCampaignGiftDto that = tsmKCampaignGiftService.find(campaignGift.getReference());
//            if (that != null) {
//                campaignGift = that;
//            }
//        }
//        Page<TsmKStaffGiftGiftDto> dtoPage = tsmKStaffGiftGiftService.findByCampaignGiftActivePurgedIsNullOrderByIdDesc(campaignGift, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffGiftGift list")
//    public Page<TsmKStaffGiftGiftDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStaffGiftGiftDto TsmKStaffGiftGiftDto) {
//        Page<TsmKStaffGiftGiftDto> dtoPage = tsmKStaffGiftGiftService.findByExampleOrderByIdDesc(TsmKStaffGiftGiftDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffGiftGift list")
//    public Page<TsmKStaffGiftGiftDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                 @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStaffGiftGiftDto TsmKStaffGiftGiftDto) throws ParseException {
//        Page<TsmKStaffGiftGiftDto> dtoPage = tsmKStaffGiftGiftService.findByExampleOrderByIdDesc(TsmKStaffGiftGiftDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}