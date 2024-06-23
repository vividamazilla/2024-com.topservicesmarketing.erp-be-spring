package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKClientDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseReceiptDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseReceiptEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseReceiptService {

    TsmKWarehouseReceiptDto save(TsmKWarehouseReceiptDto dto);

    TsmKWarehouseReceiptDto remove(Integer id);

    TsmKWarehouseReceiptDto remove(String reference);

    TsmKWarehouseReceiptDto remove(TsmKWarehouseReceiptDto dto);

    TsmKWarehouseReceiptDto find(Integer id);

    TsmKWarehouseReceiptDto find(String reference);

    List<TsmKWarehouseReceiptDto> save(List<TsmKWarehouseReceiptDto> dto);

    List<TsmKWarehouseReceiptDto> remove(List<TsmKWarehouseReceiptDto> dto);

    List<TsmKWarehouseReceiptDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseReceiptDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKWarehouseReceiptDto> findAllByDocumentNumberClient_NameReceiptDateBetween(TsmKWarehouseReceiptDto tsmKWarehouseReceiptDto, String dateFrom, String dateTo) throws ParseException;

    Page<TsmKWarehouseReceiptDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKWarehouseReceiptDto> findByClientActivePurgedIsNullOrderByIdDesc(TsmKClientDto client, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseReceiptDto> findByExampleOrderByIdDesc(TsmKWarehouseReceiptDto tsmKWarehouseReceiptDto, Integer page, Integer size);

    Page<TsmKWarehouseReceiptDto> findByExampleOrderByIdDesc(TsmKWarehouseReceiptDto tsmKWarehouseReceiptDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKWarehouseReceiptDto> map(List<TsmKWarehouseReceiptEntity> source);

    Page<TsmKWarehouseReceiptDto> map(Page<TsmKWarehouseReceiptEntity> source);

    List<TsmKWarehouseReceiptEntity> mapReversed(List<TsmKWarehouseReceiptDto> source);

    Page<TsmKWarehouseReceiptEntity> mapReversed(Page<TsmKWarehouseReceiptDto> source);

}