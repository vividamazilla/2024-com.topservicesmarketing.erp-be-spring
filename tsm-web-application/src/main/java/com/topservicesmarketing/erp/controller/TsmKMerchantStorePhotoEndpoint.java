package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantStorePhotoDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantStorePhotoService;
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
@RequestMapping("/merchantStorePhoto")
@Api(value = "TsmKMerchantStorePhoto API Endpoint", description = "TsmKMerchantStorePhoto API Endpoint")
public class TsmKMerchantStorePhotoEndpoint {

    @Autowired
    TsmKMerchantStorePhotoService tsmKMerchantStorePhotoService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKMerchantStorePhoto")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantStorePhotoDto> create(@RequestBody List<TsmKMerchantStorePhotoDto> dto) {
      for (TsmKMerchantStorePhotoDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKMerchantStorePhotoService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKMerchantStorePhoto")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantStorePhotoDto> update(@RequestBody List<TsmKMerchantStorePhotoDto> dto) {
      for (TsmKMerchantStorePhotoDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKMerchantStorePhotoService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKMerchantStorePhotoService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKMerchantStorePhoto")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKMerchantStorePhotoDto> delete(@RequestBody List<TsmKMerchantStorePhotoDto> dto) {
      for (TsmKMerchantStorePhotoDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKMerchantStorePhotoService.find(i.getReference());
          }
          i = tsmKMerchantStorePhotoService.find(i.getId());
      }
      dto = tsmKMerchantStorePhotoService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKMerchantStorePhoto")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKMerchantStorePhotoDto find(@RequestBody TsmKMerchantStorePhotoDto dto) {
      if (dto.getId() != null) {
          TsmKMerchantStorePhotoDto that = tsmKMerchantStorePhotoService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKMerchantStorePhotoDto that = tsmKMerchantStorePhotoService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantStorePhoto list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantStorePhotoDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKMerchantStorePhotoDto> dtoPage = tsmKMerchantStorePhotoService.findAllByPurgedIsNullOrderByIdDesc(page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantStorePhoto list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantStorePhotoDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantStorePhotoDto TsmKMerchantStorePhotoDto) {
      Page<TsmKMerchantStorePhotoDto> dtoPage = tsmKMerchantStorePhotoService.findByExampleOrderByIdDesc(TsmKMerchantStorePhotoDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKMerchantStorePhoto list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKMerchantStorePhotoDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantStorePhotoDto TsmKMerchantStorePhotoDto) throws ParseException {
      Page<TsmKMerchantStorePhotoDto> dtoPage = tsmKMerchantStorePhotoService.findByExampleOrderByIdDesc(TsmKMerchantStorePhotoDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }
}