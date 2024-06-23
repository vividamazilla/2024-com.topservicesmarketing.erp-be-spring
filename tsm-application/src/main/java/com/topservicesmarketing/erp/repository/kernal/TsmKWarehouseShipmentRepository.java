package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseShipmentEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.sql.Date;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:15.
 */
public interface TsmKWarehouseShipmentRepository extends TsmXJpaRangeRepository<TsmKWarehouseShipmentEntity, Integer> {

    TsmKWarehouseShipmentEntity findByReference(String reference);

    List<TsmKWarehouseShipmentEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseShipmentEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseShipmentEntity> findAllByDocumentNumberContainsIgnoreCaseAndStore_NameContainsIgnoreCaseAndShipmentDateBetweenAndActiveEqualsOrderByIdDesc(String documentNumber, String StoreName, Date from, Date to, Integer active);

    Page<TsmKWarehouseShipmentEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseShipmentEntity> findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreEntity store, Integer active, Pageable pageable);

    Page<TsmKWarehouseShipmentEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseShipmentEntity> example, Pageable pageable);

}