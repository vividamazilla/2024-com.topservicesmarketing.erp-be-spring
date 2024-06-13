package com.topservicesmarketing.erp.service.xtras;

import com.topservicesmarketing.erp.dto.xtras.TsmXExceptionDto;
import com.topservicesmarketing.erp.jpa.entity.xtras.TsmXExceptionEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public interface TsmXExceptionService {

    TsmXExceptionDto save(TsmXExceptionDto dto);

    TsmXExceptionDto remove(Integer id);

    TsmXExceptionDto remove(String reference);

    TsmXExceptionDto remove(TsmXExceptionDto dto);

    TsmXExceptionDto find(Integer id);

    TsmXExceptionDto find(String reference);

    List<TsmXExceptionDto> save(List<TsmXExceptionDto> dto);

    List<TsmXExceptionDto> remove(List<TsmXExceptionDto> dto);

    List<TsmXExceptionDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmXExceptionDto> findByReferenceInOrderByIdDesc(Set<String> set);

//    Page<TsmXExceptionDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmXExceptionDto> findByExampleOrderByIdDesc(TsmXExceptionDto tsmXExceptionDto, Integer page, Integer size);

    Page<TsmXExceptionDto> findByExampleOrderByIdDesc(TsmXExceptionDto tsmXExceptionDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmXExceptionDto> map(List<TsmXExceptionEntity> source);

    Page<TsmXExceptionDto> map(Page<TsmXExceptionEntity> source);

    List<TsmXExceptionEntity> mapReversed(List<TsmXExceptionDto> source);

    Page<TsmXExceptionEntity> mapReversed(Page<TsmXExceptionDto> source);
}
