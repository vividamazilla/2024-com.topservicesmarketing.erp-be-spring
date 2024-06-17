package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKUserEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:11.
 */
public interface TsmKClientRepository extends TsmXJpaRangeRepository<TsmKClientEntity, Integer> {

    TsmKClientEntity findByReference(String reference);

    List<TsmKClientEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKClientEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKClientEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmKClientEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKClientEntity> findAllBySalesFollowUpEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKUserEntity salesFollowUp, Integer active, Pageable pageable);

    Page<TsmKClientEntity> findAllByOrderByIdDesc(Example<TsmKClientEntity> example, Pageable pageable);

}