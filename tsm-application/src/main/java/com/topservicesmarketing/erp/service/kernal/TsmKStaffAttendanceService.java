package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.*;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffAttendanceEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKStaffAttendanceService {

    TsmKStaffAttendanceDto save(TsmKStaffAttendanceDto dto);

    TsmKStaffAttendanceDto remove(Integer id);

    TsmKStaffAttendanceDto remove(String reference);

    TsmKStaffAttendanceDto remove(TsmKStaffAttendanceDto dto);

    TsmKStaffAttendanceDto find(Integer id);

    TsmKStaffAttendanceDto find(String reference);

    List<TsmKStaffAttendanceDto> save(List<TsmKStaffAttendanceDto> dto);

    List<TsmKStaffAttendanceDto> remove(List<TsmKStaffAttendanceDto> dto);

    List<TsmKStaffAttendanceDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStaffAttendanceDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKStaffAttendanceDto> findAllByUserClockBetweenOrderByIdDesc(TsmKUserDto user, Long from, Long to);

    Page<TsmKStaffAttendanceDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKStaffAttendanceDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer active, Integer page, Integer size);

    Page<TsmKStaffAttendanceDto> findByStaffRosterActivePurgedIsNullOrderByIdDesc(TsmKStaffRosterDto staffRoster, Integer active, Integer page, Integer size);

    Page<TsmKStaffAttendanceDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size);

    Page<TsmKStaffAttendanceDto> findByCampaignZoneActivePurgedIsNullOrderByIdDesc(TsmKCampaignZoneDto campaignZone, Integer active, Integer page, Integer size);

    Page<TsmKStaffAttendanceDto> findByExampleOrderByIdDesc(TsmKStaffAttendanceDto tsmKStaffAttendanceDto, Integer page, Integer size);

    Page<TsmKStaffAttendanceDto> findByExampleOrderByIdDesc(TsmKStaffAttendanceDto tsmKStaffAttendanceDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKStaffAttendanceDto> map(List<TsmKStaffAttendanceEntity> source);

    Page<TsmKStaffAttendanceDto> map(Page<TsmKStaffAttendanceEntity> source);

    List<TsmKStaffAttendanceEntity> mapReversed(List<TsmKStaffAttendanceDto> source);

    Page<TsmKStaffAttendanceEntity> mapReversed(Page<TsmKStaffAttendanceDto> source);

}