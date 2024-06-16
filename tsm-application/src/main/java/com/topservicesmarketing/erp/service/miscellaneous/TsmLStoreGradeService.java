package com.topservicesmarketing.erp.service.miscellaneous;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLStoreGradeDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLStoreGradeEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmLStoreGradeService {

    TsmLStoreGradeDto save(TsmLStoreGradeDto dto);

    TsmLStoreGradeDto remove(Integer id);

    TsmLStoreGradeDto remove(String reference);

    TsmLStoreGradeDto remove(TsmLStoreGradeDto dto);

    TsmLStoreGradeDto find(Integer id);

    TsmLStoreGradeDto find(String reference);

    List<TsmLStoreGradeDto> save(List<TsmLStoreGradeDto> dto);

    List<TsmLStoreGradeDto> remove(List<TsmLStoreGradeDto> dto);

    List<TsmLStoreGradeDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLStoreGradeDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLStoreGradeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLStoreGradeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmLStoreGradeDto> findByExampleOrderByIdDesc(TsmLStoreGradeDto tsmLStoreGradeDto, Integer page, Integer size);

    Page<TsmLStoreGradeDto> findByExampleOrderByIdDesc(TsmLStoreGradeDto tsmLStoreGradeDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmLStoreGradeDto> map(List<TsmLStoreGradeEntity> source);

    Page<TsmLStoreGradeDto> map(Page<TsmLStoreGradeEntity> source);

    List<TsmLStoreGradeEntity> mapReversed(List<TsmLStoreGradeDto> source);

    Page<TsmLStoreGradeEntity> mapReversed(Page<TsmLStoreGradeDto> source);

}