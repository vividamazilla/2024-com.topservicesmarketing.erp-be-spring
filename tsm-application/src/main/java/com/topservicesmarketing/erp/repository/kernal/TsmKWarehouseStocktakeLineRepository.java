package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStocktakeEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStocktakeLineEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:15.
 */
public interface TsmKWarehouseStocktakeLineRepository extends TsmXJpaRangeRepository<TsmKWarehouseStocktakeLineEntity, Integer> {

    TsmKWarehouseStocktakeLineEntity findByReference(String reference);

    List<TsmKWarehouseStocktakeLineEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseStocktakeLineEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseStocktakeLineEntity> findAllByStocktakeAndActiveEqualsOrderByIdDesc(Integer stocktake, Integer active);

    Page<TsmKWarehouseStocktakeLineEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseStocktakeLineEntity> findAllByStocktakeEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer stocktake, Integer active, Pageable pageable);

    Page<TsmKWarehouseStocktakeLineEntity> findAllByLocatorEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorEntity locator, Integer active, Pageable pageable);

    Page<TsmKWarehouseStocktakeLineEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);

    Page<TsmKWarehouseStocktakeLineEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseStocktakeLineEntity> example, Pageable pageable);

}