package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseShipmentDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseShipmentLineDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseShipmentLineEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 19/06/2024 19:20:28.
 */
public interface TsmKWarehouseShipmentLineService {

    TsmKWarehouseShipmentLineDto save(TsmKWarehouseShipmentLineDto dto);

    TsmKWarehouseShipmentLineDto remove(Integer id);

    TsmKWarehouseShipmentLineDto remove(String reference);

    TsmKWarehouseShipmentLineDto remove(TsmKWarehouseShipmentLineDto dto);

    TsmKWarehouseShipmentLineDto find(Integer id);

    TsmKWarehouseShipmentLineDto find(String reference);

    List<TsmKWarehouseShipmentLineDto> save(List<TsmKWarehouseShipmentLineDto> dto);

    List<TsmKWarehouseShipmentLineDto> remove(List<TsmKWarehouseShipmentLineDto> dto);

    List<TsmKWarehouseShipmentLineDto> findAllByShipment(TsmKWarehouseShipmentDto shipmentDto);

    List<TsmKWarehouseShipmentLineDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKWarehouseShipmentLineDto> findByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKWarehouseShipmentLineDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

    Page<TsmKWarehouseShipmentLineDto> findByShipmentActivePurgedIsNullOrderByIdDesc(TsmKWarehouseShipmentDto shipment, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseShipmentLineDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseShipmentLineDto> findByLocatorActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locator, Integer active, Integer page, Integer size);

    Page<TsmKWarehouseShipmentLineDto> findByExampleOrderByIdDesc(TsmKWarehouseShipmentLineDto tsmKWarehouseShipmentLineDto, Integer page, Integer size);

    Page<TsmKWarehouseShipmentLineDto> findByExampleOrderByIdDesc(TsmKWarehouseShipmentLineDto tsmKWarehouseShipmentLineDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKWarehouseShipmentLineDto> map(List<TsmKWarehouseShipmentLineEntity> source);

    Page<TsmKWarehouseShipmentLineDto> map(Page<TsmKWarehouseShipmentLineEntity> source);

    List<TsmKWarehouseShipmentLineEntity> mapReversed(List<TsmKWarehouseShipmentLineDto> source);

    Page<TsmKWarehouseShipmentLineEntity> mapReversed(Page<TsmKWarehouseShipmentLineDto> source);

}