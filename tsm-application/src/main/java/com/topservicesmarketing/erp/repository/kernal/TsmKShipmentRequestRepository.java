package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLDeliverStatusEntity;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLPaymentStatusEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:11.
 */
public interface TsmKShipmentRequestRepository extends TsmXJpaRangeRepository<TsmKShipmentRequestEntity, Integer> {

    TsmKShipmentRequestEntity findByReference(String reference);

    List<TsmKShipmentRequestEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKShipmentRequestEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

//    Page<TsmKShipmentRequestEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);
//
//    Page<TsmKShipmentRequestEntity> findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity user, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentRequestEntity> findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignEntity campaign, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentRequestEntity> findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantEntity merchant, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentRequestEntity> findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreEntity store, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentRequestEntity> findAllByStoreZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreZoneEntity storeZone, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentRequestEntity> findAllByPaymentStatusEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmLPaymentStatusEntity paymentStatus, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentRequestEntity> findAllByDeliverStatusEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmLDeliverStatusEntity deliverStatus, Integer active, Pageable pageable);

    Page<TsmKShipmentRequestEntity> findAllByOrderByIdDesc(Example<TsmKShipmentRequestEntity> example, Pageable pageable);

}