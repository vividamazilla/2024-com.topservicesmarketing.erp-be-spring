package com.topservicesmarketing.erp.repository.miscellaneous;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLRegionEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmLRegionRepository extends TsmXJpaRangeRepository<TsmLRegionEntity, Integer> {

    TsmLRegionEntity findByReference(String reference);

    List<TsmLRegionEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLRegionEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLRegionEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLRegionEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmLRegionEntity> findAllByOrderByIdDesc(Example<TsmLRegionEntity> example, Pageable pageable);

}