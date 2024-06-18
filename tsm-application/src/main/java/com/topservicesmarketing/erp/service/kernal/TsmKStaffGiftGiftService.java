package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffGiftGiftEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKStaffGiftGiftService {

    TsmKStaffGiftGiftDto save(TsmKStaffGiftGiftDto dto);

    TsmKStaffGiftGiftDto remove(Integer id);

    TsmKStaffGiftGiftDto remove(String reference);

    TsmKStaffGiftGiftDto remove(TsmKStaffGiftGiftDto dto);

    TsmKStaffGiftGiftDto find(TsmKCampaignZoneDto campaignZone, TsmKUserDto user);

    TsmKStaffGiftGiftDto find(Integer id);

    TsmKStaffGiftGiftDto find(String reference);

    List<TsmKStaffGiftGiftDto> save(List<TsmKStaffGiftGiftDto> dto);

    List<TsmKStaffGiftGiftDto> remove(List<TsmKStaffGiftGiftDto> dto);

    List<TsmKStaffGiftGiftDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStaffGiftGiftDto> findByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKStaffGiftGiftDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKStaffGiftGiftDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer active, Integer page, Integer size);

    Page<TsmKStaffGiftGiftDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size);

    Page<TsmKStaffGiftGiftDto> findByCampaignZoneActivePurgedIsNullOrderByIdDesc(TsmKCampaignZoneDto campaignZone, Integer active, Integer page, Integer size);

    Page<TsmKStaffGiftGiftDto> findByCampaignGiftActivePurgedIsNullOrderByIdDesc(TsmKCampaignGiftDto campaignGift, Integer active, Integer page, Integer size);

    Page<TsmKStaffGiftGiftDto> findByExampleOrderByIdDesc(TsmKStaffGiftGiftDto tsmKStaffGiftGiftDto, Integer page, Integer size);

    Page<TsmKStaffGiftGiftDto> findByExampleOrderByIdDesc(TsmKStaffGiftGiftDto tsmKStaffGiftGiftDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKStaffGiftGiftDto> map(List<TsmKStaffGiftGiftEntity> source);

    Page<TsmKStaffGiftGiftDto> map(Page<TsmKStaffGiftGiftEntity> source);

    List<TsmKStaffGiftGiftEntity> mapReversed(List<TsmKStaffGiftGiftDto> source);

    Page<TsmKStaffGiftGiftEntity> mapReversed(Page<TsmKStaffGiftGiftDto> source);

}