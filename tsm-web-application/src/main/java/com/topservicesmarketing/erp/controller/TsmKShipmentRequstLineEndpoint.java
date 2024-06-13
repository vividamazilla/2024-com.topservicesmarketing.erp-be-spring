package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKShipmentRequestDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKShipmentRequstLineDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductTypeDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;

import com.topservicesmarketing.erp.service.miscellaneous.TsmLProductTypeService;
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
@RequestMapping("/shipmentRequstLine")
@Api(value = "TsmKShipmentRequstLine API Endpoint", description = "TsmKShipmentRequstLine API Endpoint")
public class TsmKShipmentRequstLineEndpoint {

      @Autowired
      TsmKShipmentRequstLineService tsmKShipmentRequstLineService;

      @Autowired
      TsmKShipmentRequestService tsmKShipmentRequestService;

      @Autowired
      TsmKProductService tsmKProductService;

      @Autowired
      TsmLProductTypeService tsmLProductTypeService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmKShipmentRequstLine")
      public List<TsmKShipmentRequstLineDto> create(@RequestBody List<TsmKShipmentRequstLineDto> dto) {
          for (TsmKShipmentRequstLineDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKShipmentRequstLineService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmKShipmentRequstLine")
      public List<TsmKShipmentRequstLineDto> update(@RequestBody List<TsmKShipmentRequstLineDto> dto) {
          for (TsmKShipmentRequstLineDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmKShipmentRequstLineService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKShipmentRequstLineService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmKShipmentRequstLine")
      public List<TsmKShipmentRequstLineDto> delete(@RequestBody List<TsmKShipmentRequstLineDto> dto) {
          for (TsmKShipmentRequstLineDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmKShipmentRequstLineService.find(i.getReference());
              }
              i = tsmKShipmentRequstLineService.find(i.getId());
          }
          dto = tsmKShipmentRequstLineService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmKShipmentRequstLine")
      public TsmKShipmentRequstLineDto find(@RequestBody TsmKShipmentRequstLineDto dto) {
          if (dto.getId() != null) {
              TsmKShipmentRequstLineDto that = tsmKShipmentRequstLineService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmKShipmentRequstLineDto that = tsmKShipmentRequstLineService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

//      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequstLine list")
//      public Page<TsmKShipmentRequstLineDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//          Page<TsmKShipmentRequstLineDto> dtoPage = tsmKShipmentRequstLineService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/shipmentRequest/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequstLine list")
//      public Page<TsmKShipmentRequstLineDto> fetchShipmentRequest(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKShipmentRequestDto shipmentRequest) {
//          if (shipmentRequest.getId() != null) {
//              TsmKShipmentRequestDto that = tsmKShipmentRequestService.find(shipmentRequest.getId());
//              if (that != null) {
//                  shipmentRequest = that;
//              }
//          } else if (shipmentRequest.getReference() != null) {
//              TsmKShipmentRequestDto that = tsmKShipmentRequestService.find(shipmentRequest.getReference());
//              if (that != null) {
//                  shipmentRequest = that;
//              }
//          }
//          Page<TsmKShipmentRequstLineDto> dtoPage = tsmKShipmentRequstLineService.findByShipmentRequestActivePurgedIsNullOrderByIdDesc(shipmentRequest, 1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/product/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequstLine list")
//      public Page<TsmKShipmentRequstLineDto> fetchProduct(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductDto product) {
//          if (product.getId() != null) {
//              TsmKProductDto that = tsmKProductService.find(product.getId());
//              if (that != null) {
//                  product = that;
//              }
//          } else if (product.getReference() != null) {
//              TsmKProductDto that = tsmKProductService.find(product.getReference());
//              if (that != null) {
//                  product = that;
//              }
//          }
//          Page<TsmKShipmentRequstLineDto> dtoPage = tsmKShipmentRequstLineService.findByProductActivePurgedIsNullOrderByIdDesc(product, 1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/productType/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequstLine list")
//      public Page<TsmKShipmentRequstLineDto> fetchProductType(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLProductTypeDto productType) {
//          if (productType.getId() != null) {
//              TsmLProductTypeDto that = tsmLProductTypeService.find(productType.getId());
//              if (that != null) {
//                  productType = that;
//              }
//          } else if (productType.getReference() != null) {
//              TsmLProductTypeDto that = tsmLProductTypeService.find(productType.getReference());
//              if (that != null) {
//                  productType = that;
//              }
//          }
//          Page<TsmKShipmentRequstLineDto> dtoPage = tsmKShipmentRequstLineService.findByProductTypeActivePurgedIsNullOrderByIdDesc(productType, 1, page, size);
//          return dtoPage;
//      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKShipmentRequstLine list")
      public Page<TsmKShipmentRequstLineDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKShipmentRequstLineDto TsmKShipmentRequstLineDto) {
          Page<TsmKShipmentRequstLineDto> dtoPage = tsmKShipmentRequstLineService.findByExampleOrderByIdDesc(TsmKShipmentRequstLineDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKShipmentRequstLine list")
      public Page<TsmKShipmentRequstLineDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKShipmentRequstLineDto TsmKShipmentRequstLineDto) throws ParseException {
          Page<TsmKShipmentRequstLineDto> dtoPage = tsmKShipmentRequstLineService.findByExampleOrderByIdDesc(TsmKShipmentRequstLineDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}