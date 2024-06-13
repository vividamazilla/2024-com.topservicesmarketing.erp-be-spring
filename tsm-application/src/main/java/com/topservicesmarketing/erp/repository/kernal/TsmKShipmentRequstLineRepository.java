package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductTypeEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:11.
 */
public interface TsmKShipmentRequstLineRepository extends TsmXJpaRangeRepository<TsmKShipmentRequstLineEntity, Integer> {

    TsmKShipmentRequstLineEntity findByReference(String reference);

    List<TsmKShipmentRequstLineEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKShipmentRequstLineEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

//    Page<TsmKShipmentRequstLineEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);
//
//    Page<TsmKShipmentRequstLineEntity> findAllByShipmentRequestEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKShipmentRequestEntity shipmentRequest, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentRequstLineEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);
//
//    Page<TsmKShipmentRequstLineEntity> findAllByProductTypeEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmLProductTypeEntity productType, Integer active, Pageable pageable);

    Page<TsmKShipmentRequstLineEntity> findAllByOrderByIdDesc(Example<TsmKShipmentRequstLineEntity> example, Pageable pageable);

}