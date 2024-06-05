package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKPurchaseProductEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKPurchaseProductRepository extends TsmXJpaRangeRepository<TsmKPurchaseProductEntity, Integer> {

    TsmKPurchaseProductEntity findByReference(String reference);

    List<TsmKPurchaseProductEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKPurchaseProductEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKPurchaseProductEntity> findAllByPurgedIsNullOrderByIdDesc(Pageable pageable);

    Page<TsmKPurchaseProductEntity> findAllByOrderByIdDesc(Example<TsmKPurchaseProductEntity> example, Pageable pageable);

}