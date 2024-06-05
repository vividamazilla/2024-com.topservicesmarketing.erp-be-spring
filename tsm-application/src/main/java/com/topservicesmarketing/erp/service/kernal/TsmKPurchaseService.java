package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKPurchaseDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKPurchaseEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKPurchaseService {

      TsmKPurchaseDto save(TsmKPurchaseDto dto);

      TsmKPurchaseDto remove(Integer id);

      TsmKPurchaseDto remove(String reference);

      TsmKPurchaseDto remove(TsmKPurchaseDto dto);

      TsmKPurchaseDto find(Integer id);

      TsmKPurchaseDto find(String reference);

      List<TsmKPurchaseDto> save(List<TsmKPurchaseDto> dto);

      List<TsmKPurchaseDto> remove(List<TsmKPurchaseDto> dto);

      List<TsmKPurchaseDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKPurchaseDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKPurchaseDto> findAllByPurgedIsNullOrderByIdDesc(Integer page, Integer size);

      Page<TsmKPurchaseDto> findByExampleOrderByIdDesc(TsmKPurchaseDto tsmKPurchaseDto, Integer page, Integer size);

      Page<TsmKPurchaseDto> findByExampleOrderByIdDesc(TsmKPurchaseDto tsmKPurchaseDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKPurchaseDto> map(List<TsmKPurchaseEntity> source);

      Page<TsmKPurchaseDto> map(Page<TsmKPurchaseEntity> source);

      List<TsmKPurchaseEntity> mapReversed(List<TsmKPurchaseDto> source);

      Page<TsmKPurchaseEntity> mapReversed(Page<TsmKPurchaseDto> source);

}