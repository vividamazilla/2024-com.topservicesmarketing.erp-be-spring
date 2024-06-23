package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseStocktakeDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseStocktakeLineDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStocktakeLineEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseStocktakeLineService {

    TsmKWarehouseStocktakeLineDto save(TsmKWarehouseStocktakeLineDto dto);

    TsmKWarehouseStocktakeLineDto remove(Integer id);

    TsmKWarehouseStocktakeLineDto remove(String reference);

    TsmKWarehouseStocktakeLineDto remove(TsmKWarehouseStocktakeLineDto dto);

    TsmKWarehouseStocktakeLineDto find(Integer id);

    TsmKWarehouseStocktakeLineDto find(String reference);

    List<TsmKWarehouseStocktakeLineDto> save(List<TsmKWarehouseStocktakeLineDto> dto);

    List<TsmKWarehouseStocktakeLineDto> remove(List<TsmKWarehouseStocktakeLineDto> dto);

    List<TsmKWarehouseStocktakeLineDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseStocktakeLineDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseStocktakeLineDto> findByStocktakeOrderByIdDesc(TsmKWarehouseStocktakeDto stocktakeDto);

    Page<TsmKWarehouseStocktakeLineDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKWarehouseStocktakeLineDto> findByStocktakeActivePurgedIsNullOrderByIdDesc(TsmKWarehouseStocktakeDto stocktake, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseStocktakeLineDto> findByLocatorActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locator, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseStocktakeLineDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseStocktakeLineDto> findByExampleOrderByIdDesc(TsmKWarehouseStocktakeLineDto tsmKWarehouseStocktakeLineDto, Integer page, Integer size);

    Page<TsmKWarehouseStocktakeLineDto> findByExampleOrderByIdDesc(TsmKWarehouseStocktakeLineDto tsmKWarehouseStocktakeLineDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKWarehouseStocktakeLineDto> map(List<TsmKWarehouseStocktakeLineEntity> source);

    Page<TsmKWarehouseStocktakeLineDto> map(Page<TsmKWarehouseStocktakeLineEntity> source);

    List<TsmKWarehouseStocktakeLineEntity> mapReversed(List<TsmKWarehouseStocktakeLineDto> source);

    Page<TsmKWarehouseStocktakeLineEntity> mapReversed(Page<TsmKWarehouseStocktakeLineDto> source);

}