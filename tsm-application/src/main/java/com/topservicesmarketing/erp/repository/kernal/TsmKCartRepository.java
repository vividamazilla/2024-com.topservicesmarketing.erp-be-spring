package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCartEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKCartRepository extends TsmXJpaRangeRepository<TsmKCartEntity, Integer> {

    TsmKCartEntity findByReference(String reference);

    List<TsmKCartEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKCartEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKCartEntity> findAllByPurgedIsNullOrderByIdDesc(Pageable pageable);

    Page<TsmKCartEntity> findAllByOrderByIdDesc(Example<TsmKCartEntity> example, Pageable pageable);

}