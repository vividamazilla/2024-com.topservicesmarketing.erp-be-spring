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

      List<TsmKShipmentPlanDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKShipmentPlanDto> findByReferenceInOrderByIdDesc(Set<String> set);

//      Page<TsmKShipmentPlanDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentPlanDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto user, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentPlanDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentPlanDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentPlanDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentPlanDto> findByStoreZoneActivePurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentPlanDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);

      Page<TsmKShipmentPlanDto> findByExampleOrderByIdDesc(TsmKShipmentPlanDto tsmKShipmentPlanDto, Integer page, Integer size);

      Page<TsmKShipmentPlanDto> findByExampleOrderByIdDesc(TsmKShipmentPlanDto tsmKShipmentPlanDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKShipmentPlanDto> map(List<TsmKShipmentPlanEntity> source);

      Page<TsmKShipmentPlanDto> map(Page<TsmKShipmentPlanEntity> source);

      List<TsmKShipmentPlanEntity> mapReversed(List<TsmKShipmentPlanDto> source);

      Page<TsmKShipmentPlanEntity> mapReversed(Page<TsmKShipmentPlanDto> source);

}