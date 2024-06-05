package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDealAttachmentDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantDealAttachmentEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKMerchantDealAttachmentService {

      TsmKMerchantDealAttachmentDto save(TsmKMerchantDealAttachmentDto dto);

      TsmKMerchantDealAttachmentDto remove(Integer id);

      TsmKMerchantDealAttachmentDto remove(String reference);

      TsmKMerchantDealAttachmentDto remove(TsmKMerchantDealAttachmentDto dto);

      TsmKMerchantDealAttachmentDto find(Integer id);

      TsmKMerchantDealAttachmentDto find(String reference);

      List<TsmKMerchantDealAttachmentDto> save(List<TsmKMerchantDealAttachmentDto> dto);

      List<TsmKMerchantDealAttachmentDto> remove(List<TsmKMerchantDealAttachmentDto> dto);

      List<TsmKMerchantDealAttachmentDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKMerchantDealAttachmentDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKMerchantDealAttachmentDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKMerchantDealAttachmentDto> findByExampleOrderByIdDesc(TsmKMerchantDealAttachmentDto tsmKMerchantDealAttachmentDto, Integer page, Integer size);

      Page<TsmKMerchantDealAttachmentDto> findByExampleOrderByIdDesc(TsmKMerchantDealAttachmentDto tsmKMerchantDealAttachmentDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKMerchantDealAttachmentDto> map(List<TsmKMerchantDealAttachmentEntity> source);

      Page<TsmKMerchantDealAttachmentDto> map(Page<TsmKMerchantDealAttachmentEntity> source);

      List<TsmKMerchantDealAttachmentEntity> mapReversed(List<TsmKMerchantDealAttachmentDto> source);

      Page<TsmKMerchantDealAttachmentEntity> mapReversed(Page<TsmKMerchantDealAttachmentDto> source);

}