package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKMerchantStoreRepository extends TsmXJpaRangeRepository<TsmKStoreEntity, Integer> {

    TsmKStoreEntity findByReference(String reference);

    List<TsmKStoreEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStoreEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKStoreEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKStoreEntity> findAllByOrderByIdDesc(Example<TsmKStoreEntity> example, Pageable pageable);

}