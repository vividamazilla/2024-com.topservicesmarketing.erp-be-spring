package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKProductPhotoDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.TsmKProductPhotoService;
import com.topservicesmarketing.erp.service.kernal.TsmKProductService;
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
//@RequestMapping("/productPhoto")
@Api(value = "TsmKProductPhoto API Endpoint", description = "TsmKProductPhoto API Endpoint")
public class TsmKProductPhotoEndpoint {

//    @Autowired
//    TsmKProductPhotoService tsmKProductPhotoService;
//
//    @Autowired
//    TsmKProductService tsmKProductService;
//
//    @RequestMapping(value = "/create", method = RequestMethod.POST)
//    @ApiOperation("Create the TsmKProductPhoto")
//    public List<TsmKProductPhotoDto> create(@RequestBody List<TsmKProductPhotoDto> dto) {
//        for (TsmKProductPhotoDto i:dto) {
//            if (i.getId() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (i.getReference() != null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKProductPhotoService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/update", method = RequestMethod.PUT)
//    @ApiOperation("Update the TsmKProductPhoto")
//    public List<TsmKProductPhotoDto> update(@RequestBody List<TsmKProductPhotoDto> dto) {
//        for (TsmKProductPhotoDto i:dto) {
//            if (i.getReference() == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            if (tsmKProductPhotoService.find(i.getReference()) == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//        }
//        dto = tsmKProductPhotoService.save(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//    @ApiOperation("Delete the TsmKProductPhoto")
//    public List<TsmKProductPhotoDto> delete(@RequestBody List<TsmKProductPhotoDto> dto) {
//        for (TsmKProductPhotoDto i:dto) {
//            if (i.getId() == null) {
//                if (i.getReference() == null) {
//                    throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//                }
//                i = tsmKProductPhotoService.find(i.getReference());
//            }
//            i = tsmKProductPhotoService.find(i.getId());
//        }
//        dto = tsmKProductPhotoService.remove(dto);
//        return dto;
//    }
//
//    @RequestMapping(value = "", method = RequestMethod.GET)
//    @ApiOperation("Find the TsmKProductPhoto")
//    public TsmKProductPhotoDto find(@RequestBody TsmKProductPhotoDto dto) {
//        if (dto.getId() != null) {
//            TsmKProductPhotoDto that = tsmKProductPhotoService.find(dto.getId());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        if (dto.getReference() != null) {
//            TsmKProductPhotoDto that = tsmKProductPhotoService.find(dto.getReference());
//            if (that == null) {
//                throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//            }
//            return that;
//        }
//        throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
//    }
//
////      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
////      @ApiOperation("Fetch the TsmKProductPhoto list")
////      public Page<TsmKProductPhotoDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
////          Page<TsmKProductPhotoDto> dtoPage = tsmKProductPhotoService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
////          return dtoPage;
////      }
//
////      @RequestMapping(value = "/search/product/{page}/{size}", method = RequestMethod.GET)
////      @ApiOperation("Fetch the TsmKProductPhoto list")
////      public Page<TsmKProductPhotoDto> fetchProduct(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductDto product) {
////          if (product.getId() != null) {
////              TsmKProductDto that = tsmKProductService.find(product.getId());
////              if (that != null) {
////                  product = that;
////              }
////          } else if (product.getReference() != null) {
////              TsmKProductDto that = tsmKProductService.find(product.getReference());
////              if (that != null) {
////                  product = that;
////              }
////          }
////          Page<TsmKProductPhotoDto> dtoPage = tsmKProductPhotoService.findByProductActivePurgedIsNullOrderByIdDesc(product, 1, page, size);
////          return dtoPage;
////      }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKProductPhoto list")
//    public Page<TsmKProductPhotoDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductPhotoDto TsmKProductPhotoDto) {
//        Page<TsmKProductPhotoDto> dtoPage = tsmKProductPhotoService.findByExampleOrderByIdDesc(TsmKProductPhotoDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKProductPhoto list")
//    public Page<TsmKProductPhotoDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                 @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductPhotoDto TsmKProductPhotoDto) throws ParseException {
//        Page<TsmKProductPhotoDto> dtoPage = tsmKProductPhotoService.findByExampleOrderByIdDesc(TsmKProductPhotoDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}