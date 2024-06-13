package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignZoneEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKCampaignZoneService {

      TsmKCampaignZoneDto save(TsmKCampaignZoneDto dto);

      TsmKCampaignZoneDto remove(Integer id);

      TsmKCampaignZoneDto remove(String reference);

      TsmKCampaignZoneDto remove(TsmKCampaignZoneDto dto);

      TsmKCampaignZoneDto find(Integer id);

      TsmKCampaignZoneDto find(String reference);

      List<TsmKCampaignZoneDto> save(List<TsmKCampaignZoneDto> dto);

      List<TsmKCampaignZoneDto> remove(List<TsmKCampaignZoneDto> dto);

      List<TsmKCampaignZoneDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKCampaignZoneDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKCampaignZoneDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKCampaignZoneDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size);

      Page<TsmKCampaignZoneDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size);

      Page<TsmKCampaignZoneDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size);

      Page<TsmKCampaignZoneDto> findByStoreZoneActivePurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone, Integer active, Integer page, Integer size);

      Page<TsmKCampaignZoneDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);

      Page<TsmKCampaignZoneDto> findByClientActivePurgedIsNullOrderByIdDesc(TsmKClientDto client, Integer active, Integer page, Integer size);

      Page<TsmKCampaignZoneDto> findByClientAgentActivePurgedIsNullOrderByIdDesc(TsmKClientDto clientAgent, Integer active, Integer page, Integer size);

      Page<TsmKCampaignZoneDto> findByExampleOrderByIdDesc(TsmKCampaignZoneDto tsmKCampaignZoneDto, Integer page, Integer size);

      Page<TsmKCampaignZoneDto> findByExampleOrderByIdDesc(TsmKCampaignZoneDto tsmKCampaignZoneDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKCampaignZoneDto> map(List<TsmKCampaignZoneEntity> source);

      Page<TsmKCampaignZoneDto> map(Page<TsmKCampaignZoneEntity> source);

      List<TsmKCampaignZoneEntity> mapReversed(List<TsmKCampaignZoneDto> source);

      Page<TsmKCampaignZoneEntity> mapReversed(Page<TsmKCampaignZoneDto> source);

}