package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseMovementDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseMovementEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseMovementService {

    TsmKWarehouseMovementDto save(TsmKWarehouseMovementDto dto);

    TsmKWarehouseMovementDto remove(Integer id);

    TsmKWarehouseMovementDto remove(String reference);

    TsmKWarehouseMovementDto remove(TsmKWarehouseMovementDto dto);

    TsmKWarehouseMovementDto find(Integer id);

    TsmKWarehouseMovementDto find(String reference);

    List<TsmKWarehouseMovementDto> save(List<TsmKWarehouseMovementDto> dto);

    List<TsmKWarehouseMovementDto> remove(List<TsmKWarehouseMovementDto> dto);

    List<TsmKWarehouseMovementDto> findAllByDocumentNumberMovementDateBetween(TsmKWarehouseMovementDto tsmKWarehouseMovementDto, String dateFrom, String dateTo) throws ParseException;

    List<TsmKWarehouseMovementDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseMovementDto> findByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKWarehouseMovementDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKWarehouseMovementDto> findByExampleOrderByIdDesc(TsmKWarehouseMovementDto tsmKWarehouseMovementDto, Integer page, Integer size);

    Page<TsmKWarehouseMovementDto> findByExampleOrderByIdDesc(TsmKWarehouseMovementDto tsmKWarehouseMovementDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKWarehouseMovementDto> map(List<TsmKWarehouseMovementEntity> source);

    Page<TsmKWarehouseMovementDto> map(Page<TsmKWarehouseMovementEntity> source);

    List<TsmKWarehouseMovementEntity> mapReversed(List<TsmKWarehouseMovementDto> source);

    Page<TsmKWarehouseMovementEntity> mapReversed(Page<TsmKWarehouseMovementDto> source);

}