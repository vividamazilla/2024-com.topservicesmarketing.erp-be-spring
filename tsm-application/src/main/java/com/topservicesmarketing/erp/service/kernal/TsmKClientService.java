package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKClientDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKClientService {

      TsmKClientDto save(TsmKClientDto dto);

      TsmKClientDto remove(Integer id);

      TsmKClientDto remove(String reference);

      TsmKClientDto remove(TsmKClientDto dto);

      TsmKClientDto find(Integer id);

      TsmKClientDto find(String reference);

      List<TsmKClientDto> save(List<TsmKClientDto> dto);

      List<TsmKClientDto> remove(List<TsmKClientDto> dto);

      List<TsmKClientDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKClientDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKClientDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKClientDto> findBySalesFollowUpActivePurgedIsNullOrderByIdDesc(TsmKUserDto salesFollowUp, Integer active, Integer page, Integer size);

      Page<TsmKClientDto> findByExampleOrderByIdDesc(TsmKClientDto tsmKClientDto, Integer page, Integer size);

      Page<TsmKClientDto> findByExampleOrderByIdDesc(TsmKClientDto tsmKClientDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKClientDto> map(List<TsmKClientEntity> source);

      Page<TsmKClientDto> map(Page<TsmKClientEntity> source);

      List<TsmKClientEntity> mapReversed(List<TsmKClientDto> source);

      Page<TsmKClientEntity> mapReversed(Page<TsmKClientDto> source);

}