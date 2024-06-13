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
public interface TsmKStoreEnquiryRepository extends TsmXJpaRangeRepository<TsmKStoreEnquiryEntity, Integer> {

    TsmKStoreEnquiryEntity findByReference(String reference);

    List<TsmKStoreEnquiryEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStoreEnquiryEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKStoreEnquiryEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKStoreEnquiryEntity> findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity user, Integer active, Pageable pageable);

    Page<TsmKStoreEnquiryEntity> findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantEntity merchant, Integer active, Pageable pageable);

    Page<TsmKStoreEnquiryEntity> findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreEntity store, Integer active, Pageable pageable);

    Page<TsmKStoreEnquiryEntity> findAllByOrderByIdDesc(Example<TsmKStoreEnquiryEntity> example, Pageable pageable);

}