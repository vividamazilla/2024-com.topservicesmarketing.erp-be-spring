package com.topservicesmarketing.erp.repository.miscellaneous;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductTypeEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmLProductTypeRepository extends TsmXJpaRangeRepository<TsmLProductTypeEntity, Integer> {

    TsmLProductTypeEntity findByReference(String reference);

    List<TsmLProductTypeEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLProductTypeEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLProductTypeEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLProductTypeEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmLProductTypeEntity> findAllByOrderByIdDesc(Example<TsmLProductTypeEntity> example, Pageable pageable);

}