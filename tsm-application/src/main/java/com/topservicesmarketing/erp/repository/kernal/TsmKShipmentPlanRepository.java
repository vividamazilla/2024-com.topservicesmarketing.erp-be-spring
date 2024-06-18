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
public interface TsmKShipmentPlanRepository extends TsmXJpaRangeRepository<TsmKShipmentPlanEntity, Integer> {

    TsmKShipmentPlanEntity findByReference(String reference);

    List<TsmKShipmentPlanEntity> deleteByUserAndCampaignAndStoreZone(TsmKUserEntity user, TsmKCampaignEntity campaign, TsmKStoreZoneEntity storeZone);

    List<TsmKShipmentPlanEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKShipmentPlanEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKShipmentPlanEntity> findAllByUserAndCampaignAndStoreZone(TsmKUserEntity user, TsmKCampaignEntity campaign, TsmKStoreZoneEntity storeZone);

    Page<TsmKShipmentPlanEntity> findAllByPurgedIsNullOrderByIdDesc(Pageable pageable);

    Page<TsmKShipmentPlanEntity> findAllByUserEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignEntity user, Pageable pageable);

    Page<TsmKShipmentPlanEntity> findAllByCampaignEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignEntity campaign, Pageable pageable);

    Page<TsmKShipmentPlanEntity> findAllByMerchantEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantEntity merchant, Pageable pageable);

    Page<TsmKShipmentPlanEntity> findAllByStoreEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreEntity store, Pageable pageable);

    Page<TsmKShipmentPlanEntity> findAllByStoreZoneEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreZoneEntity storeZone, Pageable pageable);

    Page<TsmKShipmentPlanEntity> findAllByProductEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Pageable pageable);

    Page<TsmKShipmentPlanEntity> findAllByOrderByIdDesc(Example<TsmKShipmentPlanEntity> example, Pageable pageable);

}