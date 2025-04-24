package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLRegionDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
import com.topservicesmarketing.erp.service.miscellaneous.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Tree.Yip on 24/04/2024 06:10:28.
 */
@RestController
@RequestMapping("/campaign")
@Api(value = "TsmKCampaign API Endpoint", description = "TsmKCampaign API Endpoint")
public class TsmKCampaignEndpoint {

    @Autowired
    TsmKCampaignService tsmKCampaignService;

    @Autowired
    TsmKCampaignGiftService tsmKCampaignGiftService;

    @Autowired
    TsmKCampaignProductService tsmKCampaignProductService;

    @Autowired
    TsmKStaffRosterService tsmKStaffRosterService;

    @Autowired
    TsmKUserService tsmKUserService;

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER')")
    @RequestMapping(value = "/{reference}/products", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKCampaignProduct")
    public List<TsmKProductDto> findProducts(@PathVariable String reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignDto campaignDto = tsmKCampaignService.find(reference);
        if (campaignDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        List<TsmKCampaignProductDto> campaignProductDtoList = tsmKCampaignProductService.findByCampaign(campaignDto);
        List<TsmKProductDto> dtoList = new ArrayList<>();
        for (TsmKCampaignProductDto dto: campaignProductDtoList) {
            dtoList.add(dto.getProduct());
        }

        return dtoList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER')")
    @RequestMapping(value = "/{reference}/gifts", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKCampaignGift")
    public List<TsmKCampaignGiftDto> findGifts(@PathVariable String reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignDto campaignDto = tsmKCampaignService.find(reference);
        if (campaignDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        List<TsmKCampaignGiftDto> campaignGiftDtoList = tsmKCampaignGiftService.findByCampaignOrderByIdDesc(campaignDto.getId());
        return campaignGiftDtoList;
    }

}