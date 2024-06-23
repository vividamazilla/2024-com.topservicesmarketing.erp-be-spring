package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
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
public interface TsmKProductRepository extends TsmXJpaRangeRepository<TsmKProductEntity, Integer> {

    TsmKProductEntity findByReference(String reference);

    List<TsmKProductEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKProductEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKProductEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    List<TsmKProductEntity> findAllByNameContainsIgnoreCaseOrInformationContainsIgnoreCaseAndActiveEqualsAndPurgedIsNullOrderByNameAsc(String name, String information, Integer active);

    Page<TsmKProductEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKProductEntity> findAllByProductTypeEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmLProductTypeEntity productType, Integer active, Pageable pageable);

    Page<TsmKProductEntity> findAllByClientEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKClientEntity client, Integer active, Pageable pageable);

    Page<TsmKProductEntity> findAllByClientAgentEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKClientEntity clientAgent, Integer active, Pageable pageable);

    Page<TsmKProductEntity> findAllByOrderByIdDesc(Example<TsmKProductEntity> example, Pageable pageable);

}