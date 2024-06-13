package com.topservicesmarketing.erp.repository.xtras;

import com.topservicesmarketing.erp.jpa.entity.xtras.TsmXExceptionEntity;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public interface TsmXExceptionRepository extends TsmXJpaRangeRepository<TsmXExceptionEntity, Integer> {

    TsmXExceptionEntity findByReference(String reference);

    List<TsmXExceptionEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmXExceptionEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

//    Page<TsmXExceptionEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmXExceptionEntity> findAllByOrderByIdDesc(Example<TsmXExceptionEntity> example, Pageable pageable);
}
