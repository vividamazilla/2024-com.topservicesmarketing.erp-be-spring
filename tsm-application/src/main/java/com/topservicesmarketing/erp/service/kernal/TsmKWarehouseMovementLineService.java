package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseMovementDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseMovementLineDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseMovementLineEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseMovementLineService {

    TsmKWarehouseMovementLineDto save(TsmKWarehouseMovementLineDto dto);

    TsmKWarehouseMovementLineDto remove(Integer id);

    TsmKWarehouseMovementLineDto remove(String reference);

    TsmKWarehouseMovementLineDto remove(TsmKWarehouseMovementLineDto dto);

    TsmKWarehouseMovementLineDto find(Integer id);

    TsmKWarehouseMovementLineDto find(String reference);

    List<TsmKWarehouseMovementLineDto> save(List<TsmKWarehouseMovementLineDto> dto);

    List<TsmKWarehouseMovementLineDto> remove(List<TsmKWarehouseMovementLineDto> dto);

    List<TsmKWarehouseMovementLineDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseMovementLineDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseMovementLineDto> findAllByMovementOrderByIdDesc(TsmKWarehouseMovementDto movementDto);

    Page<TsmKWarehouseMovementLineDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKWarehouseMovementLineDto> findByMovementActivePurgedIsNullOrderByIdDesc(TsmKWarehouseMovementDto movement, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseMovementLineDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseMovementLineDto> findByLocatorActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locator, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseMovementLineDto> findByLocatorToActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locatorTo, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseMovementLineDto> findByExampleOrderByIdDesc(TsmKWarehouseMovementLineDto tsmKWarehouseMovementLineDto, Integer page, Integer size);

    Page<TsmKWarehouseMovementLineDto> findByExampleOrderByIdDesc(TsmKWarehouseMovementLineDto tsmKWarehouseMovementLineDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKWarehouseMovementLineDto> map(List<TsmKWarehouseMovementLineEntity> source);

    Page<TsmKWarehouseMovementLineDto> map(Page<TsmKWarehouseMovementLineEntity> source);

    List<TsmKWarehouseMovementLineEntity> mapReversed(List<TsmKWarehouseMovementLineDto> source);

    Page<TsmKWarehouseMovementLineEntity> mapReversed(Page<TsmKWarehouseMovementLineDto> source);

}