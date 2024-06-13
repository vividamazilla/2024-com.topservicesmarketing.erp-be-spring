package com.topservicesmarketing.erp.controller;


import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLDeliverStatusDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLPaymentStatusDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
import com.topservicesmarketing.erp.service.miscellaneous.*;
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
@RequestMapping("/shipmentRequest")
@Api(value = "TsmKShipmentRequest API Endpoint", description = "TsmKShipmentRequest API Endpoint")
public class TsmKShipmentRequestEndpoint {

      @Autowired
      TsmKShipmentRequestService tsmKShipmentRequestService;

      @Autowired
      TsmKUserService tsmKUserService;

      @Autowired
      TsmKCampaignService tsmKCampaignService;

      @Autowired
      TsmKMerchantService tsmKMerchantService;

      @Autowired
      TsmKStoreService tsmKStoreService;

      @Autowired
      TsmKStoreZoneService tsmKStoreZoneService;

      @Autowired
      TsmLPaymentStatusService tsmLPaymentStatusService;

      @Autowired
      TsmLDeliverStatusService tsmLDeliverStatusService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmKShipmentRequest")
      public List<TsmKShipmentRequestDto> create(@RequestBody List<TsmKShipmentRequestDto> dto) {
          for (TsmKShipmentRequestDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKShipmentRequestService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmKShipmentRequest")
      public List<TsmKShipmentRequestDto> update(@RequestBody List<TsmKShipmentRequestDto> dto) {
          for (TsmKShipmentRequestDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmKShipmentRequestService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKShipmentRequestService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmKShipmentRequest")
      public List<TsmKShipmentRequestDto> delete(@RequestBody List<TsmKShipmentRequestDto> dto) {
          for (TsmKShipmentRequestDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmKShipmentRequestService.find(i.getReference());
              }
              i = tsmKShipmentRequestService.find(i.getId());
          }
          dto = tsmKShipmentRequestService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmKShipmentRequest")
      public TsmKShipmentRequestDto find(@RequestBody TsmKShipmentRequestDto dto) {
          if (dto.getId() != null) {
              TsmKShipmentRequestDto that = tsmKShipmentRequestService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmKShipmentRequestDto that = tsmKShipmentRequestService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

//      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequest list")
//      public Page<TsmKShipmentRequestDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//          Page<TsmKShipmentRequestDto> dtoPage = tsmKShipmentRequestService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//          return dtoPage;
//      }
//
//      @RequestMapping(value = "/search/user/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequest list")
//      public Page<TsmKShipmentRequestDto> fetchUser(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKUserDto user) {
//          if (user.getId() != null) {
//              TsmKUserDto that = tsmKUserService.find(user.getId());
//              if (that != null) {
//                  user = that;
//              }
//          } else if (user.getReference() != null) {
//              TsmKUserDto that = tsmKUserService.find(user.getReference());
//              if (that != null) {
//                  user = that;
//              }
//          }
//          Page<TsmKShipmentRequestDto> dtoPage = tsmKShipmentRequestService.findByUserActivePurgedIsNullOrderByIdDesc(user, 1, page, size);
//          return dtoPage;
//      }
//
//      @RequestMapping(value = "/search/campaign/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequest list")
//      public Page<TsmKShipmentRequestDto> fetchCampaign(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto campaign) {
//          if (campaign.getId() != null) {
//              TsmKCampaignDto that = tsmKCampaignService.find(campaign.getId());
//              if (that != null) {
//                  campaign = that;
//              }
//          } else if (campaign.getReference() != null) {
//              TsmKCampaignDto that = tsmKCampaignService.find(campaign.getReference());
//              if (that != null) {
//                  campaign = that;
//              }
//          }
//          Page<TsmKShipmentRequestDto> dtoPage = tsmKShipmentRequestService.findByCampaignActivePurgedIsNullOrderByIdDesc(campaign, 1, page, size);
//          return dtoPage;
//      }
//
//      @RequestMapping(value = "/search/merchant/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequest list")
//      public Page<TsmKShipmentRequestDto> fetchMerchant(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDto merchant) {
//          if (merchant.getId() != null) {
//              TsmKMerchantDto that = tsmKMerchantService.find(merchant.getId());
//              if (that != null) {
//                  merchant = that;
//              }
//          } else if (merchant.getReference() != null) {
//              TsmKMerchantDto that = tsmKMerchantService.find(merchant.getReference());
//              if (that != null) {
//                  merchant = that;
//              }
//          }
//          Page<TsmKShipmentRequestDto> dtoPage = tsmKShipmentRequestService.findByMerchantActivePurgedIsNullOrderByIdDesc(merchant, 1, page, size);
//          return dtoPage;
//      }
//
//      @RequestMapping(value = "/search/store/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequest list")
//      public Page<TsmKShipmentRequestDto> fetchStore(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreDto store) {
//          if (store.getId() != null) {
//              TsmKStoreDto that = tsmKStoreService.find(store.getId());
//              if (that != null) {
//                  store = that;
//              }
//          } else if (store.getReference() != null) {
//              TsmKStoreDto that = tsmKStoreService.find(store.getReference());
//              if (that != null) {
//                  store = that;
//              }
//          }
//          Page<TsmKShipmentRequestDto> dtoPage = tsmKShipmentRequestService.findByStoreActivePurgedIsNullOrderByIdDesc(store, 1, page, size);
//          return dtoPage;
//      }
//
//      @RequestMapping(value = "/search/storeZone/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequest list")
//      public Page<TsmKShipmentRequestDto> fetchStoreZone(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreZoneDto storeZone) {
//          if (storeZone.getId() != null) {
//              TsmKStoreZoneDto that = tsmKStoreZoneService.find(storeZone.getId());
//              if (that != null) {
//                  storeZone = that;
//              }
//          } else if (storeZone.getReference() != null) {
//              TsmKStoreZoneDto that = tsmKStoreZoneService.find(storeZone.getReference());
//              if (that != null) {
//                  storeZone = that;
//              }
//          }
//          Page<TsmKShipmentRequestDto> dtoPage = tsmKShipmentRequestService.findByStoreZoneActivePurgedIsNullOrderByIdDesc(storeZone, 1, page, size);
//          return dtoPage;
//      }
//
//      @RequestMapping(value = "/search/paymentStatus/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequest list")
//      public Page<TsmKShipmentRequestDto> fetchPaymentStatus(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLPaymentStatusDto paymentStatus) {
//          if (paymentStatus.getId() != null) {
//              TsmLPaymentStatusDto that = tsmLPaymentStatusService.find(paymentStatus.getId());
//              if (that != null) {
//                  paymentStatus = that;
//              }
//          } else if (paymentStatus.getReference() != null) {
//              TsmLPaymentStatusDto that = tsmLPaymentStatusService.find(paymentStatus.getReference());
//              if (that != null) {
//                  paymentStatus = that;
//              }
//          }
//          Page<TsmKShipmentRequestDto> dtoPage = tsmKShipmentRequestService.findByPaymentStatusActivePurgedIsNullOrderByIdDesc(paymentStatus, 1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/deliverStatus/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentRequest list")
//      public Page<TsmKShipmentRequestDto> fetchDeliverStatus(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLDeliverStatusDto deliverStatus) {
//          if (deliverStatus.getId() != null) {
//              TsmLDeliverStatusDto that = tsmLDeliverStatusService.find(deliverStatus.getId());
//              if (that != null) {
//                  deliverStatus = that;
//              }
//          } else if (deliverStatus.getReference() != null) {
//              TsmLDeliverStatusDto that = tsmLDeliverStatusService.find(deliverStatus.getReference());
//              if (that != null) {
//                  deliverStatus = that;
//              }
//          }
//          Page<TsmKShipmentRequestDto> dtoPage = tsmKShipmentRequestService.findByDeliverStatusActivePurgedIsNullOrderByIdDesc(deliverStatus, 1, page, size);
//          return dtoPage;
//      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKShipmentRequest list")
      public Page<TsmKShipmentRequestDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKShipmentRequestDto TsmKShipmentRequestDto) {
          Page<TsmKShipmentRequestDto> dtoPage = tsmKShipmentRequestService.findByExampleOrderByIdDesc(TsmKShipmentRequestDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKShipmentRequest list")
      public Page<TsmKShipmentRequestDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKShipmentRequestDto TsmKShipmentRequestDto) throws ParseException {
          Page<TsmKShipmentRequestDto> dtoPage = tsmKShipmentRequestService.findByExampleOrderByIdDesc(TsmKShipmentRequestDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}