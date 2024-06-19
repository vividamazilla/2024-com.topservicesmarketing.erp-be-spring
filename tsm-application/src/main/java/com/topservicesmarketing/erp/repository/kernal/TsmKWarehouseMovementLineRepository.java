package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseMovementEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseMovementLineEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:15.
 */
public interface TsmKWarehouseMovementLineRepository extends TsmXJpaRangeRepository<TsmKWarehouseMovementLineEntity, Integer> {

    TsmKWarehouseMovementLineEntity findByReference(String reference);

    List<TsmKWarehouseMovementLineEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseMovementLineEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKWarehouseMovementLineEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseMovementLineEntity> findAllByMovementEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKWarehouseMovementEntity movement, Integer active, Pageable pageable);

    Page<TsmKWarehouseMovementLineEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);

    Page<TsmKWarehouseMovementLineEntity> findAllByLocatorEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorEntity locator, Integer active, Pageable pageable);

    Page<TsmKWarehouseMovementLineEntity> findAllByLocatorToEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorEntity locatorTo, Integer active, Pageable pageable);

    Page<TsmKWarehouseMovementLineEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseMovementLineEntity> example, Pageable pageable);

}