package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseService {

      TsmKWarehouseDto save(TsmKWarehouseDto dto);

      TsmKWarehouseDto remove(Integer id);

      TsmKWarehouseDto remove(String reference);

      TsmKWarehouseDto remove(TsmKWarehouseDto dto);

      TsmKWarehouseDto find(Integer id);

      TsmKWarehouseDto find(String reference);

      List<TsmKWarehouseDto> save(List<TsmKWarehouseDto> dto);

      List<TsmKWarehouseDto> remove(List<TsmKWarehouseDto> dto);

      List<TsmKWarehouseDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKWarehouseDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKWarehouseDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKWarehouseDto> findByExampleOrderByIdDesc(TsmKWarehouseDto tsmKWarehouseDto, Integer page, Integer size);

      Page<TsmKWarehouseDto> findByExampleOrderByIdDesc(TsmKWarehouseDto tsmKWarehouseDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKWarehouseDto> map(List<TsmKWarehouseEntity> source);

      Page<TsmKWarehouseDto> map(Page<TsmKWarehouseEntity> source);

      List<TsmKWarehouseEntity> mapReversed(List<TsmKWarehouseDto> source);

      Page<TsmKWarehouseEntity> mapReversed(Page<TsmKWarehouseDto> source);

}