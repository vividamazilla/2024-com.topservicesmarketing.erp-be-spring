package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStockEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:15.
 */
public interface TsmKWarehouseStockRepository extends TsmXJpaRangeRepository<TsmKWarehouseStockEntity, Integer> {

    TsmKWarehouseStockEntity findByReference(String reference);

    Long countAllByActiveEqualsAndPurgedIsNull(Integer active);

    List<TsmKWarehouseStockEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseStockEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseStockEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdAsc(Integer active);

    List<TsmKWarehouseStockEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmKWarehouseStockEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseStockEntity> findAllByLocatorEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorEntity locator, Integer active, Pageable pageable);

    Page<TsmKWarehouseStockEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);

    Page<TsmKWarehouseStockEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseStockEntity> example, Pageable pageable);

}