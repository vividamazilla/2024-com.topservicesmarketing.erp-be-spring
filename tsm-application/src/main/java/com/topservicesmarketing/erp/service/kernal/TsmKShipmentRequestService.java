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

      Page<TsmKShipmentRequestDto> findByPurgedIsNullOrderByIdDesc(Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByUserPurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByCampaignPurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByMerchantPurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByStorePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByStoreZonePurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone, Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByPaymentStatusPurgedIsNullOrderByIdDesc(TsmLPaymentStatusDto paymentStatus, Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByDeliverStatusPurgedIsNullOrderByIdDesc(TsmLDeliverStatusDto deliverStatus, Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByExampleOrderByIdDesc(TsmKShipmentRequestDto tsmKShipmentRequestDto, Integer page, Integer size);

      Page<TsmKShipmentRequestDto> findByExampleOrderByIdDesc(TsmKShipmentRequestDto tsmKShipmentRequestDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKShipmentRequestDto> map(List<TsmKShipmentRequestEntity> source);

      Page<TsmKShipmentRequestDto> map(Page<TsmKShipmentRequestEntity> source);

      List<TsmKShipmentRequestEntity> mapReversed(List<TsmKShipmentRequestDto> source);

      Page<TsmKShipmentRequestEntity> mapReversed(Page<TsmKShipmentRequestDto> source);

}