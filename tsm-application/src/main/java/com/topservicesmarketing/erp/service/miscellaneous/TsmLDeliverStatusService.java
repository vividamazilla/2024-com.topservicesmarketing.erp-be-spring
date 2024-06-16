package com.topservicesmarketing.erp.service.miscellaneous;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLDeliverStatusDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLDeliverStatusEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmLDeliverStatusService {

    TsmLDeliverStatusDto save(TsmLDeliverStatusDto dto);

    TsmLDeliverStatusDto remove(Integer id);

    TsmLDeliverStatusDto remove(String reference);

    TsmLDeliverStatusDto remove(TsmLDeliverStatusDto dto);

    TsmLDeliverStatusDto find(Integer id);

    TsmLDeliverStatusDto find(String reference);

    List<TsmLDeliverStatusDto> save(List<TsmLDeliverStatusDto> dto);

    List<TsmLDeliverStatusDto> remove(List<TsmLDeliverStatusDto> dto);

    List<TsmLDeliverStatusDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLDeliverStatusDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLDeliverStatusDto> findByActivePurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLDeliverStatusDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmLDeliverStatusDto> findByExampleOrderByIdDesc(TsmLDeliverStatusDto tsmLDeliverStatusDto, Integer page, Integer size);

    Page<TsmLDeliverStatusDto> findByExampleOrderByIdDesc(TsmLDeliverStatusDto tsmLDeliverStatusDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmLDeliverStatusDto> map(List<TsmLDeliverStatusEntity> source);

    Page<TsmLDeliverStatusDto> map(Page<TsmLDeliverStatusEntity> source);

    List<TsmLDeliverStatusEntity> mapReversed(List<TsmLDeliverStatusDto> source);

    Page<TsmLDeliverStatusEntity> mapReversed(Page<TsmLDeliverStatusDto> source);

}