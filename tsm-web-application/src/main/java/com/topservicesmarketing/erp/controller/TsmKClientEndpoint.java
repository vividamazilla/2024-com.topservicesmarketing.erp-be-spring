package com.topservicesmarketing.erp.controller;


import com.topservicesmarketing.erp.dto.kernal.TsmKClientDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKClientService;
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
//@RequestMapping("/client")
@Api(value = "TsmKClient API Endpoint", description = "TsmKClient API Endpoint")
public class TsmKClientEndpoint {

//    @Autowired
//    TsmKClientService tsmKClientService;
//
//    @Autowired
//    TsmKUserService tsmKUserService;
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKClient")
//    public List<TsmKClientDto> create(@RequestBody List<TsmKClientDto> dto) {
//        for (TsmKClientDto i:dto) {
//            if (i.getId() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (i.getReference() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKClientService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKClient")
//    public List<TsmKClientDto> update(@RequestBody List<TsmKClientDto> dto) {
//        for (TsmKClientDto i:dto) {
//            if (i.getReference() == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (tsmKClientService.find(i.getReference()) == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKClientService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKClient")
//    public List<TsmKClientDto> delete(@RequestBody List<TsmKClientDto> dto) {
//        for (TsmKClientDto i:dto) {
//            if (i.getId() == null) {
//                if (i.getReference() == null) {
//                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//                }
//                i = tsmKClientService.find(i.getReference());
//            }
//            i = tsmKClientService.find(i.getId());
//        }
//        dto = tsmKClientService.remove(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKClient")
//    public TsmKClientDto find(@RequestBody TsmKClientDto dto) {
//        if (dto.getId() != null) {
//            TsmKClientDto that = tsmKClientService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmKClientDto that = tsmKClientService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }
//
//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKClient list")
//    public Page<TsmKClientDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmKClientDto> dtoPage = tsmKClientService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/salesFollowUp/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKClient list")
//    public Page<TsmKClientDto> fetchSalesFollowUp(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto salesFollowUp) {
//        if (salesFollowUp.getId() != null) {
//            TsmKUserDto that = tsmKUserService.find(salesFollowUp.getId());
//            if (that != null) {
//                salesFollowUp = that;
//            }
//        } else if (salesFollowUp.getReference() != null) {
//            TsmKUserDto that = tsmKUserService.find(salesFollowUp.getReference());
//            if (that != null) {
//                salesFollowUp = that;
//            }
//        }
//        Page<TsmKClientDto> dtoPage = tsmKClientService.findBySalesFollowUpActivePurgedIsNullOrderByIdDesc(salesFollowUp, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKClient list")
//    public Page<TsmKClientDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKClientDto TsmKClientDto) {
//        Page<TsmKClientDto> dtoPage = tsmKClientService.findByExampleOrderByIdDesc(TsmKClientDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKClient list")
//    public Page<TsmKClientDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                 @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKClientDto TsmKClientDto) throws ParseException {
//        Page<TsmKClientDto> dtoPage = tsmKClientService.findByExampleOrderByIdDesc(TsmKClientDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}