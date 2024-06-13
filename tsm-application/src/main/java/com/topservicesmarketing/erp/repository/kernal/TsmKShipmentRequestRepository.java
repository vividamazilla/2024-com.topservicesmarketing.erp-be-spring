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

    Page<TsmKShipmentRequestEntity> findAllByPurgedIsNullOrderByIdDesc(Pageable pageable);

    Page<TsmKShipmentRequestEntity> findAllByUserEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity user, Pageable pageable);

    Page<TsmKShipmentRequestEntity> findAllByCampaignEqualsAndPurgedIsNullOrderByIdDesc(TsmKCampaignEntity campaign, Pageable pageable);

    Page<TsmKShipmentRequestEntity> findAllByMerchantEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantEntity merchant, Pageable pageable);

    Page<TsmKShipmentRequestEntity> findAllByStoreEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreEntity store, Pageable pageable);

    Page<TsmKShipmentRequestEntity> findAllByStoreZoneEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreZoneEntity storeZone, Pageable pageable);

    Page<TsmKShipmentRequestEntity> findAllByPaymentStatusEqualsAndPurgedIsNullOrderByIdDesc(TsmLPaymentStatusEntity paymentStatus, Pageable pageable);

    Page<TsmKShipmentRequestEntity> findAllByDeliverStatusEqualsAndPurgedIsNullOrderByIdDesc(TsmLDeliverStatusEntity deliverStatus, Pageable pageable);

    Page<TsmKShipmentRequestEntity> findAllByOrderByIdDesc(Example<TsmKShipmentRequestEntity> example, Pageable pageable);

}