package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKCartDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCartEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKCartService {

      TsmKCartDto save(TsmKCartDto dto);

      TsmKCartDto remove(Integer id);

      TsmKCartDto remove(String reference);

      TsmKCartDto remove(TsmKCartDto dto);

      TsmKCartDto find(Integer id);

      TsmKCartDto find(String reference);

      List<TsmKCartDto> save(List<TsmKCartDto> dto);

      List<TsmKCartDto> remove(List<TsmKCartDto> dto);

      List<TsmKCartDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKCartDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKCartDto> findAllByPurgedIsNullOrderByIdDesc(Integer page, Integer size);

      Page<TsmKCartDto> findByExampleOrderByIdDesc(TsmKCartDto tsmKCartDto, Integer page, Integer size);

      Page<TsmKCartDto> findByExampleOrderByIdDesc(TsmKCartDto tsmKCartDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKCartDto> map(List<TsmKCartEntity> source);

      Page<TsmKCartDto> map(Page<TsmKCartEntity> source);

      List<TsmKCartEntity> mapReversed(List<TsmKCartDto> source);

      Page<TsmKCartEntity> mapReversed(Page<TsmKCartDto> source);

}