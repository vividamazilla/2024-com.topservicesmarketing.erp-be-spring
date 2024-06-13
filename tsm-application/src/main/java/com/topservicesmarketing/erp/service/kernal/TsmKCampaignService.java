package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLRegionDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKCampaignService {

      TsmKCampaignDto save(TsmKCampaignDto dto);

      TsmKCampaignDto remove(Integer id);

      TsmKCampaignDto remove(String reference);

      TsmKCampaignDto remove(TsmKCampaignDto dto);

      TsmKCampaignDto find(Integer id);

      TsmKCampaignDto find(String reference);

      List<TsmKCampaignDto> save(List<TsmKCampaignDto> dto);

      List<TsmKCampaignDto> remove(List<TsmKCampaignDto> dto);

      List<TsmKCampaignDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKCampaignDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKCampaignDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKCampaignDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);

      Page<TsmKCampaignDto> findByClientActivePurgedIsNullOrderByIdDesc(TsmKClientDto client, Integer active, Integer page, Integer size);

      Page<TsmKCampaignDto> findByClientAgentActivePurgedIsNullOrderByIdDesc(TsmKClientDto clientAgent, Integer active, Integer page, Integer size);

      Page<TsmKCampaignDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size);

      Page<TsmKCampaignDto> findByTargetRegionActivePurgedIsNullOrderByIdDesc(TsmLRegionDto targetRegion, Integer active, Integer page, Integer size);

      Page<TsmKCampaignDto> findByExampleOrderByIdDesc(TsmKCampaignDto tsmKCampaignDto, Integer page, Integer size);

      Page<TsmKCampaignDto> findByExampleOrderByIdDesc(TsmKCampaignDto tsmKCampaignDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKCampaignDto> map(List<TsmKCampaignEntity> source);

      Page<TsmKCampaignDto> map(Page<TsmKCampaignEntity> source);

      List<TsmKCampaignEntity> mapReversed(List<TsmKCampaignDto> source);

      Page<TsmKCampaignEntity> mapReversed(Page<TsmKCampaignDto> source);

}