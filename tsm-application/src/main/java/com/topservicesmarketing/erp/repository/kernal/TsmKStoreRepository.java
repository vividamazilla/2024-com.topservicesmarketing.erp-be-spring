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
public interface TsmKStoreRepository extends TsmXJpaRangeRepository<TsmKStoreEntity, Integer> {

    TsmKStoreEntity findByReference(String reference);

    List<TsmKStoreEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStoreEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKStoreEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKStoreEntity> findAllByRegionEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmLRegionEntity region, Integer active, Pageable pageable);

    Page<TsmKStoreEntity> findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantEntity merchant, Integer active, Pageable pageable);

    Page<TsmKStoreEntity> findAllBySalesFollowUpEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity salesFollowUp, Integer active, Pageable pageable);

    Page<TsmKStoreEntity> findAllByStoreGradeEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmLStoreGradeEntity storeGrade, Integer active, Pageable pageable);

    Page<TsmKStoreEntity> findAllByOrderByIdDesc(Example<TsmKStoreEntity> example, Pageable pageable);

}