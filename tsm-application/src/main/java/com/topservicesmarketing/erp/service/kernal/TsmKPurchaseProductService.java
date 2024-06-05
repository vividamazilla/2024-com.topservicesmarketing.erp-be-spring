package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKPurchaseProductDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKPurchaseProductEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKPurchaseProductService {

      TsmKPurchaseProductDto save(TsmKPurchaseProductDto dto);

      TsmKPurchaseProductDto remove(Integer id);

      TsmKPurchaseProductDto remove(String reference);

      TsmKPurchaseProductDto remove(TsmKPurchaseProductDto dto);

      TsmKPurchaseProductDto find(Integer id);

      TsmKPurchaseProductDto find(String reference);

      List<TsmKPurchaseProductDto> save(List<TsmKPurchaseProductDto> dto);

      List<TsmKPurchaseProductDto> remove(List<TsmKPurchaseProductDto> dto);

      List<TsmKPurchaseProductDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKPurchaseProductDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKPurchaseProductDto> findAllByPurgedIsNullOrderByIdDesc(Integer page, Integer size);

      Page<TsmKPurchaseProductDto> findByExampleOrderByIdDesc(TsmKPurchaseProductDto tsmKPurchaseProductDto, Integer page, Integer size);

      Page<TsmKPurchaseProductDto> findByExampleOrderByIdDesc(TsmKPurchaseProductDto tsmKPurchaseProductDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKPurchaseProductDto> map(List<TsmKPurchaseProductEntity> source);

      Page<TsmKPurchaseProductDto> map(Page<TsmKPurchaseProductEntity> source);

      List<TsmKPurchaseProductEntity> mapReversed(List<TsmKPurchaseProductDto> source);

      Page<TsmKPurchaseProductEntity> mapReversed(Page<TsmKPurchaseProductDto> source);

}