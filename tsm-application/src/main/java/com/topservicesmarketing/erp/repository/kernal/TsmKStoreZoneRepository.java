package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.*;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:11.
 */
public interface TsmKStoreZoneRepository extends TsmXJpaRangeRepository<TsmKStoreZoneEntity, Integer> {

    TsmKStoreZoneEntity findByReference(String reference);

    List<TsmKStoreZoneEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStoreZoneEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKStoreZoneEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKStoreZoneEntity> findAllByMerchantDealEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantDealEntity merchantDeal, Integer active, Pageable pageable);

    Page<TsmKStoreZoneEntity> findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantEntity merchant, Integer active, Pageable pageable);

    Page<TsmKStoreZoneEntity> findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreEntity store, Integer active, Pageable pageable);

    Page<TsmKStoreZoneEntity> findAllByOrderByIdDesc(Example<TsmKStoreZoneEntity> example, Pageable pageable);

}