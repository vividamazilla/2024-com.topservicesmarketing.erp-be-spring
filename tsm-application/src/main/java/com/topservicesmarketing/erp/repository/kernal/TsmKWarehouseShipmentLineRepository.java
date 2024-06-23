package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseShipmentEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseShipmentLineEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:15.
 */
public interface TsmKWarehouseShipmentLineRepository extends TsmXJpaRangeRepository<TsmKWarehouseShipmentLineEntity, Integer> {

    TsmKWarehouseShipmentLineEntity findByReference(String reference);

    List<TsmKWarehouseShipmentLineEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseShipmentLineEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseShipmentLineEntity> findAllByShipmentAndActiveOrderByIdDesc(Integer shipment, Integer active);

    Page<TsmKWarehouseShipmentLineEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseShipmentLineEntity> findAllByShipmentEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer shipment, Integer active, Pageable pageable);

    Page<TsmKWarehouseShipmentLineEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);

    Page<TsmKWarehouseShipmentLineEntity> findAllByLocatorEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorEntity locator, Integer active, Pageable pageable);

    Page<TsmKWarehouseShipmentLineEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseShipmentLineEntity> example, Pageable pageable);

}