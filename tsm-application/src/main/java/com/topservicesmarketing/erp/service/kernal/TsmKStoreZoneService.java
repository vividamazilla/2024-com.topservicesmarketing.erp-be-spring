package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreZoneEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKStoreZoneService {

      TsmKStoreZoneDto save(TsmKStoreZoneDto dto);

      TsmKStoreZoneDto remove(Integer id);

      TsmKStoreZoneDto remove(String reference);

      TsmKStoreZoneDto remove(TsmKStoreZoneDto dto);

      TsmKStoreZoneDto find(Integer id);

      TsmKStoreZoneDto find(String reference);

      List<TsmKStoreZoneDto> save(List<TsmKStoreZoneDto> dto);

      List<TsmKStoreZoneDto> remove(List<TsmKStoreZoneDto> dto);

      List<TsmKStoreZoneDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKStoreZoneDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKStoreZoneDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKStoreZoneDto> findByMerchantDealActivePurgedIsNullOrderByIdDesc(TsmKMerchantDealDto merchantDeal, Integer active, Integer page, Integer size);

      Page<TsmKStoreZoneDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size);

      Page<TsmKStoreZoneDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size);

      Page<TsmKStoreZoneDto> findByExampleOrderByIdDesc(TsmKStoreZoneDto tsmKStoreZoneDto, Integer page, Integer size);

      Page<TsmKStoreZoneDto> findByExampleOrderByIdDesc(TsmKStoreZoneDto tsmKStoreZoneDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKStoreZoneDto> map(List<TsmKStoreZoneEntity> source);

      Page<TsmKStoreZoneDto> map(Page<TsmKStoreZoneEntity> source);

      List<TsmKStoreZoneEntity> mapReversed(List<TsmKStoreZoneDto> source);

      Page<TsmKStoreZoneEntity> mapReversed(Page<TsmKStoreZoneDto> source);

}