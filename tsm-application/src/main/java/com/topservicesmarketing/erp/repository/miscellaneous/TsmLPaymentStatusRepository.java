package com.topservicesmarketing.erp.repository.miscellaneous;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLPaymentStatusEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmLPaymentStatusRepository extends TsmXJpaRangeRepository<TsmLPaymentStatusEntity, Integer> {

    TsmLPaymentStatusEntity findByReference(String reference);

    List<TsmLPaymentStatusEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLPaymentStatusEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLPaymentStatusEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLPaymentStatusEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmLPaymentStatusEntity> findAllByOrderByIdDesc(Example<TsmLPaymentStatusEntity> example, Pageable pageable);

}