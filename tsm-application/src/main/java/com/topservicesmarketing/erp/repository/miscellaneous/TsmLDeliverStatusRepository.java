package com.topservicesmarketing.erp.repository.miscellaneous;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLDeliverStatusEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmLDeliverStatusRepository extends TsmXJpaRangeRepository<TsmLDeliverStatusEntity, Integer> {

    TsmLDeliverStatusEntity findByReference(String reference);

    List<TsmLDeliverStatusEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLDeliverStatusEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLDeliverStatusEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLDeliverStatusEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmLDeliverStatusEntity> findAllByOrderByIdDesc(Example<TsmLDeliverStatusEntity> example, Pageable pageable);

}