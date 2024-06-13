package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKDealAttachmentDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDealDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKDealAttachmentEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKDealAttachmentService {

      TsmKDealAttachmentDto save(TsmKDealAttachmentDto dto);

      TsmKDealAttachmentDto remove(Integer id);

      TsmKDealAttachmentDto remove(String reference);

      TsmKDealAttachmentDto remove(TsmKDealAttachmentDto dto);

      TsmKDealAttachmentDto find(Integer id);

      TsmKDealAttachmentDto find(String reference);

      List<TsmKDealAttachmentDto> save(List<TsmKDealAttachmentDto> dto);

      List<TsmKDealAttachmentDto> remove(List<TsmKDealAttachmentDto> dto);

      List<TsmKDealAttachmentDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKDealAttachmentDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKDealAttachmentDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKDealAttachmentDto> findByDealActivePurgedIsNullOrderByIdDesc(TsmKMerchantDealDto deal, Integer active, Integer page, Integer size);

      Page<TsmKDealAttachmentDto> findByExampleOrderByIdDesc(TsmKDealAttachmentDto tsmKDealAttachmentDto, Integer page, Integer size);

      Page<TsmKDealAttachmentDto> findByExampleOrderByIdDesc(TsmKDealAttachmentDto tsmKDealAttachmentDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKDealAttachmentDto> map(List<TsmKDealAttachmentEntity> source);

      Page<TsmKDealAttachmentDto> map(Page<TsmKDealAttachmentEntity> source);

      List<TsmKDealAttachmentEntity> mapReversed(List<TsmKDealAttachmentDto> source);

      Page<TsmKDealAttachmentEntity> mapReversed(Page<TsmKDealAttachmentDto> source);

}