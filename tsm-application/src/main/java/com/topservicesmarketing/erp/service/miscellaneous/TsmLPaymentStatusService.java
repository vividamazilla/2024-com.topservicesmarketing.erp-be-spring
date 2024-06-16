package com.topservicesmarketing.erp.service.miscellaneous;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLPaymentStatusDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLPaymentStatusEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmLPaymentStatusService {

    TsmLPaymentStatusDto save(TsmLPaymentStatusDto dto);

    TsmLPaymentStatusDto remove(Integer id);

    TsmLPaymentStatusDto remove(String reference);

    TsmLPaymentStatusDto remove(TsmLPaymentStatusDto dto);

    TsmLPaymentStatusDto find(Integer id);

    TsmLPaymentStatusDto find(String reference);

    List<TsmLPaymentStatusDto> save(List<TsmLPaymentStatusDto> dto);

    List<TsmLPaymentStatusDto> remove(List<TsmLPaymentStatusDto> dto);

    List<TsmLPaymentStatusDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLPaymentStatusDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLPaymentStatusDto> findByActivePurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLPaymentStatusDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmLPaymentStatusDto> findByExampleOrderByIdDesc(TsmLPaymentStatusDto tsmLPaymentStatusDto, Integer page, Integer size);

    Page<TsmLPaymentStatusDto> findByExampleOrderByIdDesc(TsmLPaymentStatusDto tsmLPaymentStatusDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmLPaymentStatusDto> map(List<TsmLPaymentStatusEntity> source);

    Page<TsmLPaymentStatusDto> map(Page<TsmLPaymentStatusEntity> source);

    List<TsmLPaymentStatusEntity> mapReversed(List<TsmLPaymentStatusDto> source);

    Page<TsmLPaymentStatusEntity> mapReversed(Page<TsmLPaymentStatusDto> source);

}