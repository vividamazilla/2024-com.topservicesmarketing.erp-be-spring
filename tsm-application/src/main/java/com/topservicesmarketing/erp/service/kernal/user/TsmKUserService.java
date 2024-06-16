package com.topservicesmarketing.erp.service.kernal.user;

import com.topservicesmarketing.erp.dto.kernal.TsmKClientDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKUserReducedDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKUserEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKUserService {

    TsmKUserDto save(TsmKUserDto dto);

    TsmKUserDto remove(Integer id);

    TsmKUserDto remove(String reference);

    TsmKUserDto remove(TsmKUserDto dto);

    TsmKUserDto find(Integer id);

    TsmKUserDto find(String reference);

    TsmKUserDto findByIdentifier(String reference);

//      TsmKUserReducedDto find(Integer id);
//
//      TsmKUserReducedDto find(String reference);

    List<TsmKUserDto> save(List<TsmKUserDto> dto);

    List<TsmKUserDto> remove(List<TsmKUserDto> dto);

    List<TsmKUserDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKUserDto> findByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKUserDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKUserDto> findByClientActivePurgedIsNullOrderByIdDesc(TsmKClientDto client, Integer active, Integer page, Integer size);

    Page<TsmKUserDto> findByExampleOrderByIdDesc(TsmKUserDto tsmKUserDto, Integer page, Integer size);

    Page<TsmKUserDto> findByExampleOrderByIdDesc(TsmKUserDto tsmKUserDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

//      List<TsmKUserReducedDto> findByIdInOrderByIdDesc(Set<Integer> set);
//
//      List<TsmKUserReducedDto> findByReferenceInOrderByIdDesc(Set<String> set);
//
//      Page<TsmKUserReducedDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);
//
//      Page<TsmKUserReducedDto> findByClientActivePurgedIsNullOrderByIdDesc(TsmKClientDto client, Integer active, Integer page, Integer size);
//
//      Page<TsmKUserReducedDto> findByExampleOrderByIdDesc(TsmKUserDto tsmKUserDto, Integer page, Integer size);
//
//      Page<TsmKUserReducedDto> findByExampleOrderByIdDesc(TsmKUserDto tsmKUserDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKUserDto> map(List<TsmKUserEntity> source);

    Page<TsmKUserDto> map(Page<TsmKUserEntity> source);

    List<TsmKUserEntity> mapReversed(List<TsmKUserDto> source);

    Page<TsmKUserEntity> mapReversed(Page<TsmKUserDto> source);

    TsmKUserReducedDto reduce(TsmKUserDto tsmKUserDto);

    List<TsmKUserReducedDto> reduce(List<TsmKUserDto> source);

    Page<TsmKUserReducedDto> reduce(Page<TsmKUserDto> source);



}