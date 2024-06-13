package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreEnquiryEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKStoreEnquiryService {

      TsmKStoreEnquiryDto save(TsmKStoreEnquiryDto dto);

      TsmKStoreEnquiryDto remove(Integer id);

      TsmKStoreEnquiryDto remove(String reference);

      TsmKStoreEnquiryDto remove(TsmKStoreEnquiryDto dto);

      TsmKStoreEnquiryDto find(Integer id);

      TsmKStoreEnquiryDto find(String reference);

      List<TsmKStoreEnquiryDto> save(List<TsmKStoreEnquiryDto> dto);

      List<TsmKStoreEnquiryDto> remove(List<TsmKStoreEnquiryDto> dto);

      List<TsmKStoreEnquiryDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKStoreEnquiryDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKStoreEnquiryDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKStoreEnquiryDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer active, Integer page, Integer size);

      Page<TsmKStoreEnquiryDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size);

      Page<TsmKStoreEnquiryDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size);

      Page<TsmKStoreEnquiryDto> findByExampleOrderByIdDesc(TsmKStoreEnquiryDto tsmKStoreEnquiryDto, Integer page, Integer size);

      Page<TsmKStoreEnquiryDto> findByExampleOrderByIdDesc(TsmKStoreEnquiryDto tsmKStoreEnquiryDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKStoreEnquiryDto> map(List<TsmKStoreEnquiryEntity> source);

      Page<TsmKStoreEnquiryDto> map(Page<TsmKStoreEnquiryEntity> source);

      List<TsmKStoreEnquiryEntity> mapReversed(List<TsmKStoreEnquiryDto> source);

      Page<TsmKStoreEnquiryEntity> mapReversed(Page<TsmKStoreEnquiryDto> source);

}