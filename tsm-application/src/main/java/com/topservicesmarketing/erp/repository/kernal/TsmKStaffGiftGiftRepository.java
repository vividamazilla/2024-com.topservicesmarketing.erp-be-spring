package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:11.
 */
public interface TsmKStaffGiftGiftRepository extends TsmXJpaRangeRepository<TsmKStaffGiftGiftEntity, Integer> {

    TsmKStaffGiftGiftEntity findByReference(String reference);

    TsmKStaffGiftGiftEntity findByCampaignZoneAndUser(TsmKCampaignZoneEntity campaignZone, TsmKUserEntity user);

    List<TsmKStaffGiftGiftEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStaffGiftGiftEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKStaffGiftGiftEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKStaffGiftGiftEntity> findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity user, Integer active, Pageable pageable);

    Page<TsmKStaffGiftGiftEntity> findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignEntity campaign, Integer active, Pageable pageable);

    Page<TsmKStaffGiftGiftEntity> findAllByCampaignZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignZoneEntity campaignZone, Integer active, Pageable pageable);

    Page<TsmKStaffGiftGiftEntity> findAllByCampaignGiftEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignGiftEntity campaignGift, Integer active, Pageable pageable);

    Page<TsmKStaffGiftGiftEntity> findAllByOrderByIdDesc(Example<TsmKStaffGiftGiftEntity> example, Pageable pageable);

}