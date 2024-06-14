package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.exception.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignGiftEntity;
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
@RequestMapping("/campaignZone")
@Api(value = "TsmKCampaignZone API Endpoint", description = "TsmKCampaignZone API Endpoint")
public class TsmKCampaignZoneEndpoint {

      @Autowired
      TsmKCampaignZoneService tsmKCampaignZoneService;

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

      @Autowired
      TsmKClientService tsmKClientService;

    @RequestMapping(value = "/extern", method = RequestMethod.POST)
    @ApiOperation("Create the TsmKCampaignZone")
    public TsmKCampaignZoneDto create(@RequestBody TsmKCampaignZoneDto dto) {
        //數據校驗
        if (dto == null){
            throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
        }
        if (dto.getId() != null || dto.getReference() != null){
            throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
        }

        if (dto.getCampaign() == null || dto.getCampaign().getReference() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getName() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getMerchant() == null || dto.getMerchant().getReference() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getStore() == null || dto.getStore().getReference() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getStoreZone() == null || dto.getStoreZone().getReference() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getProduct() == null || dto.getProduct().getReference() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getClient() == null || dto.getClient().getReference() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getActiveFrom() == null){
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getActiveTil() == null){
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }

        //設置數據
        TsmKCampaignDto campaignDto = tsmKCampaignService.find(dto.getCampaign().getReference());
        if (campaignDto == null){
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        dto.setCampaign(campaignDto);
        TsmKMerchantDto merchantDto = tsmKMerchantService.find(dto.getMerchant().getReference());
        if (campaignDto == null){
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        dto.setMerchant(merchantDto);
        TsmKStoreDto storeDto = tsmKStoreService.find(dto.getStore().getReference());
        if (storeDto == null){
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        dto.setStore(storeDto);
        TsmKStoreZoneDto storeZoneDto = tsmKStoreZoneService.find(dto.getStoreZone().getReference());
        if (storeZoneDto == null){
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        dto.setStoreZone(storeZoneDto);
        TsmKProductDto productDto = tsmKProductService.find(dto.getProduct().getReference());
        if (productDto == null){
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        dto.setProduct(productDto);
        TsmKClientDto clientDto = tsmKClientService.find(dto.getClient().getReference());
        if (clientDto == null){
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        dto.setClient(clientDto);
        //clientAgent allow null
        if (dto.getClientAgent() != null){
            TsmKClientDto clientAgentDto = tsmKClientService.find(dto.getClientAgent().getReference());
            if (clientAgentDto == null){
                throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
            }
            dto.setClientAgent(clientAgentDto);
        }
        dto.setActive(1);

        //保存數據
        dto = tsmKCampaignZoneService.save(dto);
        return tsmKCampaignZoneService.find(dto.getId());
    }

    @RequestMapping(value = "/extern", method = RequestMethod.PUT)
    @ApiOperation("Update the TsmKCampaignZone")
    public TsmKCampaignZoneDto update(@RequestBody TsmKCampaignZoneDto dto) {
        //數據校驗
        if (dto == null || dto.getReference() == null){
            throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
        }
        TsmKCampaignZoneDto thatDto = tsmKCampaignZoneService.find(dto.getReference());

        if (thatDto == null) {
            throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
        }

        //設置數據
        thatDto.setName(dto.getName());
        thatDto.setPhoto(dto.getPhoto());
        thatDto.setAltText(dto.getAltText());
        if (dto.getCampaign() != null && dto.getCampaign().getReference() != null){
            TsmKCampaignDto campaignDto = tsmKCampaignService.find(dto.getCampaign().getReference());
            thatDto.setCampaign(campaignDto != null ? campaignDto : dto.getCampaign());
        }
        if (dto.getMerchant() != null && dto.getMerchant().getReference() != null){
            TsmKMerchantDto merchantDto = tsmKMerchantService.find(dto.getMerchant().getReference());
            thatDto.setMerchant(merchantDto != null ? merchantDto : dto.getMerchant());
        }
        if (dto.getStore() != null && dto.getStore().getReference() != null){
            TsmKStoreDto storeDto = tsmKStoreService.find(dto.getStore().getReference());
            thatDto.setStore(storeDto != null ? storeDto : dto.getStore());
        }
        if (dto.getStoreZone() != null && dto.getStoreZone().getReference() != null){
            TsmKStoreZoneDto storeZoneDto = tsmKStoreZoneService.find(dto.getStoreZone().getReference());
            thatDto.setStoreZone(storeZoneDto != null ? storeZoneDto : dto.getStoreZone());
        }
        if (dto.getProduct() != null && dto.getProduct().getReference() != null){
            TsmKProductDto productDto = tsmKProductService.find(dto.getProduct().getReference());
            thatDto.setProduct(productDto != null ? productDto : dto.getProduct());
        }
        if (dto.getClient() != null && dto.getClient().getReference() != null){
            TsmKClientDto clientDto = tsmKClientService.find(dto.getClient().getReference());
            thatDto.setClient(clientDto != null ? clientDto : dto.getClient());
        }
        if (dto.getClientAgent() != null && dto.getClientAgent().getReference() != null){
            TsmKClientDto clientAgentDto = tsmKClientService.find(dto.getClientAgent().getReference());
            thatDto.setClient(clientAgentDto != null ? clientAgentDto : dto.getClientAgent());
        }

        return tsmKCampaignZoneService.save(thatDto);
    }

    @RequestMapping(value = "/extern/reference/{reference}", method = RequestMethod.DELETE)
    @ApiOperation("Delete the TsmKCampaignZone")
    public TsmKCampaignZoneDto delete(@PathVariable String reference) {
        TsmKCampaignZoneDto thatDto = tsmKCampaignZoneService.find(reference);
        if (thatDto == null) {
            throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
        }
        thatDto.setPurged(System.currentTimeMillis());
        return tsmKCampaignZoneService.save(thatDto);
    }

    @RequestMapping(value = "/extern/reference/{reference}", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKCampaignZone")
    public TsmKCampaignZoneDto findByReference(@PathVariable String reference) {
        return tsmKCampaignZoneService.find(reference);
    }

    @RequestMapping(value = "/extern/page/{page}/size/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmKCampaignZone list")
    public Page<TsmKCampaignZoneDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
        return tsmKCampaignZoneService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
    }


    //      @RequestMapping(value = "/create", method = RequestMethod.POST)
//      @ApiOperation("Create the TsmKCampaignZone")
      public List<TsmKCampaignZoneDto> create(@RequestBody List<TsmKCampaignZoneDto> dto) {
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

//      @RequestMapping(value = "/update", method = RequestMethod.PUT)
//      @ApiOperation("Update the TsmKCampaignZone")
      public List<TsmKCampaignZoneDto> update(@RequestBody List<TsmKCampaignZoneDto> dto) {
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

//      @RequestMapping(value = "/delete", method = RequestMethod.DELETE)
//      @ApiOperation("Delete the TsmKCampaignZone")
      public List<TsmKCampaignZoneDto> delete(@RequestBody List<TsmKCampaignZoneDto> dto) {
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

//      @RequestMapping(value = "", method = RequestMethod.GET)
//      @ApiOperation("Find the TsmKCampaignZone")
      public TsmKCampaignZoneDto find(@RequestBody TsmKCampaignZoneDto dto) {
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

//      @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//      @ApiOperation("Fetch the TsmKCampaignZone list")
//      public Page<TsmKCampaignZoneDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//          Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//          return dtoPage;
//      }

      @RequestMapping(value = "/search/campaign/{campaign}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKCampaignZone list")
      public Page<TsmKCampaignZoneDto> fetchCampaign(@PathVariable Integer page, @PathVariable Integer size, @PathVariable Integer campaign) {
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
          Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByCampaignActivePurgedIsNullOrderByIdDesc(campaign, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/merchant/{merchant}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKCampaignZone list")
      public Page<TsmKCampaignZoneDto> fetchMerchant(@PathVariable Integer page, @PathVariable Integer size, @PathVariable Integer merchant) {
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
          Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByMerchantActivePurgedIsNullOrderByIdDesc(merchant, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/store/{store}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKCampaignZone list")
      public Page<TsmKCampaignZoneDto> fetchStore(@PathVariable Integer page, @PathVariable Integer size, @PathVariable Integer store) {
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
          Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByStoreActivePurgedIsNullOrderByIdDesc(store, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/storeZone/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKCampaignZone list")
      public Page<TsmKCampaignZoneDto> fetchStoreZone(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKStoreZoneDto storeZone) {
          if (storeZone.getId() != null) {
              TsmKStoreZoneDto that = tsmKStoreZoneService.find(storeZone.getId());
              if (that != null) {
                  storeZone = that;
              }
          } else if (storeZone.getReference() != null) {
              TsmKStoreZoneDto that = tsmKStoreZoneService.find(storeZone.getReference());
              if (that != null) {
                  storeZone = that;
              }
          }
          Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByStoreZoneActivePurgedIsNullOrderByIdDesc(storeZone, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/product/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKCampaignZone list")
      public Page<TsmKCampaignZoneDto> fetchProduct(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductDto product) {
          if (product.getId() != null) {
              TsmKProductDto that = tsmKProductService.find(product.getId());
              if (that != null) {
                  product = that;
              }
          } else if (product.getReference() != null) {
              TsmKProductDto that = tsmKProductService.find(product.getReference());
              if (that != null) {
                  product = that;
              }
          }
          Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByProductActivePurgedIsNullOrderByIdDesc(product, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/client/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKCampaignZone list")
      public Page<TsmKCampaignZoneDto> fetchClient(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKClientDto client) {
          if (client.getId() != null) {
              TsmKClientDto that = tsmKClientService.find(client.getId());
              if (that != null) {
                  client = that;
              }
          } else if (client.getReference() != null) {
              TsmKClientDto that = tsmKClientService.find(client.getReference());
              if (that != null) {
                  client = that;
              }
          }
          Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByClientActivePurgedIsNullOrderByIdDesc(client, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/clientAgent/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKCampaignZone list")
      public Page<TsmKCampaignZoneDto> fetchClientAgent(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKClientDto clientAgent) {
          if (clientAgent.getId() != null) {
              TsmKClientDto that = tsmKClientService.find(clientAgent.getId());
              if (that != null) {
                  clientAgent = that;
              }
          } else if (clientAgent.getReference() != null) {
              TsmKClientDto that = tsmKClientService.find(clientAgent.getReference());
              if (that != null) {
                  clientAgent = that;
              }
          }
          Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByClientAgentActivePurgedIsNullOrderByIdDesc(clientAgent, 1, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKCampaignZone list")
      public Page<TsmKCampaignZoneDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignZoneDto TsmKCampaignZoneDto) {
          Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByExampleOrderByIdDesc(TsmKCampaignZoneDto, page, size);
          return dtoPage;
      }

      @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
      @ApiOperation("Fetch the TsmKCampaignZone list")
      public Page<TsmKCampaignZoneDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
                                                   @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignZoneDto TsmKCampaignZoneDto) throws ParseException {
          Page<TsmKCampaignZoneDto> dtoPage = tsmKCampaignZoneService.findByExampleOrderByIdDesc(TsmKCampaignZoneDto, dateFrom, dateTo, page, size);
          return dtoPage;
      }
}