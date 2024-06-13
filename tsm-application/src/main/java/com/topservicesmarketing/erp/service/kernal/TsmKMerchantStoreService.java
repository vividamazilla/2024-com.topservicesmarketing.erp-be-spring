package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantStoreDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKMerchantStoreService {

      TsmKMerchantStoreDto save(TsmKMerchantStoreDto dto);

      TsmKMerchantStoreDto remove(Integer id);

      TsmKMerchantStoreDto remove(String reference);

      TsmKMerchantStoreDto remove(TsmKMerchantStoreDto dto);

      TsmKMerchantStoreDto find(Integer id);

      TsmKMerchantStoreDto find(String reference);

      List<TsmKMerchantStoreDto> save(List<TsmKMerchantStoreDto> dto);

      List<TsmKMerchantStoreDto> remove(List<TsmKMerchantStoreDto> dto);

      List<TsmKMerchantStoreDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKMerchantStoreDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKMerchantStoreDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKMerchantStoreDto> findByExampleOrderByIdDesc(TsmKMerchantStoreDto tsmKMerchantStoreDto, Integer page, Integer size);

      Page<TsmKMerchantStoreDto> findByExampleOrderByIdDesc(TsmKMerchantStoreDto tsmKMerchantStoreDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKMerchantStoreDto> map(List<TsmKStoreEntity> source);

      Page<TsmKMerchantStoreDto> map(Page<TsmKStoreEntity> source);

      List<TsmKStoreEntity> mapReversed(List<TsmKMerchantStoreDto> source);

      Page<TsmKStoreEntity> mapReversed(Page<TsmKMerchantStoreDto> source);

}