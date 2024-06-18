package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKStoreZoneDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKStoreZonePhotoDto;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreZonePhotoEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKStoreZonePhotoService {

    TsmKStoreZonePhotoDto save(TsmKStoreZonePhotoDto dto);

    TsmKStoreZonePhotoDto remove(Integer id);

    TsmKStoreZonePhotoDto remove(String reference);

    TsmKStoreZonePhotoDto remove(TsmKStoreZonePhotoDto dto);

    TsmKStoreZonePhotoDto find(Integer id);

    TsmKStoreZonePhotoDto find(String reference);

    List<TsmKStoreZonePhotoDto> save(List<TsmKStoreZonePhotoDto> dto);

    List<TsmKStoreZonePhotoDto> remove(List<TsmKStoreZonePhotoDto> dto);

    List<TsmKStoreZonePhotoDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStoreZonePhotoDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKStoreZonePhotoDto> findAllByStoreZoneEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone);

    Page<TsmKStoreZonePhotoDto> findByPurgedIsNullOrderByIdDesc(Integer page, Integer size);

    Page<TsmKStoreZonePhotoDto> findByStoreZonePurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone, Integer page, Integer size);

    Page<TsmKStoreZonePhotoDto> findByExampleOrderByIdDesc(TsmKStoreZonePhotoDto tsmKStoreZonePhotoDto, Integer page, Integer size);

    Page<TsmKStoreZonePhotoDto> findByExampleOrderByIdDesc(TsmKStoreZonePhotoDto tsmKStoreZonePhotoDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKStoreZonePhotoDto> map(List<TsmKStoreZonePhotoEntity> source);

    Page<TsmKStoreZonePhotoDto> map(Page<TsmKStoreZonePhotoEntity> source);

    List<TsmKStoreZonePhotoEntity> mapReversed(List<TsmKStoreZonePhotoDto> source);

    Page<TsmKStoreZonePhotoEntity> mapReversed(Page<TsmKStoreZonePhotoDto> source);

}