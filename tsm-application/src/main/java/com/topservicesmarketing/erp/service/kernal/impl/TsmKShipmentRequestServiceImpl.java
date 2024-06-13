package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLDeliverStatusDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLPaymentStatusDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKShipmentRequestRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKShipmentRequestService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:59.
 */
@Service
public class TsmKShipmentRequestServiceImpl implements TsmKShipmentRequestService {

    @Autowired
    private TsmKShipmentRequestRepository repository;

    @Override
    public TsmKShipmentRequestDto save(TsmKShipmentRequestDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKShipmentRequestEntity entity = new TsmKShipmentRequestEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKShipmentRequestDto remove(Integer id) {
        Optional<TsmKShipmentRequestEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
//            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKShipmentRequestDto dto = new TsmKShipmentRequestDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKShipmentRequestDto remove(String reference) {
        TsmKShipmentRequestEntity entity = repository.findByReference(reference);
//        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKShipmentRequestDto dto = new TsmKShipmentRequestDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKShipmentRequestDto remove(TsmKShipmentRequestDto dto) {
        TsmKShipmentRequestEntity entity = new TsmKShipmentRequestEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
//        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKShipmentRequestDto find(String reference) {
        TsmKShipmentRequestEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKShipmentRequestDto dto = new TsmKShipmentRequestDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKShipmentRequestDto find(Integer id) {
        Optional<TsmKShipmentRequestEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKShipmentRequestDto dto = new TsmKShipmentRequestDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKShipmentRequestDto> save(List<TsmKShipmentRequestDto> dto) {
        List<TsmKShipmentRequestEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKShipmentRequestDto> remove(List<TsmKShipmentRequestDto> dto) {
        for (TsmKShipmentRequestDto i:dto) {
//            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKShipmentRequestEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKShipmentRequestDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKShipmentRequestDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

//    @Override
//    public Page<TsmKShipmentRequestDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
//        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
//    }
//
//      @Override
//    public Page<TsmKShipmentRequestDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer active, Integer page, Integer size) {
//        TsmKUserEntity entity = new TsmKUserEntity();
//        new ModelMapper().map(user, entity);
//        return map(repository.findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//      @Override
//    public Page<TsmKShipmentRequestDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size) {
//        TsmKCampaignEntity entity = new TsmKCampaignEntity();
//        new ModelMapper().map(campaign, entity);
//        return map(repository.findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//      @Override
//    public Page<TsmKShipmentRequestDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size) {
//        TsmKMerchantEntity entity = new TsmKMerchantEntity();
//        new ModelMapper().map(merchant, entity);
//        return map(repository.findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//      @Override
//    public Page<TsmKShipmentRequestDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size) {
//        TsmKStoreEntity entity = new TsmKStoreEntity();
//        new ModelMapper().map(store, entity);
//        return map(repository.findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//      @Override
//    public Page<TsmKShipmentRequestDto> findByStoreZoneActivePurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone, Integer active, Integer page, Integer size) {
//        TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
//        new ModelMapper().map(storeZone, entity);
//        return map(repository.findAllByStoreZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//      @Override
//    public Page<TsmKShipmentRequestDto> findByPaymentStatusActivePurgedIsNullOrderByIdDesc(TsmLPaymentStatusDto paymentStatus, Integer active, Integer page, Integer size) {
//        TsmLPaymentStatusEntity entity = new TsmLPaymentStatusEntity();
//        new ModelMapper().map(paymentStatus, entity);
//        return map(repository.findAllByPaymentStatusEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//      @Override
//    public Page<TsmKShipmentRequestDto> findByDeliverStatusActivePurgedIsNullOrderByIdDesc(TsmLDeliverStatusDto deliverStatus, Integer active, Integer page, Integer size) {
//        TsmLDeliverStatusEntity entity = new TsmLDeliverStatusEntity();
//        new ModelMapper().map(deliverStatus, entity);
//        return map(repository.findAllByDeliverStatusEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }

      @Override
    public Page<TsmKShipmentRequestDto> findByExampleOrderByIdDesc(TsmKShipmentRequestDto tsmKShipmentRequestDto, Integer page, Integer size) {
        TsmKShipmentRequestEntity entity = new TsmKShipmentRequestEntity();
        new ModelMapper().map(tsmKShipmentRequestDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKShipmentRequestDto> findByExampleOrderByIdDesc(TsmKShipmentRequestDto tsmKShipmentRequestDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKShipmentRequestEntity entity = new TsmKShipmentRequestEntity();
        new ModelMapper().map(tsmKShipmentRequestDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKShipmentRequestDto> map(List<TsmKShipmentRequestEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentRequestDto> rtn = new ArrayList<>();
        for (TsmKShipmentRequestEntity entity: source) {
            TsmKShipmentRequestDto dto = new TsmKShipmentRequestDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKShipmentRequestDto> map(Page<TsmKShipmentRequestEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentRequestDto> rtn = new ArrayList<>();
        for (TsmKShipmentRequestEntity entity: source) {
            TsmKShipmentRequestDto dto = new TsmKShipmentRequestDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKShipmentRequestEntity> mapReversed(List<TsmKShipmentRequestDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentRequestEntity> rtn = new ArrayList<>();
        for (TsmKShipmentRequestDto dto: source) {
            TsmKShipmentRequestEntity entity = new TsmKShipmentRequestEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKShipmentRequestEntity> mapReversed(Page<TsmKShipmentRequestDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentRequestEntity> rtn = new ArrayList<>();
        for (TsmKShipmentRequestDto dto: source) {
            TsmKShipmentRequestEntity entity = new TsmKShipmentRequestEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}