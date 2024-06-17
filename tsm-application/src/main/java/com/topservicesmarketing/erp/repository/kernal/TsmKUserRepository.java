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
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKUserRepository extends TsmXJpaRangeRepository<TsmKUserEntity, Integer> {

    TsmKUserEntity findByReference(String reference);

    TsmKUserEntity findByIdentifier(String identifier);

    List<TsmKUserEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKUserEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKUserEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKUserEntity> findAllByClientEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKClientEntity client, Integer active, Pageable pageable);

    Page<TsmKUserEntity> findAllByOrderByIdDesc(Example<TsmKUserEntity> example, Pageable pageable);

}