package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKUserEntity;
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
public interface TsmKMerchantRepository extends TsmXJpaRangeRepository<TsmKMerchantEntity, Integer> {

    TsmKMerchantEntity findByReference(String reference);

    List<TsmKMerchantEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKMerchantEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKMerchantEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmKMerchantEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKMerchantEntity> findAllBySalesReferrerEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity salesReferrer, Integer active, Pageable pageable);

    Page<TsmKMerchantEntity> findAllBySalesFollowUpEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity salesFollowUp, Integer active, Pageable pageable);

    Page<TsmKMerchantEntity> findAllByMerchantGradeEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmLMerchantGradeEntity merchantGrade, Integer active, Pageable pageable);

    Page<TsmKMerchantEntity> findAllByOrderByIdDesc(Example<TsmKMerchantEntity> example, Pageable pageable);

}