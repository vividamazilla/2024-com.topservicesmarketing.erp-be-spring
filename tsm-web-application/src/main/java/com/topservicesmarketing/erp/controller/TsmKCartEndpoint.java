package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKCartDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKCartService;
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
@RequestMapping("/cart")
@Api(value = "TsmKCart API Endpoint", description = "TsmKCart API Endpoint")
public class TsmKCartEndpoint {

    @Autowired
    TsmKCartService tsmKCartService;

//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKCart")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKCartDto> create(@RequestBody List<TsmKCartDto> dto) {
      for (TsmKCartDto i:dto) {
          if (i.getId() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (i.getReference() != null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKCartService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKCart")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKCartDto> update(@RequestBody List<TsmKCartDto> dto) {
      for (TsmKCartDto i:dto) {
          if (i.getReference() == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          if (tsmKCartService.find(i.getReference()) == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
      }
      dto = tsmKCartService.save(dto);
      return dto;
    }

//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKCart")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public List<TsmKCartDto> delete(@RequestBody List<TsmKCartDto> dto) {
      for (TsmKCartDto i:dto) {
          if (i.getId() == null) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              i = tsmKCartService.find(i.getReference());
          }
          i = tsmKCartService.find(i.getId());
      }
      dto = tsmKCartService.remove(dto);
      return dto;
    }

//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKCart")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public TsmKCartDto find(@RequestBody TsmKCartDto dto) {
      if (dto.getId() != null) {
          TsmKCartDto that = tsmKCartService.find(dto.getId());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      if (dto.getReference() != null) {
          TsmKCartDto that = tsmKCartService.find(dto.getReference());
          if (that == null) {
              throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
          }
          return that;
      }
      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
    }

//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCart list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKCartDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
      Page<TsmKCartDto> dtoPage = tsmKCartService.findAllByPurgedIsNullOrderByIdDesc(page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCart list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKCartDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCartDto TsmKCartDto) {
      Page<TsmKCartDto> dtoPage = tsmKCartService.findByExampleOrderByIdDesc(TsmKCartDto, page, size);
      return dtoPage;
    }

//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCart list")
//    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN')")
    public Page<TsmKCartDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                               @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCartDto TsmKCartDto) throws ParseException {
      Page<TsmKCartDto> dtoPage = tsmKCartService.findByExampleOrderByIdDesc(TsmKCartDto, dateFrom, dateTo, page, size);
      return dtoPage;
    }
}