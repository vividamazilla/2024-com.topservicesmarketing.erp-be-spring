package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:15.
 */
public interface TsmKWarehouseLocatorRepository extends TsmXJpaRangeRepository<TsmKWarehouseLocatorEntity, Integer> {

    TsmKWarehouseLocatorEntity findByReference(String reference);

    List<TsmKWarehouseLocatorEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseLocatorEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseLocatorEntity> findAllByActiveEqualsOrderByIdDesc(Integer active);

    Page<TsmKWarehouseLocatorEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseLocatorEntity> findAllByWarehouseEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKWarehouseEntity warehouse, Integer active, Pageable pageable);

    Page<TsmKWarehouseLocatorEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseLocatorEntity> example, Pageable pageable);

}