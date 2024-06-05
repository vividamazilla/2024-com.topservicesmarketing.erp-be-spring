package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKMerchantService {

      TsmKMerchantDto save(TsmKMerchantDto dto);

      TsmKMerchantDto remove(Integer id);

      TsmKMerchantDto remove(String reference);

      TsmKMerchantDto remove(TsmKMerchantDto dto);

      TsmKMerchantDto find(Integer id);

      TsmKMerchantDto find(String reference);

      List<TsmKMerchantDto> save(List<TsmKMerchantDto> dto);

      List<TsmKMerchantDto> remove(List<TsmKMerchantDto> dto);

      List<TsmKMerchantDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKMerchantDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKMerchantDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKMerchantDto> findByExampleOrderByIdDesc(TsmKMerchantDto tsmKMerchantDto, Integer page, Integer size);

      Page<TsmKMerchantDto> findByExampleOrderByIdDesc(TsmKMerchantDto tsmKMerchantDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKMerchantDto> map(List<TsmKMerchantEntity> source);

      Page<TsmKMerchantDto> map(Page<TsmKMerchantEntity> source);

      List<TsmKMerchantEntity> mapReversed(List<TsmKMerchantDto> source);

      Page<TsmKMerchantEntity> mapReversed(Page<TsmKMerchantDto> source);

}