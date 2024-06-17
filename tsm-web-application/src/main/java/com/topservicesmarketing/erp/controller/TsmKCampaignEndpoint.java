package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLRegionDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
import com.topservicesmarketing.erp.service.miscellaneous.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Tree.Yip on 24/04/2024 06:10:28.
 */
@RestController
@RequestMapping("/campaign")
@Api(value = "TsmKCampaign API Endpoint", description = "TsmKCampaign API Endpoint")
public class TsmKCampaignEndpoint {

    @Autowired
    TsmKStaffRosterService tsmKStaffRosterService;

    @Autowired
    TsmKCampaignService tsmKCampaignService;

    @Autowired
    TsmKCampaignProductService tsmKCampaignProductService;

    @Autowired
    TsmKProductService tsmKProductService;

    @Autowired
    TsmKClientService tsmKClientService;

    @Autowired
    TsmKMerchantService tsmKMerchantService;

    @Autowired
    TsmLRegionService tsmLRegionService;

    @Autowired
    TsmKUserService tsmKUserService;

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_FM')")
    @RequestMapping(value = "/{reference}", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKCampaign")
    public TsmKCampaignZoneDto find(@PathVariable String reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignDto campaignDto = tsmKCampaignService.find(reference);
        if (campaignDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        return staffRosterDtoList.get(0).getCampaignZone();
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_FM')")
    @RequestMapping(value = "/{reference}/products", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKCampaign")
    public List<TsmKProductDto> findProducts(@PathVariable String reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignDto campaignDto = tsmKCampaignService.find(reference);
        if (campaignDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        List<TsmKCampaignProductDto> campaignProductDtoList = tsmKCampaignProductService.findByCampaign(campaignDto);
        List<TsmKProductDto> dtoList = new ArrayList<>();
        for (TsmKCampaignProductDto dto: campaignProductDtoList) {
            dtoList.add(dto.getProduct());
        }

        return dtoList;
    }

    @RequestMapping(value = "/create", method = RequestMethod.POST)
    @ApiOperation("Create the TsmKCampaign")
    public TsmKCampaignDto create(@RequestBody TsmKCampaignDto dto) {
        //數據校驗
        if (dto == null){
            throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
        }
        if (dto.getId() != null || dto.getReference() != null){
            throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
        }

        if (dto.getName() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getProduct() == null || dto.getProduct().getReference() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getClient() == null || dto.getClient() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getActiveFrom() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        if (dto.getActiveTil() == null) {
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }

        //設置數據
        //product not null
        TsmKProductDto productDto = tsmKProductService.find(dto.getProduct().getReference());
        if (productDto == null){
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        dto.setProduct(productDto);

        //client not null
        TsmKClientDto clientDto = tsmKClientService.find(dto.getClient());
        if (clientDto == null){
            throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
        }
        dto.setClient(clientDto.getId());

        if (dto.getClientAgent() != null) {
            TsmKClientDto clientAgentDto = tsmKClientService.find(dto.getClientAgent());
            if (clientAgentDto == null){
                throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
            }
            dto.setClientAgent(clientAgentDto.getId());
        }

        if (dto.getMerchant() != null) {
            TsmKMerchantDto merchantDto = tsmKMerchantService.find(dto.getMerchant().getReference());
            if (merchantDto == null){
                throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
            }
            dto.setMerchant(merchantDto);
        }

        if (dto.getTargetRegion() != null) {
            TsmLRegionDto regionDto = tsmLRegionService.find(dto.getTargetRegion().getReference());
            if (regionDto == null) {
                throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
            }
            dto.setTargetRegion(regionDto);
        }

        dto.setActive(1);

        //保存數據
        dto = tsmKCampaignService.save(dto);
        return tsmKCampaignService.find(dto.getId());
    }

    @RequestMapping(value = "/update", method = RequestMethod.PUT)
    @ApiOperation("Update the TsmKCampaign")
    public TsmKCampaignDto update(@RequestBody TsmKCampaignDto dto) {
        //數據校驗
        if (dto == null || dto.getReference() == null){
            throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
        }
        TsmKCampaignDto thatDto = tsmKCampaignService.find(dto.getReference());
        if (thatDto == null) {
            throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
        }

        //設置數據
        thatDto.setName(dto.getName());
        thatDto.setActiveFrom(dto.getActiveFrom());
        thatDto.setActiveTil(dto.getActiveTil());
        thatDto.setTargetStores(dto.getTargetStores());
        thatDto.setTargetSalesVol(dto.getTargetSalesVol());
        thatDto.setTargetSalesValue(dto.getTargetSalesValue());
        thatDto.setAltText(dto.getAltText());
        if (dto.getProduct() != null && dto.getProduct().getReference() != null){
            TsmKProductDto productDto = tsmKProductService.find(dto.getProduct().getReference());
            thatDto.setProduct(productDto != null ? productDto : dto.getProduct());
        }
        if (dto.getClient() != null && dto.getClient() != null){
            TsmKClientDto clientDto = tsmKClientService.find(dto.getClient());
            thatDto.setClient(clientDto != null ? clientDto.getId() : dto.getClient());
        }
        if (dto.getClientAgent() != null && dto.getClientAgent() != null){
            TsmKClientDto clientAgentDto = tsmKClientService.find(dto.getClientAgent());
            thatDto.setClient(clientAgentDto != null ? clientAgentDto.getId() : dto.getClient());
        }
        if (dto.getMerchant() != null && dto.getMerchant().getReference() != null){
            TsmKMerchantDto merchantDto = tsmKMerchantService.find(dto.getMerchant().getReference());
            thatDto.setMerchant(merchantDto != null ? merchantDto : dto.getMerchant());
        }
        if (dto.getTargetRegion() != null && dto.getTargetRegion().getReference() != null){
            TsmLRegionDto targetRegionDto = tsmLRegionService.find(dto.getTargetRegion().getReference());
            thatDto.setTargetRegion(targetRegionDto != null ? targetRegionDto : dto.getTargetRegion());
        }

        return tsmKCampaignService.save(thatDto);
    }

    @RequestMapping(value = "/delete/reference/{reference}", method = RequestMethod.DELETE)
    @ApiOperation("Delete the TsmKCampaign")
    public TsmKCampaignDto delete(@PathVariable String reference) {
        TsmKCampaignDto thatCampaignDto = tsmKCampaignService.find(reference);
        if (thatCampaignDto == null) {
            throw new TsmException(TsmErrors.TSM_INTERNAL_SERVER_ERROR);
        }
        thatCampaignDto.setPurged(System.currentTimeMillis());
        return tsmKCampaignService.save(thatCampaignDto);
    }

    @RequestMapping(value = "/reference/{reference}", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKCampaign")
    public TsmKCampaignDto findByReference(@PathVariable String reference) {
        return tsmKCampaignService.find(reference);
    }

    @RequestMapping(value = "/page/{page}/size/{size}", method = RequestMethod.GET)
    @ApiOperation("Fetch the TsmKCampaign list")
    public Page<TsmKCampaignDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
        return tsmKCampaignService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
    }

//
//    @RequestMapping(value = "/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    public Page<TsmKCampaignDto> fetch(@PathVariable Integer page, @PathVariable Integer size) {
//        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByActivePurgedIsNullOrderByIdDesc(1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/product/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    public Page<TsmKCampaignDto> fetchProduct(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKProductDto product) {
//        if (product.getId() != null) {
//            TsmKProductDto that = tsmKProductService.find(product.getId());
//            if (that != null) {
//                product = that;
//            }
//        } else if (product.getReference() != null) {
//            TsmKProductDto that = tsmKProductService.find(product.getReference());
//            if (that != null) {
//                product = that;
//            }
//        }
//        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByProductActivePurgedIsNullOrderByIdDesc(product, 1, page, size);
//        return dtoPage;
//    }
//
////    @RequestMapping(value = "/search/client/{page}/{size}", method = RequestMethod.GET)
////    @ApiOperation("Fetch the TsmKCampaign list")
////    public Page<TsmKCampaignDto> fetchClient(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKClientDto client) {
////        if (client.getId() != null) {
////            TsmKClientDto that = tsmKClientService.find(client.getId());
////            if (that != null) {
////                client = that;
////            }
////        } else if (client.getReference() != null) {
////            TsmKClientDto that = tsmKClientService.find(client.getReference());
////            if (that != null) {
////                client = that;
////            }
////        }
////        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByClientActivePurgedIsNullOrderByIdDesc(client, 1, page, size);
////        return dtoPage;
////    }
//
//    @RequestMapping(value = "/search/client/{client}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    public Page<TsmKCampaignDto> fetchClient(@PathVariable Integer page, @PathVariable Integer size, @PathVariable Integer client) {
//        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByClientActivePurgedIsNullOrderByIdDesc(client, 1, page, size);
//        return dtoPage;
//    }
//
////    @RequestMapping(value = "/search/clientAgent/{page}/{size}", method = RequestMethod.GET)
////    @ApiOperation("Fetch the TsmKCampaign list")
////    public Page<TsmKCampaignDto> fetchClientAgent(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKClientDto clientAgent) {
////        if (clientAgent.getId() != null) {
////            TsmKClientDto that = tsmKClientService.find(clientAgent.getId());
////            if (that != null) {
////                clientAgent = that;
////            }
////        } else if (clientAgent.getReference() != null) {
////            TsmKClientDto that = tsmKClientService.find(clientAgent.getReference());
////            if (that != null) {
////                clientAgent = that;
////            }
////        }
////        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByClientAgentActivePurgedIsNullOrderByIdDesc(clientAgent, 1, page, size);
////        return dtoPage;
////    }
//
//    @RequestMapping(value = "/search/clientAgent/{clientAgent}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    public Page<TsmKCampaignDto> fetchClientAgent(@PathVariable Integer page, @PathVariable Integer size, @PathVariable Integer clientAgent) {
//        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByClientAgentActivePurgedIsNullOrderByIdDesc(clientAgent, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/merchant/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    public Page<TsmKCampaignDto> fetchMerchant(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKMerchantDto merchant) {
//        if (merchant.getId() != null) {
//            TsmKMerchantDto that = tsmKMerchantService.find(merchant.getId());
//            if (that != null) {
//                merchant = that;
//            }
//        } else if (merchant.getReference() != null) {
//            TsmKMerchantDto that = tsmKMerchantService.find(merchant.getReference());
//            if (that != null) {
//                merchant = that;
//            }
//        }
//        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByMerchantActivePurgedIsNullOrderByIdDesc(merchant, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/targetRegion/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    public Page<TsmKCampaignDto> fetchTargetRegion(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmLRegionDto targetRegion) {
//        if (targetRegion.getId() != null) {
//            TsmLRegionDto that = tsmLRegionService.find(targetRegion.getId());
//            if (that != null) {
//                targetRegion = that;
//            }
//        } else if (targetRegion.getReference() != null) {
//            TsmLRegionDto that = tsmLRegionService.find(targetRegion.getReference());
//            if (that != null) {
//                targetRegion = that;
//            }
//        }
//        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByTargetRegionActivePurgedIsNullOrderByIdDesc(targetRegion, 1, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    public Page<TsmKCampaignDto> fetchDeliveredBy(@PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto TsmKCampaignDto) {
//        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByExampleOrderByIdDesc(TsmKCampaignDto, page, size);
//        return dtoPage;
//    }
//
//    @RequestMapping(value = "/search/example/{dateFrom}/{dateTo}/{page}/{size}", method = RequestMethod.GET)
//    @ApiOperation("Fetch the TsmKCampaign list")
//    public Page<TsmKCampaignDto> fetchDeliveredBy(@PathVariable String dateFrom, @PathVariable String dateTo,
//                                                  @PathVariable Integer page, @PathVariable Integer size, @RequestBody TsmKCampaignDto TsmKCampaignDto) throws ParseException {
//        Page<TsmKCampaignDto> dtoPage = tsmKCampaignService.findByExampleOrderByIdDesc(TsmKCampaignDto, dateFrom, dateTo, page, size);
//        return dtoPage;
//    }
}