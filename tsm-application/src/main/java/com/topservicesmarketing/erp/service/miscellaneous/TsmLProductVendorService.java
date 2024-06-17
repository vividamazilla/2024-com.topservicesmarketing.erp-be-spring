package com.topservicesmarketing.erp.service.miscellaneous;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductVendorDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductVendorEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmLProductVendorService {

    TsmLProductVendorDto save(TsmLProductVendorDto dto);

    TsmLProductVendorDto remove(Integer id);

    TsmLProductVendorDto remove(String reference);

    TsmLProductVendorDto remove(TsmLProductVendorDto dto);

    TsmLProductVendorDto find(Integer id);

    TsmLProductVendorDto find(String reference);

    List<TsmLProductVendorDto> save(List<TsmLProductVendorDto> dto);

    List<TsmLProductVendorDto> remove(List<TsmLProductVendorDto> dto);

    List<TsmLProductVendorDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLProductVendorDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLProductVendorDto> findByActivePurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLProductVendorDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmLProductVendorDto> findByExampleOrderByIdDesc(TsmLProductVendorDto tsmLProductVendorDto, Integer page, Integer size);

    Page<TsmLProductVendorDto> findByExampleOrderByIdDesc(TsmLProductVendorDto tsmLProductVendorDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmLProductVendorDto> map(List<TsmLProductVendorEntity> source);

    Page<TsmLProductVendorDto> map(Page<TsmLProductVendorEntity> source);

    List<TsmLProductVendorEntity> mapReversed(List<TsmLProductVendorDto> source);

    Page<TsmLProductVendorEntity> mapReversed(Page<TsmLProductVendorDto> source);

}