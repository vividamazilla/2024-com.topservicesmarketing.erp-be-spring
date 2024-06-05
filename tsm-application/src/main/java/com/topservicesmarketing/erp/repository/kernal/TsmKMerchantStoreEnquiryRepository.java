package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantStoreEnquiryEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKMerchantStoreEnquiryRepository extends TsmXJpaRangeRepository<TsmKMerchantStoreEnquiryEntity, Integer> {

    TsmKMerchantStoreEnquiryEntity findByReference(String reference);

    List<TsmKMerchantStoreEnquiryEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKMerchantStoreEnquiryEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKMerchantStoreEnquiryEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKMerchantStoreEnquiryEntity> findAllByOrderByIdDesc(Example<TsmKMerchantStoreEnquiryEntity> example, Pageable pageable);

}