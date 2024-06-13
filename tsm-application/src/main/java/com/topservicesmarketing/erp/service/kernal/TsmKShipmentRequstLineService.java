package com.topservicesmarketing.erp.service.kernal;


import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKShipmentRequstLineEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKShipmentRequstLineService {

      TsmKShipmentRequstLineDto save(TsmKShipmentRequstLineDto dto);

      TsmKShipmentRequstLineDto remove(Integer id);

      TsmKShipmentRequstLineDto remove(String reference);

      TsmKShipmentRequstLineDto remove(TsmKShipmentRequstLineDto dto);

      TsmKShipmentRequstLineDto find(Integer id);

      TsmKShipmentRequstLineDto find(String reference);

      List<TsmKShipmentRequstLineDto> save(List<TsmKShipmentRequstLineDto> dto);

      List<TsmKShipmentRequstLineDto> remove(List<TsmKShipmentRequstLineDto> dto);

      List<TsmKShipmentRequstLineDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKShipmentRequstLineDto> findByReferenceInOrderByIdDesc(Set<String> set);

//      Page<TsmKShipmentRequstLineDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentRequstLineDto> findByShipmentRequestActivePurgedIsNullOrderByIdDesc(TsmKShipmentRequestDto shipmentRequest, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentRequstLineDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentRequstLineDto> findByProductTypeActivePurgedIsNullOrderByIdDesc(TsmLProductTypeDto productType, Integer active, Integer page, Integer size);

      Page<TsmKShipmentRequstLineDto> findByExampleOrderByIdDesc(TsmKShipmentRequstLineDto tsmKShipmentRequstLineDto, Integer page, Integer size);

      Page<TsmKShipmentRequstLineDto> findByExampleOrderByIdDesc(TsmKShipmentRequstLineDto tsmKShipmentRequstLineDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKShipmentRequstLineDto> map(List<TsmKShipmentRequstLineEntity> source);

      Page<TsmKShipmentRequstLineDto> map(Page<TsmKShipmentRequstLineEntity> source);

      List<TsmKShipmentRequstLineEntity> mapReversed(List<TsmKShipmentRequstLineDto> source);

      Page<TsmKShipmentRequstLineEntity> mapReversed(Page<TsmKShipmentRequstLineDto> source);

}