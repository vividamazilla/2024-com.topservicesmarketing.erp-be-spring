package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKStoreDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseShipmentDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseShipmentEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseShipmentService {

    TsmKWarehouseShipmentDto save(TsmKWarehouseShipmentDto dto);

    TsmKWarehouseShipmentDto remove(Integer id);

    TsmKWarehouseShipmentDto remove(String reference);

    TsmKWarehouseShipmentDto remove(TsmKWarehouseShipmentDto dto);

    TsmKWarehouseShipmentDto find(Integer id);

    TsmKWarehouseShipmentDto find(String reference);

    List<TsmKWarehouseShipmentDto> save(List<TsmKWarehouseShipmentDto> dto);

    List<TsmKWarehouseShipmentDto> remove(List<TsmKWarehouseShipmentDto> dto);

    List<TsmKWarehouseShipmentDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseShipmentDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseShipmentDto> findAllByDocumentNumberStore_NameShipmentDateBetween(TsmKWarehouseShipmentDto tsmKWarehouseShipmentDto, String dateFrom, String dateTo) throws ParseException;

    Page<TsmKWarehouseShipmentDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKWarehouseShipmentDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseShipmentDto> findByExampleOrderByIdDesc(TsmKWarehouseShipmentDto tsmKWarehouseShipmentDto, Integer page, Integer size);

    Page<TsmKWarehouseShipmentDto> findByExampleOrderByIdDesc(TsmKWarehouseShipmentDto tsmKWarehouseShipmentDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKWarehouseShipmentDto> map(List<TsmKWarehouseShipmentEntity> source);

    Page<TsmKWarehouseShipmentDto> map(Page<TsmKWarehouseShipmentEntity> source);

    List<TsmKWarehouseShipmentEntity> mapReversed(List<TsmKWarehouseShipmentDto> source);

    Page<TsmKWarehouseShipmentEntity> mapReversed(Page<TsmKWarehouseShipmentDto> source);

}