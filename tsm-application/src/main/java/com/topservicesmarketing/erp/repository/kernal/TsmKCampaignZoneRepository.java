package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKCampaignZoneRepository extends TsmXJpaRangeRepository<TsmKCampaignZoneEntity, Integer> {

    TsmKCampaignZoneEntity findByReference(String reference);

    List<TsmKCampaignZoneEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKCampaignZoneEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKCampaignZoneEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmKCampaignZoneEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKCampaignZoneEntity> findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer campaign, Integer active, Pageable pageable);

    Page<TsmKCampaignZoneEntity> findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer merchant, Integer active, Pageable pageable);

    Page<TsmKCampaignZoneEntity> findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer store, Integer active, Pageable pageable);

    Page<TsmKCampaignZoneEntity> findAllByStoreZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreZoneEntity storeZone, Integer active, Pageable pageable);

    Page<TsmKCampaignZoneEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);

    Page<TsmKCampaignZoneEntity> findAllByClientEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKClientEntity client, Integer active, Pageable pageable);

    Page<TsmKCampaignZoneEntity> findAllByClientAgentEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKClientEntity clientAgent, Integer active, Pageable pageable);

    Page<TsmKCampaignZoneEntity> findAllByOrderByIdDesc(Example<TsmKCampaignZoneEntity> example, Pageable pageable);


}