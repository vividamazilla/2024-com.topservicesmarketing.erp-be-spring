package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseStockDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStockEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseStockService {

    TsmKWarehouseStockDto save(TsmKWarehouseStockDto dto);

    TsmKWarehouseStockDto remove(Integer id);

    TsmKWarehouseStockDto remove(String reference);

    TsmKWarehouseStockDto remove(TsmKWarehouseStockDto dto);

    TsmKWarehouseStockDto find(Integer id);

    TsmKWarehouseStockDto find(String reference);

    List<TsmKWarehouseStockDto> save(List<TsmKWarehouseStockDto> dto);

    List<TsmKWarehouseStockDto> remove(List<TsmKWarehouseStockDto> dto);

    List<TsmKWarehouseStockDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseStockDto> findByReferenceInOrderByIdDesc(Set<String> set);

    Long countByActivePurgedIsNull(Integer active);

    List<TsmKWarehouseStockDto> findByActivePurgedIsNullOrderByIdAsc(Integer active);

    List<TsmKWarehouseStockDto> findByActivePurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmKWarehouseStockDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKWarehouseStockDto> findByLocatorActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locator, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseStockDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseStockDto> findByExampleOrderByIdDesc(TsmKWarehouseStockDto tsmKWarehouseStockDto, Integer page, Integer size);

    Page<TsmKWarehouseStockDto> findByExampleOrderByIdDesc(TsmKWarehouseStockDto tsmKWarehouseStockDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKWarehouseStockDto> map(List<TsmKWarehouseStockEntity> source);

    Page<TsmKWarehouseStockDto> map(Page<TsmKWarehouseStockEntity> source);

    List<TsmKWarehouseStockEntity> mapReversed(List<TsmKWarehouseStockDto> source);

    Page<TsmKWarehouseStockEntity> mapReversed(Page<TsmKWarehouseStockDto> source);

}