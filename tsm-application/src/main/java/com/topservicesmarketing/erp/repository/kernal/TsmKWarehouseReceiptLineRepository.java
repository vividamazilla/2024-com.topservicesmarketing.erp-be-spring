package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseReceiptEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseReceiptLineEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:15.
 */
public interface TsmKWarehouseReceiptLineRepository extends TsmXJpaRangeRepository<TsmKWarehouseReceiptLineEntity, Integer> {

    TsmKWarehouseReceiptLineEntity findByReference(String reference);

    List<TsmKWarehouseReceiptLineEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseReceiptLineEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseReceiptLineEntity> findAllByReceiptEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer receipt, Integer active);

    Page<TsmKWarehouseReceiptLineEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseReceiptLineEntity> findAllByReceiptEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer receipt, Integer active, Pageable pageable);

    Page<TsmKWarehouseReceiptLineEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);

    Page<TsmKWarehouseReceiptLineEntity> findAllByLocatorEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorEntity locator, Integer active, Pageable pageable);

    Page<TsmKWarehouseReceiptLineEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseReceiptLineEntity> example, Pageable pageable);

}