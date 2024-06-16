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
//@RequestMapping("/staffAttendance")
@Api(value = "TsmKStaffAttendance API Endpoint", description = "TsmKStaffAttendance API Endpoint")
public class TsmKStaffAttendanceEndpoint {

//    @Autowired
//    TsmKStaffAttendanceService tsmKStaffAttendanceService;
//
//    @Autowired
//    TsmKUserService tsmKUserService;
//
//    @Autowired
//    TsmKStaffRosterService tsmKStaffRosterService;
//
//    @Autowired
//    TsmKCampaignService tsmKCampaignService;
//
//    @Autowired
//    TsmKCampaignZoneService tsmKCampaignZoneService;
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKStaffAttendance")
//    public List<TsmKStaffAttendanceDto> create(@RequestBody List<TsmKStaffAttendanceDto> dto) {
//        for (TsmKStaffAttendanceDto i:dto) {
//            if (i.getId() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (i.getReference() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKStaffAttendanceService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKStaffAttendance")
//    public List<TsmKStaffAttendanceDto> update(@RequestBody List<TsmKStaffAttendanceDto> dto) {
//        for (TsmKStaffAttendanceDto i:dto) {
//            if (i.getReference() == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (tsmKStaffAttendanceService.find(i.getReference()) == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKStaffAttendanceService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKStaffAttendance")
//    public List<TsmKStaffAttendanceDto> delete(@RequestBody List<TsmKStaffAttendanceDto> dto) {
//        for (TsmKStaffAttendanceDto i:dto) {
//            if (i.getId() == null) {
//                if (i.getReference() == null) {
//                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//                }
//                i = tsmKStaffAttendanceService.find(i.getReference());
//            }
//            i = tsmKStaffAttendanceService.find(i.getId());
//        }
//        dto = tsmKStaffAttendanceService.remove(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKStaffAttendance")
//    public TsmKStaffAttendanceDto find(@RequestBody TsmKStaffAttendanceDto dto) {
//        if (dto.getId() != null) {
//            TsmKStaffAttendanceDto that = tsmKStaffAttendanceService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmKStaffAttendanceDto that = tsmKStaffAttendanceService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }
//
//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffAttendance list")
//    public Page<TsmKStaffAttendanceDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmKStaffAttendanceDto> dtoPage = tsmKStaffAttendanceService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/user/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffAttendance list")
//    public Page<TsmKStaffAttendanceDto> fetchUser(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto user) {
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
//        Page<TsmKStaffAttendanceDto> dtoPage = tsmKStaffAttendanceService.findByUserActivePurgedIsNullOrderByIdDesc(user, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/staffRoster/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffAttendance list")
//    public Page<TsmKStaffAttendanceDto> fetchStaffRoster(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStaffRosterDto staffRoster) {
//        if (staffRoster.getId() != null) {
//            TsmKStaffRosterDto that = tsmKStaffRosterService.find(staffRoster.getId());
//            if (that != null) {
//                staffRoster = that;
//            }
//        } else if (staffRoster.getReference() != null) {
//            TsmKStaffRosterDto that = tsmKStaffRosterService.find(staffRoster.getReference());
//            if (that != null) {
//                staffRoster = that;
//            }
//        }
//        Page<TsmKStaffAttendanceDto> dtoPage = tsmKStaffAttendanceService.findByStaffRosterActivePurgedIsNullOrderByIdDesc(staffRoster, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/campaign/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffAttendance list")
//    public Page<TsmKStaffAttendanceDto> fetchCampaign(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto campaign) {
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
//        Page<TsmKStaffAttendanceDto> dtoPage = tsmKStaffAttendanceService.findByCampaignActivePurgedIsNullOrderByIdDesc(campaign, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/campaignZone/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffAttendance list")
//    public Page<TsmKStaffAttendanceDto> fetchCampaignZone(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignZoneDto campaignZone) {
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
//        Page<TsmKStaffAttendanceDto> dtoPage = tsmKStaffAttendanceService.findByCampaignZoneActivePurgedIsNullOrderByIdDesc(campaignZone, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffAttendance list")
//    public Page<TsmKStaffAttendanceDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStaffAttendanceDto TsmKStaffAttendanceDto) {
//        Page<TsmKStaffAttendanceDto> dtoPage = tsmKStaffAttendanceService.findByExampleOrderByIdDesc(TsmKStaffAttendanceDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKStaffAttendance list")
//    public Page<TsmKStaffAttendanceDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                 @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStaffAttendanceDto TsmKStaffAttendanceDto) throws ParseException {
//        Page<TsmKStaffAttendanceDto> dtoPage = tsmKStaffAttendanceService.findByExampleOrderByIdDesc(TsmKStaffAttendanceDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}