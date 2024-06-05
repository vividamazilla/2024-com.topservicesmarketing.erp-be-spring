package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantStoreEnquiryDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantStoreEnquiryEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKMerchantStoreEnquiryService {

      TsmKMerchantStoreEnquiryDto save(TsmKMerchantStoreEnquiryDto dto);

      TsmKMerchantStoreEnquiryDto remove(Integer id);

      TsmKMerchantStoreEnquiryDto remove(String reference);

      TsmKMerchantStoreEnquiryDto remove(TsmKMerchantStoreEnquiryDto dto);

      TsmKMerchantStoreEnquiryDto find(Integer id);

      TsmKMerchantStoreEnquiryDto find(String reference);

      List<TsmKMerchantStoreEnquiryDto> save(List<TsmKMerchantStoreEnquiryDto> dto);

      List<TsmKMerchantStoreEnquiryDto> remove(List<TsmKMerchantStoreEnquiryDto> dto);

      List<TsmKMerchantStoreEnquiryDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKMerchantStoreEnquiryDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKMerchantStoreEnquiryDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKMerchantStoreEnquiryDto> findByExampleOrderByIdDesc(TsmKMerchantStoreEnquiryDto tsmKMerchantStoreEnquiryDto, Integer page, Integer size);

      Page<TsmKMerchantStoreEnquiryDto> findByExampleOrderByIdDesc(TsmKMerchantStoreEnquiryDto tsmKMerchantStoreEnquiryDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKMerchantStoreEnquiryDto> map(List<TsmKMerchantStoreEnquiryEntity> source);

      Page<TsmKMerchantStoreEnquiryDto> map(Page<TsmKMerchantStoreEnquiryEntity> source);

      List<TsmKMerchantStoreEnquiryEntity> mapReversed(List<TsmKMerchantStoreEnquiryDto> source);

      Page<TsmKMerchantStoreEnquiryEntity> mapReversed(Page<TsmKMerchantStoreEnquiryDto> source);

}