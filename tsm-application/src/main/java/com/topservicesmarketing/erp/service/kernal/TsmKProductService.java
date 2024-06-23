package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKClientDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductTypeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKProductService {

    TsmKProductDto save(TsmKProductDto dto);

    TsmKProductDto remove(Integer id);

    TsmKProductDto remove(String reference);

    TsmKProductDto remove(TsmKProductDto dto);

    TsmKProductDto find(Integer id);

    TsmKProductDto find(String reference);

    List<TsmKProductDto> save(List<TsmKProductDto> dto);

    List<TsmKProductDto> remove(List<TsmKProductDto> dto);

    List<TsmKProductDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKProductDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKProductDto> findAllOrderByNameAsc();

    List<TsmKProductDto> findByReNameOrInformationOrderByNameAsc(String name, String information);


    Page<TsmKProductDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKProductDto> findByProductTypeActivePurgedIsNullOrderByIdDesc(TsmLProductTypeDto productType, Integer active, Integer page, Integer size);

    Page<TsmKProductDto> findByClientActivePurgedIsNullOrderByIdDesc(TsmKClientDto client, Integer active, Integer page, Integer size);

    Page<TsmKProductDto> findByClientAgentActivePurgedIsNullOrderByIdDesc(TsmKClientDto clientAgent, Integer active, Integer page, Integer size);

    Page<TsmKProductDto> findByExampleOrderByIdDesc(TsmKProductDto tsmKProductDto, Integer page, Integer size);

    Page<TsmKProductDto> findByExampleOrderByIdDesc(TsmKProductDto tsmKProductDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKProductDto> map(List<TsmKProductEntity> source);

    Page<TsmKProductDto> map(Page<TsmKProductEntity> source);

    List<TsmKProductEntity> mapReversed(List<TsmKProductDto> source);

    Page<TsmKProductEntity> mapReversed(Page<TsmKProductDto> source);

}