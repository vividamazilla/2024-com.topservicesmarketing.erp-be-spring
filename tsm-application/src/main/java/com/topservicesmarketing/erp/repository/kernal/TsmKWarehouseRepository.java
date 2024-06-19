package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:15.
 */
public interface TsmKWarehouseRepository extends TsmXJpaRangeRepository<TsmKWarehouseEntity, Integer> {

    TsmKWarehouseEntity findByReference(String reference);

    List<TsmKWarehouseEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKWarehouseEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseEntity> example, Pageable pageable);

}