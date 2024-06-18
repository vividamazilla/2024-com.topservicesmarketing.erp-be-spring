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
 * Created by Tree.Yip on 11/06/2024 08:46:11.
 */
public interface TsmKStaffRosterRepository extends TsmXJpaRangeRepository<TsmKStaffRosterEntity, Integer> {

    TsmKStaffRosterEntity findByReference(String reference);

    TsmKStaffRosterEntity findFirstByUserAndDutyDateGreaterThanEqualOrderByDutyDateDesc(TsmKUserEntity user, Date date);

    List<TsmKStaffRosterEntity> findByUserAndDutyDateBetweenOrderByDutyDateDesc(TsmKUserEntity user, Date from, Date to);

    List<TsmKStaffRosterEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStaffRosterEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKStaffRosterEntity> findAllByUserEqualsAndCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity user, TsmKCampaignEntity campaign, Integer active);

    List<TsmKStaffRosterEntity> findAllByUserEqualsAndCampaignZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity user, TsmKCampaignZoneEntity campaignZone, Integer active);

    Page<TsmKStaffRosterEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKStaffRosterEntity> findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity user, Integer active, Pageable pageable);

    Page<TsmKStaffRosterEntity> findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignEntity campaign, Integer active, Pageable pageable);

    Page<TsmKStaffRosterEntity> findAllByCampaignZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignZoneEntity campaignZone, Integer active, Pageable pageable);

    Page<TsmKStaffRosterEntity> findAllByOrderByIdDesc(Example<TsmKStaffRosterEntity> example, Pageable pageable);

}