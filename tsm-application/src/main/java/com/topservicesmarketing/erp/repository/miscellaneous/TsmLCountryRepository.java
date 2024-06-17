package com.topservicesmarketing.erp.repository.miscellaneous;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLCountryEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmLCountryRepository extends TsmXJpaRangeRepository<TsmLCountryEntity, Integer> {

    TsmLCountryEntity findByReference(String reference);

    List<TsmLCountryEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLCountryEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLCountryEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLCountryEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmLCountryEntity> findAllByOrderByIdDesc(Example<TsmLCountryEntity> example, Pageable pageable);

}