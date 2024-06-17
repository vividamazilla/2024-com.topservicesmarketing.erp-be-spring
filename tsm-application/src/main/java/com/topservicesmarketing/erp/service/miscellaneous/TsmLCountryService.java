package com.topservicesmarketing.erp.service.miscellaneous;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLCountryDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLCountryEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmLCountryService {

    TsmLCountryDto save(TsmLCountryDto dto);

    TsmLCountryDto remove(Integer id);

    TsmLCountryDto remove(String reference);

    TsmLCountryDto remove(TsmLCountryDto dto);

    TsmLCountryDto find(Integer id);

    TsmLCountryDto find(String reference);

    List<TsmLCountryDto> save(List<TsmLCountryDto> dto);

    List<TsmLCountryDto> remove(List<TsmLCountryDto> dto);

    List<TsmLCountryDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLCountryDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLCountryDto> findByActivePurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLCountryDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmLCountryDto> findByExampleOrderByIdDesc(TsmLCountryDto tsmLCountryDto, Integer page, Integer size);

    Page<TsmLCountryDto> findByExampleOrderByIdDesc(TsmLCountryDto tsmLCountryDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmLCountryDto> map(List<TsmLCountryEntity> source);

    Page<TsmLCountryDto> map(Page<TsmLCountryEntity> source);

    List<TsmLCountryEntity> mapReversed(List<TsmLCountryDto> source);

    Page<TsmLCountryEntity> mapReversed(Page<TsmLCountryDto> source);

}