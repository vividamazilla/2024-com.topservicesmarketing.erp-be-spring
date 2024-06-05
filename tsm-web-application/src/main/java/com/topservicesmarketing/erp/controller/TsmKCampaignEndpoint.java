package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignZoneDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKCampaignService;
import com.topservicesmarketing.erp.service.kernal.TsmKCampaignZoneService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.List;

/**
 * Created by Tree.Yip on 24/04/2024 06:10:28.
 */
//@RestController
@RequestMapping("/campaign")
@Api(value = "TsmKCampaign API Endpoint", description = "TsmKCampaign API Endpoint")
public class TsmKCampaignEndpoint {

    @Autowired
    TsmKCampaignService tsmKCampaignService;

    @Autowired
    TsmKCampaignZoneService tsmKCampaignZoneService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKCampaign")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKCampaignDto> create(@RequestBody List<TsmKCampaignDto> dto) {
      for (TsmKCampaignDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKCampaignService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKCampaign")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKCampaignDto> update(@RequestBody List<TsmKCampaignDto> dto) {
      for (TsmKCampaignDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKCampaignService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKCampaignService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKCampaign")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKCampaignDto> delete(@RequestBody List<TsmKCampaignDto> dto) {
      for (TsmKCampaignDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKCampaignService.find(i.getReference());
          }
          i = tsmKCampaignService.find(i.getId());
      }
      dto = tsmKCampaignService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKCampaign")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKCampaignDto find(@RequestBody TsmKCampaignDto dto) {
      if (dto.getId() != null) {
          TsmKCampaignDto that = tsmKCampaignService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKCampaignDto that = tsmKCampaignService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKCampaignDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKCampaignDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto TsmKCampaignDto) {
      Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByExampleOrderByIdDesc(TsmKCampaignDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKCampaignDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto TsmKCampaignDto) throws ParseException {
      Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByExampleOrderByIdDesc(TsmKCampaignDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/campaign/zone/campaign/zone/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKCampaignZone")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKCampaignZoneDto> createCampaignZone(@RequestBody List<TsmKCampaignZoneDto> dto) {
        for (TsmKCampaignZoneDto i:dto) {
            if (i.getId() != null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            if (i.getReference() != null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
        }
        dto = tsmKCampaignZoneService.save(dto);
        return dto;
    }

//    @RequestMapping(value = "/campaign/zone/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKCampaignZone")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKCampaignZoneDto> updateCampaignZone(@RequestBody List<TsmKCampaignZoneDto> dto) {
        for (TsmKCampaignZoneDto i:dto) {
            if (i.getReference() == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            if (tsmKCampaignZoneService.find(i.getReference()) == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
        }
        dto = tsmKCampaignZoneService.save(dto);
        return dto;
    }

//    @RequestMapping(value = "/campaign/zone/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKCampaignZone")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKCampaignZoneDto> deleteCampaignZone(@RequestBody List<TsmKCampaignZoneDto> dto) {
        for (TsmKCampaignZoneDto i:dto) {
            if (i.getId() == null) {
                if (i.getReference() == null) {
                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                }
                i = tsmKCampaignZoneService.find(i.getReference());
            }
            i = tsmKCampaignZoneService.find(i.getId());
        }
        dto = tsmKCampaignZoneService.remove(dto);
        return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKCampaignZone")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKCampaignZoneDto findCampaignZone(@RequestBody TsmKCampaignZoneDto dto) {
        if (dto.getId() != null) {
            TsmKCampaignZoneDto that = tsmKCampaignZoneService.find(dto.getId());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        if (dto.getReference() != null) {
            TsmKCampaignZoneDto that = tsmKCampaignZoneService.find(dto.getReference());
            if (that == null) {
                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
            }
            return that;
        }
        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/campaign/zone/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaignZone list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKCampaignZoneDto> fetchCampaignZone(@PathVariable Integer page, @PathVariable Integer size) {
        Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
        return dtoPage;
    }

//    @RequestMapping(value = "/campaign/zone/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaignZone list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKCampaignZoneDto> fetchCampaignZoneBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignZoneDto TsmKCampaignZoneDto) {
        Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByExampleOrderByIdDesc(TsmKCampaignZoneDto, page, size);
        return dtoPage;
    }

//    @RequestMapping(value = "/campaign/zone/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaignZone list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKCampaignZoneDto> fetchCampaignZoneBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                         @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignZoneDto TsmKCampaignZoneDto) throws ParseException {
        Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByExampleOrderByIdDesc(TsmKCampaignZoneDto, dateFrom, dateTo, page, size);
        return dtoPage;
    }
}