package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreEnquiryEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKMerchantStoreEnquiryRepository extends TsmXJpaRangeRepository<TsmKStoreEnquiryEntity, Integer> {

    TsmKStoreEnquiryEntity findByReference(String reference);

    List<TsmKStoreEnquiryEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStoreEnquiryEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKStoreEnquiryEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKStoreEnquiryEntity> findAllByOrderByIdDesc(Example<TsmKStoreEnquiryEntity> example, Pageable pageable);

}