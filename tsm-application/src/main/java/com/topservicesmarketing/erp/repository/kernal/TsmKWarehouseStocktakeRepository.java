package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStocktakeEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:15.
 */
public interface TsmKWarehouseStocktakeRepository extends TsmXJpaRangeRepository<TsmKWarehouseStocktakeEntity, Integer> {

    TsmKWarehouseStocktakeEntity findByReference(String reference);

    List<TsmKWarehouseStocktakeEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseStocktakeEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKWarehouseStocktakeEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseStocktakeEntity> findAllByWarehouseEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKWarehouseEntity warehouse, Integer active, Pageable pageable);

    Page<TsmKWarehouseStocktakeEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseStocktakeEntity> example, Pageable pageable);

}