package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.sql.Date;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKStaffAttendanceRepository extends TsmXJpaRangeRepository<TsmKStaffAttendanceEntity, Integer> {

    TsmKStaffAttendanceEntity findByReference(String reference);

    List<TsmKStaffAttendanceEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStaffAttendanceEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKStaffAttendanceEntity> findAllByUserEqualsAndClockBetweenOrderByIdDesc(TsmKUserEntity user, Date from, Date to);

    Page<TsmKStaffAttendanceEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKStaffAttendanceEntity> findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity user, Integer active, Pageable pageable);

    Page<TsmKStaffAttendanceEntity> findAllByStaffRosterEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKStaffRosterEntity staffRoster, Integer active, Pageable pageable);

    Page<TsmKStaffAttendanceEntity> findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignEntity campaign, Integer active, Pageable pageable);

    Page<TsmKStaffAttendanceEntity> findAllByCampaignZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignZoneEntity campaignZone, Integer active, Pageable pageable);

    Page<TsmKStaffAttendanceEntity> findAllByOrderByIdDesc(Example<TsmKStaffAttendanceEntity> example, Pageable pageable);

}