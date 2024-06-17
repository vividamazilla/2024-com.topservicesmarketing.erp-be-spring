package com.topservicesmarketing.erp.repository.miscellaneous;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLStoreGradeEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:11.
 */
public interface TsmLStoreGradeRepository extends TsmXJpaRangeRepository<TsmLStoreGradeEntity, Integer> {

    TsmLStoreGradeEntity findByReference(String reference);

    List<TsmLStoreGradeEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLStoreGradeEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLStoreGradeEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLStoreGradeEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmLStoreGradeEntity> findAllByOrderByIdDesc(Example<TsmLStoreGradeEntity> example, Pageable pageable);

}