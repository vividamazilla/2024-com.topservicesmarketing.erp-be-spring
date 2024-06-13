package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDealDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantDealEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKMerchantDealService {

      TsmKMerchantDealDto save(TsmKMerchantDealDto dto);

      TsmKMerchantDealDto remove(Integer id);

      TsmKMerchantDealDto remove(String reference);

      TsmKMerchantDealDto remove(TsmKMerchantDealDto dto);

      TsmKMerchantDealDto find(Integer id);

      TsmKMerchantDealDto find(String reference);

      List<TsmKMerchantDealDto> save(List<TsmKMerchantDealDto> dto);

      List<TsmKMerchantDealDto> remove(List<TsmKMerchantDealDto> dto);

      List<TsmKMerchantDealDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKMerchantDealDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKMerchantDealDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKMerchantDealDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size);

      Page<TsmKMerchantDealDto> findByExampleOrderByIdDesc(TsmKMerchantDealDto tsmKMerchantDealDto, Integer page, Integer size);

      Page<TsmKMerchantDealDto> findByExampleOrderByIdDesc(TsmKMerchantDealDto tsmKMerchantDealDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKMerchantDealDto> map(List<TsmKMerchantDealEntity> source);

      Page<TsmKMerchantDealDto> map(Page<TsmKMerchantDealEntity> source);

      List<TsmKMerchantDealEntity> mapReversed(List<TsmKMerchantDealDto> source);

      Page<TsmKMerchantDealEntity> mapReversed(Page<TsmKMerchantDealDto> source);

}