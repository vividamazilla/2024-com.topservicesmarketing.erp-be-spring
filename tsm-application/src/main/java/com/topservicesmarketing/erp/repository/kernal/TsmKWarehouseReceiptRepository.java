package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseReceiptEntity;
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
public interface TsmKWarehouseReceiptRepository extends TsmXJpaRangeRepository<TsmKWarehouseReceiptEntity, Integer> {

    TsmKWarehouseReceiptEntity findByReference(String reference);

    List<TsmKWarehouseReceiptEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseReceiptEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseReceiptEntity> findAllByDocumentNumberContainsIgnoreCaseAndClient_NameContainsIgnoreCaseAndReceiptDateBetweenAndActiveEqualsOrderByIdDesc(String documentNumber, String clientName, Date from, Date to, Integer active);

    Page<TsmKWarehouseReceiptEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKWarehouseReceiptEntity> findAllByClientEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKClientEntity client, Integer active, Pageable pageable);

    Page<TsmKWarehouseReceiptEntity> findAllByOrderByIdDesc(Example<TsmKWarehouseReceiptEntity> example, Pageable pageable);

}