package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseReceiptDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseReceiptLineDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseReceiptLineEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseReceiptLineService {

    TsmKWarehouseReceiptLineDto save(TsmKWarehouseReceiptLineDto dto);

    TsmKWarehouseReceiptLineDto remove(Integer id);

    TsmKWarehouseReceiptLineDto remove(String reference);

    TsmKWarehouseReceiptLineDto remove(TsmKWarehouseReceiptLineDto dto);

    TsmKWarehouseReceiptLineDto find(Integer id);

    TsmKWarehouseReceiptLineDto find(String reference);

    List<TsmKWarehouseReceiptLineDto> save(List<TsmKWarehouseReceiptLineDto> dto);

    List<TsmKWarehouseReceiptLineDto> remove(List<TsmKWarehouseReceiptLineDto> dto);

    List<TsmKWarehouseReceiptLineDto> findAllByReceipt(TsmKWarehouseReceiptDto receipt);

    List<TsmKWarehouseReceiptLineDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseReceiptLineDto> findByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKWarehouseReceiptLineDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKWarehouseReceiptLineDto> findByReceiptActivePurgedIsNullOrderByIdDesc(TsmKWarehouseReceiptDto receipt, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseReceiptLineDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseReceiptLineDto> findByLocatorActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locator, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseReceiptLineDto> findByExampleOrderByIdDesc(TsmKWarehouseReceiptLineDto tsmKWarehouseReceiptLineDto, Integer page, Integer size);

    Page<TsmKWarehouseReceiptLineDto> findByExampleOrderByIdDesc(TsmKWarehouseReceiptLineDto tsmKWarehouseReceiptLineDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKWarehouseReceiptLineDto> map(List<TsmKWarehouseReceiptLineEntity> source);

    Page<TsmKWarehouseReceiptLineDto> map(Page<TsmKWarehouseReceiptLineEntity> source);

    List<TsmKWarehouseReceiptLineEntity> mapReversed(List<TsmKWarehouseReceiptLineDto> source);

    Page<TsmKWarehouseReceiptLineEntity> mapReversed(Page<TsmKWarehouseReceiptLineDto> source);

}