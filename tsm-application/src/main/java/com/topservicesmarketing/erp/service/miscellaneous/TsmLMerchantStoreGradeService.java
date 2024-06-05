package com.topservicesmarketing.erp.service.miscellaneous;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLMerchantStoreGradeDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLMerchantStoreGradeEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmLMerchantStoreGradeService {

      TsmLMerchantStoreGradeDto save(TsmLMerchantStoreGradeDto dto);

      TsmLMerchantStoreGradeDto remove(Integer id);

      TsmLMerchantStoreGradeDto remove(String reference);

      TsmLMerchantStoreGradeDto remove(TsmLMerchantStoreGradeDto dto);

      TsmLMerchantStoreGradeDto find(Integer id);

      TsmLMerchantStoreGradeDto find(String reference);

      List<TsmLMerchantStoreGradeDto> save(List<TsmLMerchantStoreGradeDto> dto);

      List<TsmLMerchantStoreGradeDto> remove(List<TsmLMerchantStoreGradeDto> dto);

      List<TsmLMerchantStoreGradeDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmLMerchantStoreGradeDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmLMerchantStoreGradeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmLMerchantStoreGradeDto> findByExampleOrderByIdDesc(TsmLMerchantStoreGradeDto tsmLMerchantStoreGradeDto, Integer page, Integer size);

      Page<TsmLMerchantStoreGradeDto> findByExampleOrderByIdDesc(TsmLMerchantStoreGradeDto tsmLMerchantStoreGradeDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmLMerchantStoreGradeDto> map(List<TsmLMerchantStoreGradeEntity> source);

      Page<TsmLMerchantStoreGradeDto> map(Page<TsmLMerchantStoreGradeEntity> source);

      List<TsmLMerchantStoreGradeEntity> mapReversed(List<TsmLMerchantStoreGradeDto> source);

      Page<TsmLMerchantStoreGradeEntity> mapReversed(Page<TsmLMerchantStoreGradeDto> source);

}