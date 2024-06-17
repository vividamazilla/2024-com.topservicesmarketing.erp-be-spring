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
//@RequestMapping("/user")
@Api(value = "TsmKUser API Endpoint", description = "TsmKUser API Endpoint")
public class TsmKUserEndpoint {

//    @Autowired
//    TsmKUserService tsmKUserService;
//
//    @Autowired
//    TsmKClientService tsmKClientService;
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKUser")
//    public List<TsmKUserDto> create(@RequestBody List<TsmKUserDto> dto) {
//        for (TsmKUserDto i:dto) {
//            if (i.getId() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (i.getReference() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKUserService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKUser")
//    public List<TsmKUserDto> update(@RequestBody List<TsmKUserDto> dto) {
//        for (TsmKUserDto i:dto) {
//            if (i.getReference() == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (tsmKUserService.find(i.getReference()) == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKUserService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKUser")
//    public List<TsmKUserDto> delete(@RequestBody List<TsmKUserDto> dto) {
//        for (TsmKUserDto i:dto) {
//            if (i.getId() == null) {
//                if (i.getReference() == null) {
//                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//                }
//                i = tsmKUserService.find(i.getReference());
//            }
//            i = tsmKUserService.find(i.getId());
//        }
//        dto = tsmKUserService.remove(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKUser")
//    public TsmKUserDto find(@RequestBody TsmKUserDto dto) {
//        if (dto.getId() != null) {
//            TsmKUserDto that = tsmKUserService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmKUserDto that = tsmKUserService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }
//
//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKUser list")
//    public Page<TsmKUserDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmKUserDto> dtoPage = tsmKUserService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/client/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKUser list")
//    public Page<TsmKUserDto> fetchClient(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKClientDto client) {
//        if (client.getId() != null) {
//            TsmKClientDto that = tsmKClientService.find(client.getId());
//            if (that != null) {
//                client = that;
//            }
//        } else if (client.getReference() != null) {
//            TsmKClientDto that = tsmKClientService.find(client.getReference());
//            if (that != null) {
//                client = that;
//            }
//        }
//        Page<TsmKUserDto> dtoPage = tsmKUserService.findByClientActivePurgedIsNullOrderByIdDesc(client, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKUser list")
//    public Page<TsmKUserDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto TsmKUserDto) {
//        Page<TsmKUserDto> dtoPage = tsmKUserService.findByExampleOrderByIdDesc(TsmKUserDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKUser list")
//    public Page<TsmKUserDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                 @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto TsmKUserDto) throws ParseException {
//        Page<TsmKUserDto> dtoPage = tsmKUserService.findByExampleOrderByIdDesc(TsmKUserDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}