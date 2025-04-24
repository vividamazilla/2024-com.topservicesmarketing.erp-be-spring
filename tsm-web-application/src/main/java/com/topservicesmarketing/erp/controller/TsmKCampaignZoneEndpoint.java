package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLDeliverStatusDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLPaymentStatusDto;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.service.kernal.*;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Tree.Yip on 18/06/2024 23:45:28.
 */
@RestController
@RequestMapping("/campaign/zone")
@Api(value = "TsmKCampaignZpme API Endpoint", description = "TsmKCampaignZpme API Endpoint")
public class TsmKCampaignZoneEndpoint {

    @Autowired
    TsmKCampaignService tsmKCampaignService;

    @Autowired
    TsmKCampaignZoneService tsmKCampaignZoneService;

    @Autowired
    TsmKCampaignGiftService tsmKCampaignGiftService;

    @Autowired
    TsmKCampaignProductService tsmKCampaignProductService;

    @Autowired
    TsmKCampaignStocktakeService tsmKCampaignStocktakeService;

    @Autowired
    TsmKProductService tsmKProductService;

    @Autowired
    TsmKStaffGiftGiftService tsmKStaffGiftGiftService;

    @Autowired
    TsmKStaffRosterService tsmKStaffRosterService;

    @Autowired
    TsmKShipmentPlanService tsmKShipmentPlanService;

    @Autowired
    TsmKShipmentRequestService tsmKShipmentRequestService;

    @Autowired
    TsmKShipmentRequstLineService tsmKShipmentRequstLineService;

    @Autowired
    TsmKStoreZonePhotoService tsmKStoreZonePhotoService;

