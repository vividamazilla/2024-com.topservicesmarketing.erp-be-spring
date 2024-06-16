package com.topservicesmarketing.erp.service.miscellaneous;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLRegionDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLRegionEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmLRegionService {

    TsmLRegionDto save(TsmLRegionDto dto);

    TsmLRegionDto remove(Integer id);

    TsmLRegionDto remove(String reference);

    TsmLRegionDto remove(TsmLRegionDto dto);

    TsmLRegionDto find(Integer id);

    TsmLRegionDto find(String reference);

    List<TsmLRegionDto> save(List<TsmLRegionDto> dto);

    List<TsmLRegionDto> remove(List<TsmLRegionDto> dto);

    List<TsmLRegionDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLRegionDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLRegionDto> findByActivePurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLRegionDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmLRegionDto> findByExampleOrderByIdDesc(TsmLRegionDto tsmLRegionDto, Integer page, Integer size);

    Page<TsmLRegionDto> findByExampleOrderByIdDesc(TsmLRegionDto tsmLRegionDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmLRegionDto> map(List<TsmLRegionEntity> source);

    Page<TsmLRegionDto> map(Page<TsmLRegionEntity> source);

    List<TsmLRegionEntity> mapReversed(List<TsmLRegionDto> source);

    Page<TsmLRegionEntity> mapReversed(Page<TsmLRegionDto> source);

}