package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseStocktakeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStocktakeEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseStocktakeService {

    TsmKWarehouseStocktakeDto save(TsmKWarehouseStocktakeDto dto);

    TsmKWarehouseStocktakeDto remove(Integer id);

    TsmKWarehouseStocktakeDto remove(String reference);

    TsmKWarehouseStocktakeDto remove(TsmKWarehouseStocktakeDto dto);

    TsmKWarehouseStocktakeDto find(Integer id);

    TsmKWarehouseStocktakeDto find(String reference);

    List<TsmKWarehouseStocktakeDto> save(List<TsmKWarehouseStocktakeDto> dto);

    List<TsmKWarehouseStocktakeDto> remove(List<TsmKWarehouseStocktakeDto> dto);

    List<TsmKWarehouseStocktakeDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseStocktakeDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseStocktakeDto> findAll();

    List<TsmKWarehouseStocktakeDto> findAllByDocumentNumberWarehouse_NameStocktakeDateBetween(TsmKWarehouseStocktakeDto stocktakeDto, String dateFrom, String dateTo) throws ParseException;

    Page<TsmKWarehouseStocktakeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKWarehouseStocktakeDto> findByWarehouseActivePurgedIsNullOrderByIdDesc(TsmKWarehouseDto warehouse, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseStocktakeDto> findByExampleOrderByIdDesc(TsmKWarehouseStocktakeDto tsmKWarehouseStocktakeDto, Integer page, Integer size);

    Page<TsmKWarehouseStocktakeDto> findByExampleOrderByIdDesc(TsmKWarehouseStocktakeDto tsmKWarehouseStocktakeDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKWarehouseStocktakeDto> map(List<TsmKWarehouseStocktakeEntity> source);

    Page<TsmKWarehouseStocktakeDto> map(Page<TsmKWarehouseStocktakeEntity> source);

    List<TsmKWarehouseStocktakeEntity> mapReversed(List<TsmKWarehouseStocktakeDto> source);

    Page<TsmKWarehouseStocktakeEntity> mapReversed(Page<TsmKWarehouseStocktakeDto> source);

}