package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKStoreDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLRegionDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLStoreGradeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKStoreService {

      TsmKStoreDto save(TsmKStoreDto dto);

      TsmKStoreDto remove(Integer id);

      TsmKStoreDto remove(String reference);

      TsmKStoreDto remove(TsmKStoreDto dto);

      TsmKStoreDto find(Integer id);

      TsmKStoreDto find(String reference);

      List<TsmKStoreDto> save(List<TsmKStoreDto> dto);

      List<TsmKStoreDto> remove(List<TsmKStoreDto> dto);

      List<TsmKStoreDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKStoreDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKStoreDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKStoreDto> findByRegionActivePurgedIsNullOrderByIdDesc(TsmLRegionDto region, Integer active, Integer page, Integer size);

      Page<TsmKStoreDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size);

      Page<TsmKStoreDto> findBySalesFollowUpActivePurgedIsNullOrderByIdDesc(TsmKUserDto salesFollowUp, Integer active, Integer page, Integer size);

      Page<TsmKStoreDto> findByStoreGradeActivePurgedIsNullOrderByIdDesc(TsmLStoreGradeDto storeGrade, Integer active, Integer page, Integer size);

      Page<TsmKStoreDto> findByExampleOrderByIdDesc(TsmKStoreDto tsmKStoreDto, Integer page, Integer size);

      Page<TsmKStoreDto> findByExampleOrderByIdDesc(TsmKStoreDto tsmKStoreDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKStoreDto> map(List<TsmKStoreEntity> source);

      Page<TsmKStoreDto> map(Page<TsmKStoreEntity> source);

      List<TsmKStoreEntity> mapReversed(List<TsmKStoreDto> source);

      Page<TsmKStoreEntity> mapReversed(Page<TsmKStoreDto> source);

}