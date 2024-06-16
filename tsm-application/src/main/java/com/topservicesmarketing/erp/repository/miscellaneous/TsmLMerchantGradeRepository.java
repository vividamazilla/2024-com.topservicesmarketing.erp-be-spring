package com.topservicesmarketing.erp.repository.miscellaneous;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLMerchantGradeEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmLMerchantGradeRepository extends TsmXJpaRangeRepository<TsmLMerchantGradeEntity, Integer> {

    TsmLMerchantGradeEntity findByReference(String reference);

    List<TsmLMerchantGradeEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLMerchantGradeEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLMerchantGradeEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLMerchantGradeEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmLMerchantGradeEntity> findAllByOrderByIdDesc(Example<TsmLMerchantGradeEntity> example, Pageable pageable);

}