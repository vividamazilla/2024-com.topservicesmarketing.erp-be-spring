package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignZoneDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKStaffRosterDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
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
@RequestMapping("/staffRoster")
@Api(value = "TsmKStaffRoster API Endpoint", description = "TsmKStaffRoster API Endpoint")
public class TsmKStaffRosterEndpoint {

      @Autowired
      TsmKStaffRosterService tsmKStaffRosterService;

      @Autowired
      TsmKUserService tsmKUserService;

      @Autowired
      TsmKCampaignService tsmKCampaignService;

      @Autowired
      TsmKCampaignZoneService tsmKCampaignZoneService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmKStaffRoster")
      public List<TsmKStaffRosterDto> create(@RequestBody List<TsmKStaffRosterDto> dto) {
          for (TsmKStaffRosterDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKStaffRosterService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmKStaffRoster")
      public List<TsmKStaffRosterDto> update(@RequestBody List<TsmKStaffRosterDto> dto) {
          for (TsmKStaffRosterDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmKStaffRosterService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKStaffRosterService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmKStaffRoster")
      public List<TsmKStaffRosterDto> delete(@RequestBody List<TsmKStaffRosterDto> dto) {
          for (TsmKStaffRosterDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmKStaffRosterService.find(i.getReference());
              }
              i = tsmKStaffRosterService.find(i.getId());
          }
          dto = tsmKStaffRosterService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmKStaffRoster")
      public TsmKStaffRosterDto find(@RequestBody TsmKStaffRosterDto dto) {
          if (dto.getId() != null) {
              TsmKStaffRosterDto that = tsmKStaffRosterService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmKStaffRosterDto that = tsmKStaffRosterService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKStaffRoster list")
      public Page<TsmKStaffRosterDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
          Page<TsmKStaffRosterDto> dtoPage = tsmKStaffRosterService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/user/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKStaffRoster list")
      public Page<TsmKStaffRosterDto> fetchUser(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto user) {
          if (user.getId() != null) {
              TsmKUserDto that = tsmKUserService.find(user.getId());
              if (that != null) {
                  user = that;
              }
          } else if (user.getReference() != null) {
              TsmKUserDto that = tsmKUserService.find(user.getReference());
              if (that != null) {
                  user = that;
              }
          }
          Page<TsmKStaffRosterDto> dtoPage = tsmKStaffRosterService.findByUserActivePurgedIsNullOrderByIdDesc(user, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/campaign/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKStaffRoster list")
      public Page<TsmKStaffRosterDto> fetchCampaign(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto campaign) {
          if (campaign.getId() != null) {
              TsmKCampaignDto that = tsmKCampaignService.find(campaign.getId());
              if (that != null) {
                  campaign = that;
              }
          } else if (campaign.getReference() != null) {
              TsmKCampaignDto that = tsmKCampaignService.find(campaign.getReference());
              if (that != null) {
                  campaign = that;
              }
          }
          Page<TsmKStaffRosterDto> dtoPage = tsmKStaffRosterService.findByCampaignActivePurgedIsNullOrderByIdDesc(campaign, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/campaignZone/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKStaffRoster list")
      public Page<TsmKStaffRosterDto> fetchCampaignZone(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignZoneDto campaignZone) {
          if (campaignZone.getId() != null) {
              TsmKCampaignZoneDto that = tsmKCampaignZoneService.find(campaignZone.getId());
              if (that != null) {
                  campaignZone = that;
              }
          } else if (campaignZone.getReference() != null) {
              TsmKCampaignZoneDto that = tsmKCampaignZoneService.find(campaignZone.getReference());
              if (that != null) {
                  campaignZone = that;
              }
          }
          Page<TsmKStaffRosterDto> dtoPage = tsmKStaffRosterService.findByCampaignZoneActivePurgedIsNullOrderByIdDesc(campaignZone, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKStaffRoster list")
      public Page<TsmKStaffRosterDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStaffRosterDto TsmKStaffRosterDto) {
          Page<TsmKStaffRosterDto> dtoPage = tsmKStaffRosterService.findByExampleOrderByIdDesc(TsmKStaffRosterDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKStaffRoster list")
      public Page<TsmKStaffRosterDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStaffRosterDto TsmKStaffRosterDto) throws ParseException {
          Page<TsmKStaffRosterDto> dtoPage = tsmKStaffRosterService.findByExampleOrderByIdDesc(TsmKStaffRosterDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}