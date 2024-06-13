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

    List<TsmKShipmentPlanEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKShipmentPlanEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

//    Page<TsmKShipmentPlanEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);
//
//    Page<TsmKShipmentPlanEntity> findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignEntity user, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentPlanEntity> findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignEntity campaign, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentPlanEntity> findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantEntity merchant, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentPlanEntity> findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreEntity store, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentPlanEntity> findAllByStoreZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreZoneEntity storeZone, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentPlanEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);

    Page<TsmKShipmentPlanEntity> findAllByOrderByIdDesc(Example<TsmKShipmentPlanEntity> example, Pageable pageable);

}