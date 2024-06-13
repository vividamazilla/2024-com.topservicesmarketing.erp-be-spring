package com.topservicesmarketing.erp.repository.miscellaneous;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLL10nEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmLL10nRepository extends TsmXJpaRangeRepository<TsmLL10nEntity, Integer> {

    TsmLL10nEntity findByReference(String reference);

    List<TsmLL10nEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLL10nEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

//    Page<TsmLL10nEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmLL10nEntity> findAllByOrderByIdDesc(Example<TsmLL10nEntity> example, Pageable pageable);

}