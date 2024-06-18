package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKShipmentPlanEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKShipmentPlanService {

    TsmKShipmentPlanDto save(TsmKShipmentPlanDto dto);

    TsmKShipmentPlanDto remove(Integer id);

    TsmKShipmentPlanDto remove(String reference);

    TsmKShipmentPlanDto remove(TsmKShipmentPlanDto dto);

    TsmKShipmentPlanDto find(Integer id);

    TsmKShipmentPlanDto find(String reference);

    List<TsmKShipmentPlanDto> save(List<TsmKShipmentPlanDto> dto);

    List<TsmKShipmentPlanDto> remove(List<TsmKShipmentPlanDto> dto);

    List<TsmKShipmentPlanDto> removeByUserAndCampaignAndStoreZone(TsmKUserDto user, TsmKCampaignDto campaign, TsmKStoreZoneDto storeZone);

    List<TsmKShipmentPlanDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKShipmentPlanDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKShipmentPlanDto> findAllByUserAndCampaignAndStoreZone(TsmKUserDto user, TsmKCampaignDto campaign, TsmKStoreZoneDto storeZone);

    Page<TsmKShipmentPlanDto> findByPurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKShipmentPlanDto> findByUserPurgedIsNullOrderByIdDesc(TsmKCampaignDto user, Integer page, Integer size);

    Page<TsmKShipmentPlanDto> findByCampaignPurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer page, Integer size);

    Page<TsmKShipmentPlanDto> findByMerchantPurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer page, Integer size);

    Page<TsmKShipmentPlanDto> findByStorePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer page, Integer size);

    Page<TsmKShipmentPlanDto> findByStoreZonePurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone, Integer page, Integer size);

    Page<TsmKShipmentPlanDto> findByProductPurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer page, Integer size);

    Page<TsmKShipmentPlanDto> findByExampleOrderByIdDesc(TsmKShipmentPlanDto tsmKShipmentPlanDto, Integer page, Integer size);

    Page<TsmKShipmentPlanDto> findByExampleOrderByIdDesc(TsmKShipmentPlanDto tsmKShipmentPlanDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKShipmentPlanDto> map(List<TsmKShipmentPlanEntity> source);

    Page<TsmKShipmentPlanDto> map(Page<TsmKShipmentPlanEntity> source);

    List<TsmKShipmentPlanEntity> mapReversed(List<TsmKShipmentPlanDto> source);

    Page<TsmKShipmentPlanEntity> mapReversed(Page<TsmKShipmentPlanDto> source);

}