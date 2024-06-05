package com.topservicesmarketing.erp.repository.miscellaneous;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLMerchantStoreGradeEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmLMerchantStoreGradeRepository extends TsmXJpaRangeRepository<TsmLMerchantStoreGradeEntity, Integer> {

    TsmLMerchantStoreGradeEntity findByReference(String reference);

    List<TsmLMerchantStoreGradeEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLMerchantStoreGradeEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmLMerchantStoreGradeEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmLMerchantStoreGradeEntity> findAllByOrderByIdDesc(Example<TsmLMerchantStoreGradeEntity> example, Pageable pageable);

}