package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseLocatorService {

    TsmKWarehouseLocatorDto save(TsmKWarehouseLocatorDto dto);

    TsmKWarehouseLocatorDto remove(Integer id);

    TsmKWarehouseLocatorDto remove(String reference);

    TsmKWarehouseLocatorDto remove(TsmKWarehouseLocatorDto dto);

    TsmKWarehouseLocatorDto find(Integer id);

    TsmKWarehouseLocatorDto find(String reference);

    List<TsmKWarehouseLocatorDto> save(List<TsmKWarehouseLocatorDto> dto);

    List<TsmKWarehouseLocatorDto> remove(List<TsmKWarehouseLocatorDto> dto);

    List<TsmKWarehouseLocatorDto> findAll();

    List<TsmKWarehouseLocatorDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseLocatorDto> findByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKWarehouseLocatorDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKWarehouseLocatorDto> findByWarehouseActivePurgedIsNullOrderByIdDesc(TsmKWarehouseDto warehouse, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseLocatorDto> findByExampleOrderByIdDesc(TsmKWarehouseLocatorDto tsmKWarehouseLocatorDto, Integer page, Integer size);

    Page<TsmKWarehouseLocatorDto> findByExampleOrderByIdDesc(TsmKWarehouseLocatorDto tsmKWarehouseLocatorDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKWarehouseLocatorDto> map(List<TsmKWarehouseLocatorEntity> source);

    Page<TsmKWarehouseLocatorDto> map(Page<TsmKWarehouseLocatorEntity> source);

    List<TsmKWarehouseLocatorEntity> mapReversed(List<TsmKWarehouseLocatorDto> source);

    Page<TsmKWarehouseLocatorEntity> mapReversed(Page<TsmKWarehouseLocatorDto> source);

}