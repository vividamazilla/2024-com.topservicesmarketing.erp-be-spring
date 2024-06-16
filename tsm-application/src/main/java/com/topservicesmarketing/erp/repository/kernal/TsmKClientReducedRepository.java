package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientReducedEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

public interface TsmKClientReducedRepository extends TsmXJpaRangeRepository<TsmKClientReducedEntity, Integer> {
    
    TsmKClientReducedEntity findByReference(String reference);

    List<TsmKClientReducedEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKClientReducedEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKClientReducedEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmKClientReducedEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKClientReducedEntity> findAllBySalesFollowUpEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer salesFollowUp, Integer active, Pageable pageable);

    Page<TsmKClientReducedEntity> findAllByOrderByIdDesc(Example<TsmKClientReducedEntity> example, Pageable pageable);
}
