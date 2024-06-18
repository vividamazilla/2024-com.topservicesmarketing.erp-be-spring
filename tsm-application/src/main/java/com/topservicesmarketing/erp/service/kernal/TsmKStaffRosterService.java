package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignZoneDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKStaffRosterDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffRosterEntity;
import org.springframework.data.domain.Page;

import java.sql.Date;
import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKStaffRosterService {

    TsmKStaffRosterDto save(TsmKStaffRosterDto dto);

    TsmKStaffRosterDto remove(Integer id);

    TsmKStaffRosterDto remove(String reference);

    TsmKStaffRosterDto remove(TsmKStaffRosterDto dto);

    TsmKStaffRosterDto find(Integer id);

    TsmKStaffRosterDto find(String reference);

    TsmKStaffRosterDto findFirstByDutyDateGreaterThanEqualOOrderByDutyDateDesc(TsmKUserDto user, Date date);

    List<TsmKStaffRosterDto> findByDutyDateBetweenOrderByDutyDateDesc(TsmKUserDto user, Date from, Date to);

    List<TsmKStaffRosterDto> save(List<TsmKStaffRosterDto> dto);

    List<TsmKStaffRosterDto> remove(List<TsmKStaffRosterDto> dto);

    List<TsmKStaffRosterDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStaffRosterDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKStaffRosterDto> findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, TsmKCampaignDto campaign, Integer active);

    List<TsmKStaffRosterDto> findByUserAndCampiagnZoneAndActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, TsmKCampaignZoneDto campaignZoneDto, Integer active);

    Page<TsmKStaffRosterDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKStaffRosterDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer active, Integer page, Integer size);

    Page<TsmKStaffRosterDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size);

    Page<TsmKStaffRosterDto> findByCampaignZoneActivePurgedIsNullOrderByIdDesc(TsmKCampaignZoneDto campaignZone, Integer active, Integer page, Integer size);

    Page<TsmKStaffRosterDto> findByExampleOrderByIdDesc(TsmKStaffRosterDto tsmKStaffRosterDto, Integer page, Integer size);

    Page<TsmKStaffRosterDto> findByExampleOrderByIdDesc(TsmKStaffRosterDto tsmKStaffRosterDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKStaffRosterDto> map(List<TsmKStaffRosterEntity> source);

    Page<TsmKStaffRosterDto> map(Page<TsmKStaffRosterEntity> source);

    List<TsmKStaffRosterEntity> mapReversed(List<TsmKStaffRosterDto> source);

    Page<TsmKStaffRosterEntity> mapReversed(Page<TsmKStaffRosterDto> source);

}