    @Autowired
    TsmKUserService tsmKUserService;

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER')")
    @RequestMapping(value = "/{reference}", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKCampaignZone")
    public TsmKCampaignZoneDto find(@PathVariable String reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignZoneDto campaignZoneDto = tsmKCampaignZoneService.find(reference);
        if (campaignZoneDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_ZONE_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnZoneAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignZoneDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        return staffRosterDtoList.get(0).getCampaignZone();
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER')")
    @RequestMapping(value = "/{reference}/photos", method = RequestMethod.GET)
    @ApiOperation("Find the TsmkStoreZonePhotos")
    public List<TsmKStoreZonePhotoDto> findTsmKStoreZonePhotoDtos(@PathVariable String reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignZoneDto campaignZoneDto = tsmKCampaignZoneService.find(reference);
        if (campaignZoneDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_ZONE_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnZoneAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignZoneDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        return tsmKStoreZonePhotoService.findAllByStoreZoneEqualsAndPurgedIsNullOrderByIdDesc(campaignZoneDto.getStoreZone());
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER')")
    @RequestMapping(value = "/{reference}/products", method = RequestMethod.POST)
    @ApiOperation("Save the TsmKCampaignProduct List")
    public List<TsmKCampaignStocktakeDto> saveCampaignStocktakes(@PathVariable String reference, @RequestBody List<TsmKCampaignStocktakeDto> stocktakeDtoList) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignZoneDto campaignZoneDto = tsmKCampaignZoneService.find(reference);
        if (campaignZoneDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_ZONE_NOT_EXISTS);
        }
        TsmKCampaignDto campaignDto = tsmKCampaignService.find(campaignZoneDto.getCampaign());
        if (campaignDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        List<TsmKCampaignStocktakeDto> rtnList = new ArrayList<>();
        for (TsmKCampaignStocktakeDto dto: stocktakeDtoList) {
            TsmKProductDto product = tsmKProductService.find(dto.getProduct().getReference());
            if (product == null) {
                throw new TsmException(TsmErrors.TSM_K_PRODUCT_NOT_EXISTS);
            }
            TsmKCampaignProductDto campaignProductDto = tsmKCampaignProductService.find(campaignDto.getId(), product);
            if (campaignProductDto == null) {
                throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_PRODUCT_NOT_EXISTS);
            }
            if (dto.getQuantity() == null || dto.getQuantity() < 0) {
                throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
            }
            dto.setCampaign(campaignDto);
            dto.setCampaignZone(campaignZoneDto);
            dto.setProduct(product);
            dto.setStocktakeDatetime(System.currentTimeMillis());
            dto.setUser(kUserDto);
            dto.setActive(1);
            dto = tsmKCampaignStocktakeService.save(dto);
            dto = tsmKCampaignStocktakeService.find(dto.getId());
            rtnList.add(dto);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER')")
    @RequestMapping(value = "/{reference}/gifts", method = RequestMethod.POST)
    @ApiOperation("Save the TsmKStaffGiftGift List")
    public List<TsmKStaffGiftGiftDto> saveGiftGifts(@PathVariable String reference, @RequestBody List<TsmKStaffGiftGiftDto> giftGiftDtoList) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignZoneDto campaignZoneDto = tsmKCampaignZoneService.find(reference);
        if (campaignZoneDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_ZONE_NOT_EXISTS);
        }
        TsmKCampaignDto campaignDto = tsmKCampaignService.find(campaignZoneDto.getCampaign());
        if (campaignDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        List<TsmKStaffGiftGiftDto> rtnList = new ArrayList<>();
        for (TsmKStaffGiftGiftDto giftGiftDto:giftGiftDtoList) {
            TsmKCampaignGiftDto campaignGiftDto = tsmKCampaignGiftService.find(giftGiftDto.getCampaignGift().getReference());
            if (campaignGiftDto == null) {
                throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_GIFT_NOT_EXISTS);
            }
            if (giftGiftDto.getGiftProof() == null || giftGiftDto.getGeoLongitude() == null || giftGiftDto.getGeoLatitude() == null) {
                throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
            }

            giftGiftDto.setUser(kUserDto);
            giftGiftDto.setCampaign(campaignDto);
            giftGiftDto.setCampaignZone(campaignZoneDto);
            giftGiftDto.setCampaignGift(campaignGiftDto);
            giftGiftDto.setGiftDatetime(System.currentTimeMillis());
            giftGiftDto.setActive(1);
            giftGiftDto = tsmKStaffGiftGiftService.save(giftGiftDto);
            giftGiftDto = tsmKStaffGiftGiftService.find(giftGiftDto.getId());
            giftGiftDto.setUser(null);
            giftGiftDto.setCampaign(null);
            giftGiftDto.setCampaignZone(null);
            giftGiftDto.getCampaignGift().setGift(null);
            rtnList.add(giftGiftDto);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER')")
    @RequestMapping(value = "/{reference}/shipment/plan", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKShipmentPlan List")
    public List<TsmKShipmentPlanDto> findShipmentPlans(@PathVariable String reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignZoneDto campaignZoneDto = tsmKCampaignZoneService.find(reference);
        if (campaignZoneDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_ZONE_NOT_EXISTS);
        }
        TsmKCampaignDto campaignDto = tsmKCampaignService.find(campaignZoneDto.getCampaign());
        if (campaignDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }
        List<TsmKShipmentPlanDto> rtnList = tsmKShipmentPlanService.findAllByUserAndCampaignAndStoreZone(kUserDto, campaignDto, campaignZoneDto.getStoreZone());
        for (TsmKShipmentPlanDto dto: rtnList) {
            dto.setUser(null);
            dto.setCampaign(null);
            dto.setMerchant(null);
            dto.setStore(null);
            dto.setStoreZone(null);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER')")
    @RequestMapping(value = "/{reference}/shipment/plan", method = RequestMethod.PUT)
    @ApiOperation("Replace the TsmKShipmentPlan List")
    public List<TsmKShipmentPlanDto> saveShipmentPlans(@PathVariable String reference, @RequestBody List<TsmKShipmentPlanDto> shipmentPlanDtoList) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignZoneDto campaignZoneDto = tsmKCampaignZoneService.find(reference);
        if (campaignZoneDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_ZONE_NOT_EXISTS);
        }
        TsmKCampaignDto campaignDto = tsmKCampaignService.find(campaignZoneDto.getCampaign());
        if (campaignDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        tsmKShipmentPlanService.removeByUserAndCampaignAndStoreZone(kUserDto, campaignDto, campaignZoneDto.getStoreZone());
        List<TsmKShipmentPlanDto> rtnList = new ArrayList<>();
        for (TsmKShipmentPlanDto dto: shipmentPlanDtoList) {
            if (dto.getQuantity() < 1) continue;
            TsmKProductDto productDto = tsmKProductService.find(dto.getProduct().getReference());
            if (productDto == null) {
                throw new TsmException(TsmErrors.TSM_K_PRODUCT_NOT_EXISTS);
            }
            if (dto.getQuantity() == null || dto.getQuantity() < 0) {
                throw new TsmException(TsmErrors.TSM_INPUT_INVALID);
            }
            dto.setUser(kUserDto);
            dto.setCampaign(campaignDto);
            dto.setMerchant(campaignDto.getMerchant());
            dto.setStore(campaignZoneDto.getStore());
            dto.setStoreZone(campaignZoneDto.getStoreZone());
            dto.setProduct(productDto);
            dto = tsmKShipmentPlanService.save(dto);
            dto = tsmKShipmentPlanService.find(dto.getId());
            dto.setUser(null);
            dto.setCampaign(null);
            dto.setMerchant(null);
            dto.setStore(null);
            dto.setStoreZone(null);
            rtnList.add(dto);
        }
        return rtnList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER')")
    @RequestMapping(value = "/{reference}/shipment/request", method = RequestMethod.POST)
    @ApiOperation("Save to TsmKShipmentRequset")
    public void saveShipmentRequest(@PathVariable String reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKCampaignZoneDto campaignZoneDto = tsmKCampaignZoneService.find(reference);
        if (campaignZoneDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_ZONE_NOT_EXISTS);
        }
        TsmKCampaignDto campaignDto = tsmKCampaignService.find(campaignZoneDto.getCampaign());
        if (campaignDto == null) {
            throw new TsmException(TsmErrors.TSM_K_CAMPAIGN_NOT_EXISTS);
        }
        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(kUserDto, campaignDto, 1);
        if (staffRosterDtoList.size() == 0) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }
        List<TsmKShipmentPlanDto> shipmentPlanDtoList = tsmKShipmentPlanService.findAllByUserAndCampaignAndStoreZone(kUserDto, campaignDto, campaignZoneDto.getStoreZone());
        BigDecimal total = BigDecimal.ZERO;
        List<TsmKShipmentRequstLineDto> lineDtoList = new ArrayList<>();
        ModelMapper mapper = new ModelMapper();
        for (TsmKShipmentPlanDto dto: shipmentPlanDtoList) {
            TsmKShipmentRequstLineDto requstLineDto = new TsmKShipmentRequstLineDto();
            mapper.map(dto.getProduct(), requstLineDto);
            requstLineDto.setQuantity(dto.getQuantity());
            requstLineDto.setDeliverStatus(new TsmLDeliverStatusDto(1));
            total.add(dto.getProduct().getPrice().multiply(new BigDecimal(dto.getQuantity())));
            lineDtoList.add(requstLineDto);
        }
        TsmKShipmentRequestDto requestDto = new TsmKShipmentRequestDto();
        requestDto.setUser(kUserDto);
        requestDto.setCampaign(campaignDto);
        requestDto.setMerchant(campaignDto.getMerchant());
        requestDto.setStore(campaignZoneDto.getStore());
        requestDto.setStoreZone(campaignZoneDto.getStoreZone());
        requestDto.setTotal(total);
        requestDto.setDiscount(BigDecimal.ZERO);
        requestDto.setGrandTotal(total);
        requestDto.setPaymentStatus(new TsmLPaymentStatusDto(1));
        requestDto.setDeliverStatus(new TsmLDeliverStatusDto(1));
        requestDto = tsmKShipmentRequestService.save(requestDto);
        for (TsmKShipmentRequstLineDto dto: lineDtoList) {
            dto.setShipmentRequest(requestDto);
        }
        tsmKShipmentRequstLineService.save(lineDtoList);
        tsmKShipmentPlanService.removeByUserAndCampaignAndStoreZone(kUserDto, campaignDto, campaignZoneDto.getStoreZone());
    }
}