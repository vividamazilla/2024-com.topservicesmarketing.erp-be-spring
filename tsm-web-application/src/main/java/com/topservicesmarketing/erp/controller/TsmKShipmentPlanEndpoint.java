package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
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
@RequestMapping("/shipmentPlan")
@Api(value = "TsmKShipmentPlan API Endpoint", description = "TsmKShipmentPlan API Endpoint")
public class TsmKShipmentPlanEndpoint {

      @Autowired
      TsmKShipmentPlanService tsmKShipmentPlanService;

      @Autowired
      TsmKCampaignService tsmKCampaignService;

      @Autowired
      TsmKMerchantService tsmKMerchantService;

      @Autowired
      TsmKStoreService tsmKStoreService;

      @Autowired
      TsmKStoreZoneService tsmKStoreZoneService;

      @Autowired
      TsmKProductService tsmKProductService;

      @RequestMapping(value = "/create", method = RequestMethod.POST)
      @ApiOperation("Create the TsmKShipmentPlan")
      public List<TsmKShipmentPlanDto> create(@RequestBody List<TsmKShipmentPlanDto> dto) {
          for (TsmKShipmentPlanDto i:dto) {
              if (i.getId() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (i.getReference() != null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKShipmentPlanService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/update", method = RequestMethod.PUT)
      @ApiOperation("Update the TsmKShipmentPlan")
      public List<TsmKShipmentPlanDto> update(@RequestBody List<TsmKShipmentPlanDto> dto) {
          for (TsmKShipmentPlanDto i:dto) {
              if (i.getReference() == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              if (tsmKShipmentPlanService.find(i.getReference()) == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
          }
          dto = tsmKShipmentPlanService.save(dto);
          return dto;
      }

      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
      @ApiOperation("Delete the TsmKShipmentPlan")
      public List<TsmKShipmentPlanDto> delete(@RequestBody List<TsmKShipmentPlanDto> dto) {
          for (TsmKShipmentPlanDto i:dto) {
              if (i.getId() == null) {
                  if (i.getReference() == null) {
                      throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
                  }
                  i = tsmKShipmentPlanService.find(i.getReference());
              }
              i = tsmKShipmentPlanService.find(i.getId());
          }
          dto = tsmKShipmentPlanService.remove(dto);
          return dto;
      }

      @RequestMapping(value = "", method = RequestMethod.GET)
      @ApiOperation("Find the TsmKShipmentPlan")
      public TsmKShipmentPlanDto find(@RequestBody TsmKShipmentPlanDto dto) {
          if (dto.getId() != null) {
              TsmKShipmentPlanDto that = tsmKShipmentPlanService.find(dto.getId());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          if (dto.getReference() != null) {
              TsmKShipmentPlanDto that = tsmKShipmentPlanService.find(dto.getReference());
              if (that == null) {
                  throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
              }
              return that;
          }
          throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
      }

//      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentPlan list")
//      public Page<TsmKShipmentPlanDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//          Page<TsmKShipmentPlanDto> dtoPage = tsmKShipmentPlanService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/user/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentPlan list")
//      public Page<TsmKShipmentPlanDto> fetchUser(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto user) {
//          if (user.getId() != null) {
//              TsmKCampaignDto that = tsmKCampaignService.find(user.getId());
//              if (that != null) {
//                  user = that;
//              }
//          } else if (user.getReference() != null) {
//              TsmKCampaignDto that = tsmKCampaignService.find(user.getReference());
//              if (that != null) {
//                  user = that;
//              }
//          }
//          Page<TsmKShipmentPlanDto> dtoPage = tsmKShipmentPlanService.findByUserActivePurgedIsNullOrderByIdDesc(user, 1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/campaign/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentPlan list")
//      public Page<TsmKShipmentPlanDto> fetchCampaign(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto campaign) {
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
//          Page<TsmKShipmentPlanDto> dtoPage = tsmKShipmentPlanService.findByCampaignActivePurgedIsNullOrderByIdDesc(campaign, 1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/merchant/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentPlan list")
//      public Page<TsmKShipmentPlanDto> fetchMerchant(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDto merchant) {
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
//          Page<TsmKShipmentPlanDto> dtoPage = tsmKShipmentPlanService.findByMerchantActivePurgedIsNullOrderByIdDesc(merchant, 1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/store/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentPlan list")
//      public Page<TsmKShipmentPlanDto> fetchStore(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreDto store) {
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
//          Page<TsmKShipmentPlanDto> dtoPage = tsmKShipmentPlanService.findByStoreActivePurgedIsNullOrderByIdDesc(store, 1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/storeZone/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentPlan list")
//      public Page<TsmKShipmentPlanDto> fetchStoreZone(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreZoneDto storeZone) {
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
//          Page<TsmKShipmentPlanDto> dtoPage = tsmKShipmentPlanService.findByStoreZoneActivePurgedIsNullOrderByIdDesc(storeZone, 1, page, size);
//          return dtoPage;
//      }

//      @RequestMapping(value = "/search/product/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKShipmentPlan list")
//      public Page<TsmKShipmentPlanDto> fetchProduct(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductDto product) {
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
//          Page<TsmKShipmentPlanDto> dtoPage = tsmKShipmentPlanService.findByProductActivePurgedIsNullOrderByIdDesc(product, 1, page, size);
//          return dtoPage;
//      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKShipmentPlan list")
      public Page<TsmKShipmentPlanDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKShipmentPlanDto TsmKShipmentPlanDto) {
          Page<TsmKShipmentPlanDto> dtoPage = tsmKShipmentPlanService.findByExampleOrderByIdDesc(TsmKShipmentPlanDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKShipmentPlan list")
      public Page<TsmKShipmentPlanDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKShipmentPlanDto TsmKShipmentPlanDto) throws ParseException {
          Page<TsmKShipmentPlanDto> dtoPage = tsmKShipmentPlanService.findByExampleOrderByIdDesc(TsmKShipmentPlanDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}