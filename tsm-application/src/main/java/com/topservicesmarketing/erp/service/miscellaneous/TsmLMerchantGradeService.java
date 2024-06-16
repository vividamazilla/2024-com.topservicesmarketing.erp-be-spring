package com.topservicesmarketing.erp.service.miscellaneous;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLMerchantGradeDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLMerchantGradeEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmLMerchantGradeService {

    TsmLMerchantGradeDto save(TsmLMerchantGradeDto dto);

    TsmLMerchantGradeDto remove(Integer id);

    TsmLMerchantGradeDto remove(String reference);

    TsmLMerchantGradeDto remove(TsmLMerchantGradeDto dto);

    TsmLMerchantGradeDto find(Integer id);

    TsmLMerchantGradeDto find(String reference);

    List<TsmLMerchantGradeDto> save(List<TsmLMerchantGradeDto> dto);

    List<TsmLMerchantGradeDto> remove(List<TsmLMerchantGradeDto> dto);

    List<TsmLMerchantGradeDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLMerchantGradeDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLMerchantGradeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLMerchantGradeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmLMerchantGradeDto> findByExampleOrderByIdDesc(TsmLMerchantGradeDto tsmLMerchantGradeDto, Integer page, Integer size);

    Page<TsmLMerchantGradeDto> findByExampleOrderByIdDesc(TsmLMerchantGradeDto tsmLMerchantGradeDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmLMerchantGradeDto> map(List<TsmLMerchantGradeEntity> source);

    Page<TsmLMerchantGradeDto> map(Page<TsmLMerchantGradeEntity> source);

    List<TsmLMerchantGradeEntity> mapReversed(List<TsmLMerchantGradeDto> source);

    Page<TsmLMerchantGradeEntity> mapReversed(Page<TsmLMerchantGradeDto> source);

}