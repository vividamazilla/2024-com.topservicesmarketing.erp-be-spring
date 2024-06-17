package com.topservicesmarketing.erp.service.miscellaneous;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductTypeDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductTypeEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmLProductTypeService {

    TsmLProductTypeDto save(TsmLProductTypeDto dto);

    TsmLProductTypeDto remove(Integer id);

    TsmLProductTypeDto remove(String reference);

    TsmLProductTypeDto remove(TsmLProductTypeDto dto);

    TsmLProductTypeDto find(Integer id);

    TsmLProductTypeDto find(String reference);

    List<TsmLProductTypeDto> save(List<TsmLProductTypeDto> dto);

    List<TsmLProductTypeDto> remove(List<TsmLProductTypeDto> dto);

    List<TsmLProductTypeDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLProductTypeDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLProductTypeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLProductTypeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmLProductTypeDto> findByExampleOrderByIdDesc(TsmLProductTypeDto tsmLProductTypeDto, Integer page, Integer size);

    Page<TsmLProductTypeDto> findByExampleOrderByIdDesc(TsmLProductTypeDto tsmLProductTypeDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmLProductTypeDto> map(List<TsmLProductTypeEntity> source);

    Page<TsmLProductTypeDto> map(Page<TsmLProductTypeEntity> source);

    List<TsmLProductTypeEntity> mapReversed(List<TsmLProductTypeDto> source);

    Page<TsmLProductTypeEntity> mapReversed(Page<TsmLProductTypeDto> source);

}