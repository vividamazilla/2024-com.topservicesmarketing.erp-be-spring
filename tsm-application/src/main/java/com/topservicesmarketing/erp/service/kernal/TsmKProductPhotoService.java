package com.topservicesmarketing.erp.service.kernal;


import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKProductPhotoDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductPhotoEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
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

//      Page<TsmKProductPhotoDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);
//
//      Page<TsmKProductPhotoDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);

      Page<TsmKProductPhotoDto> findByExampleOrderByIdDesc(TsmKProductPhotoDto tsmKProductPhotoDto, Integer page, Integer size);

      Page<TsmKProductPhotoDto> findByExampleOrderByIdDesc(TsmKProductPhotoDto tsmKProductPhotoDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKProductPhotoDto> map(List<TsmKProductPhotoEntity> source);

      Page<TsmKProductPhotoDto> map(Page<TsmKProductPhotoEntity> source);

      List<TsmKProductPhotoEntity> mapReversed(List<TsmKProductPhotoDto> source);

      Page<TsmKProductPhotoEntity> mapReversed(Page<TsmKProductPhotoDto> source);

}