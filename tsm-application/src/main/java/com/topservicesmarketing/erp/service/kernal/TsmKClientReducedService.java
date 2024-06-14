package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKClientDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKClientReducedDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientReducedEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

public interface TsmKClientReducedService {

    TsmKClientReducedDto save(TsmKClientReducedDto dto);

    TsmKClientReducedDto remove(Integer id);

    TsmKClientReducedDto remove(String reference);

    TsmKClientReducedDto remove(TsmKClientReducedDto dto);

    TsmKClientReducedDto find(Integer id);

    TsmKClientReducedDto find(String reference);

    List<TsmKClientReducedDto> save(List<TsmKClientReducedDto> dto);

    List<TsmKClientReducedDto> remove(List<TsmKClientReducedDto> dto);

    List<TsmKClientReducedDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKClientReducedDto> findByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKClientReducedDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKClientReducedDto> findBySalesFollowUpActivePurgedIsNullOrderByIdDesc(Integer salesFollowUp, Integer active, Integer page, Integer size);

    Page<TsmKClientReducedDto> findByExampleOrderByIdDesc(TsmKClientReducedDto TsmKClientReducedDto, Integer page, Integer size);

    Page<TsmKClientReducedDto> findByExampleOrderByIdDesc(TsmKClientReducedDto TsmKClientReducedDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKClientReducedDto> map(List<TsmKClientReducedEntity> source);

    Page<TsmKClientReducedDto> map(Page<TsmKClientReducedEntity> source);

    List<TsmKClientReducedEntity> mapReversed(List<TsmKClientReducedDto> source);

    Page<TsmKClientReducedEntity> mapReversed(Page<TsmKClientReducedDto> source);
    
}
