package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignGiftEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKCampaignGiftService {

    TsmKCampaignGiftDto save(TsmKCampaignGiftDto dto);

    TsmKCampaignGiftDto remove(Integer id);

    TsmKCampaignGiftDto remove(String reference);

    TsmKCampaignGiftDto remove(TsmKCampaignGiftDto dto);

    TsmKCampaignGiftDto find(Integer id);

    TsmKCampaignGiftDto find(String reference);

    TsmKCampaignGiftDto findByCampaignAndGiftOrderByIdDesc(Integer campaign, Integer gift);

    List<TsmKCampaignGiftDto> save(List<TsmKCampaignGiftDto> dto);

    List<TsmKCampaignGiftDto> remove(List<TsmKCampaignGiftDto> dto);

    List<TsmKCampaignGiftDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKCampaignGiftDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKCampaignGiftDto> findByCampaignOrderByIdDesc(Integer campaign);

    Page<TsmKCampaignGiftDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKCampaignGiftDto> findByCampaignActivePurgedIsNullOrderByIdDesc(Integer campaign, Integer active, Integer page, Integer size);

    Page<TsmKCampaignGiftDto> findByGiftActivePurgedIsNullOrderByIdDesc(TsmKProductDto gift, Integer active, Integer page, Integer size);

    Page<TsmKCampaignGiftDto> findByExampleOrderByIdDesc(TsmKCampaignGiftDto tsmKCampaignGiftDto, Integer page, Integer size);

    Page<TsmKCampaignGiftDto> findByExampleOrderByIdDesc(TsmKCampaignGiftDto tsmKCampaignGiftDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKCampaignGiftDto> map(List<TsmKCampaignGiftEntity> source);

    Page<TsmKCampaignGiftDto> map(Page<TsmKCampaignGiftEntity> source);

    List<TsmKCampaignGiftEntity> mapReversed(List<TsmKCampaignGiftDto> source);

    Page<TsmKCampaignGiftEntity> mapReversed(Page<TsmKCampaignGiftDto> source);

}