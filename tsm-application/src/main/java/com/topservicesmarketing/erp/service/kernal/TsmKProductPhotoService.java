package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductPhotoDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductPhotoEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKProductPhotoService {

      TsmKProductPhotoDto save(TsmKProductPhotoDto dto);

      TsmKProductPhotoDto remove(Integer id);

      TsmKProductPhotoDto remove(String reference);

      TsmKProductPhotoDto remove(TsmKProductPhotoDto dto);

      TsmKProductPhotoDto find(Integer id);

      TsmKProductPhotoDto find(String reference);

      List<TsmKProductPhotoDto> save(List<TsmKProductPhotoDto> dto);

      List<TsmKProductPhotoDto> remove(List<TsmKProductPhotoDto> dto);

      List<TsmKProductPhotoDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKProductPhotoDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKProductPhotoDto> findAllByPurgedIsNullOrderByIdDesc(Integer page, Integer size);

      Page<TsmKProductPhotoDto> findByExampleOrderByIdDesc(TsmKProductPhotoDto tsmKProductPhotoDto, Integer page, Integer size);

      Page<TsmKProductPhotoDto> findByExampleOrderByIdDesc(TsmKProductPhotoDto tsmKProductPhotoDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKProductPhotoDto> map(List<TsmKProductPhotoEntity> source);

      Page<TsmKProductPhotoDto> map(Page<TsmKProductPhotoEntity> source);

      List<TsmKProductPhotoEntity> mapReversed(List<TsmKProductPhotoDto> source);

      Page<TsmKProductPhotoEntity> mapReversed(Page<TsmKProductPhotoDto> source);

}