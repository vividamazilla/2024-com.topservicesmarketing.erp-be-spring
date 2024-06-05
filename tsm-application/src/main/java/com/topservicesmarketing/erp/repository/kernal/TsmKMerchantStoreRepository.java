package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantStoreEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKMerchantStoreRepository extends TsmXJpaRangeRepository<TsmKMerchantStoreEntity, Integer> {

    TsmKMerchantStoreEntity findByReference(String reference);

    List<TsmKMerchantStoreEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKMerchantStoreEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKMerchantStoreEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKMerchantStoreEntity> findAllByOrderByIdDesc(Example<TsmKMerchantStoreEntity> example, Pageable pageable);

}