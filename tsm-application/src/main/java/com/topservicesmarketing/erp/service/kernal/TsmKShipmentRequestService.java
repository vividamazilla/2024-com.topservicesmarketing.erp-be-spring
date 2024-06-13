package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:18.
 */
public interface TsmKShipmentRequestService {

      TsmKShipmentRequestDto save(TsmKShipmentRequestDto dto);

      TsmKShipmentRequestDto remove(Integer id);

      TsmKShipmentRequestDto remove(String reference);

      TsmKShipmentRequestDto remove(TsmKShipmentRequestDto dto);

      TsmKShipmentRequestDto find(Integer id);

      TsmKShipmentRequestDto find(String reference);

      List<TsmKShipmentRequestDto> save(List<TsmKShipmentRequestDto> dto);

      List<TsmKShipmentRequestDto> remove(List<TsmKShipmentRequestDto> dto);

      List<TsmKShipmentRequestDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKShipmentRequestDto> findByReferenceInOrderByIdDesc(Set<String> set);

//      Page<TsmKShipmentRequestDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentRequestDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentRequestDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentRequestDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentRequestDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentRequestDto> findByStoreZoneActivePurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentRequestDto> findByPaymentStatusActivePurgedIsNullOrderByIdDesc(TsmLPaymentStatusDto paymentStatus, Integer active, Integer page, Integer size);
//
//      Page<TsmKShipmentRequestDto> findByDeliverStatusActivePurgedIsNullOrderByIdDesc(TsmLDeliverStatusDto deliverStatus, Integer active, Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByExampleOrderByIdDesc(TsmKShipmentRequestDto tsmKShipmentRequestDto, Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByExampleOrderByIdDesc(TsmKShipmentRequestDto tsmKShipmentRequestDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKShipmentRequestDto> map(List<TsmKShipmentRequestEntity> source);

      Page<TsmKShipmentRequestDto> map(Page<TsmKShipmentRequestEntity> source);

      List<TsmKShipmentRequestEntity> mapReversed(List<TsmKShipmentRequestDto> source);

      Page<TsmKShipmentRequestEntity> mapReversed(Page<TsmKShipmentRequestDto> source);

}