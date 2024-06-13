package com.topservicesmarketing.erp.service.miscellaneous;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLL10nDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLL10nEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmLL10nService {

      TsmLL10nDto save(TsmLL10nDto dto);

      TsmLL10nDto remove(Integer id);

      TsmLL10nDto remove(String reference);

      TsmLL10nDto remove(TsmLL10nDto dto);

      TsmLL10nDto find(Integer id);

      TsmLL10nDto find(String reference);

      List<TsmLL10nDto> save(List<TsmLL10nDto> dto);

      List<TsmLL10nDto> remove(List<TsmLL10nDto> dto);

      List<TsmLL10nDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmLL10nDto> findByReferenceInOrderByIdDesc(Set<String> set);

//      Page<TsmLL10nDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmLL10nDto> findByExampleOrderByIdDesc(TsmLL10nDto tsmLL10nDto, Integer page, Integer size);

      Page<TsmLL10nDto> findByExampleOrderByIdDesc(TsmLL10nDto tsmLL10nDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmLL10nDto> map(List<TsmLL10nEntity> source);

      Page<TsmLL10nDto> map(Page<TsmLL10nEntity> source);

      List<TsmLL10nEntity> mapReversed(List<TsmLL10nDto> source);

      Page<TsmLL10nEntity> mapReversed(Page<TsmLL10nDto> source);

}