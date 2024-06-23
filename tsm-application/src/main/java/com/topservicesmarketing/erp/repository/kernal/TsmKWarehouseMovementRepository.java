package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseMovementEntity;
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
public interface TsmKWarehouseMovementRepository extends TsmXJpaRangeRepository<TsmKWarehouseMovementEntity, Integer> {

    TsmKWarehouseMovementEntity findByReference(String reference);

    List<TsmKWarehouseMovementEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseMovementEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseMovementEntity> findAllByDocumentNumberContainsIgnoreCaseAndMovementDateBetweenAndActiveEqualsOrderByIdDesc(String documentNumber, Date from, Date to, Integer active);

    Page<TsmKWarehouseMovementEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseMovementEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseMovementEntity> example, Pageable pageable);

}