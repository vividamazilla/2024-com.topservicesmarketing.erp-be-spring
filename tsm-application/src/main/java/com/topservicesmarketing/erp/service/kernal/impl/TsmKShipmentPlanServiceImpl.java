package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKShipmentPlanEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKShipmentPlanRepository;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKShipmentPlanService;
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
public class TsmKShipmentPlanServiceImpl implements TsmKShipmentPlanService {

    @Autowired
    private TsmKShipmentPlanRepository repository;

    @Override
    public TsmKShipmentPlanDto save(TsmKShipmentPlanDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKShipmentPlanEntity entity = new TsmKShipmentPlanEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKShipmentPlanDto remove(Integer id) {
        Optional<TsmKShipmentPlanEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
//            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKShipmentPlanDto dto = new TsmKShipmentPlanDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKShipmentPlanDto remove(String reference) {
        TsmKShipmentPlanEntity entity = repository.findByReference(reference);
//        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKShipmentPlanDto dto = new TsmKShipmentPlanDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKShipmentPlanDto remove(TsmKShipmentPlanDto dto) {
        TsmKShipmentPlanEntity entity = new TsmKShipmentPlanEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
//        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKShipmentPlanDto find(String reference) {
        TsmKShipmentPlanEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKShipmentPlanDto dto = new TsmKShipmentPlanDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKShipmentPlanDto find(Integer id) {
        Optional<TsmKShipmentPlanEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKShipmentPlanDto dto = new TsmKShipmentPlanDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKShipmentPlanDto> save(List<TsmKShipmentPlanDto> dto) {
        List<TsmKShipmentPlanEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKShipmentPlanDto> remove(List<TsmKShipmentPlanDto> dto) {
        for (TsmKShipmentPlanDto i:dto) {
//            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKShipmentPlanEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKShipmentPlanDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKShipmentPlanDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

//    @Override
//    public Page<TsmKShipmentPlanDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
//        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
//    }
//
//    @Override
//    public Page<TsmKShipmentPlanDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto user, Integer active, Integer page, Integer size) {
//        TsmKCampaignEntity entity = new TsmKCampaignEntity();
//        new ModelMapper().map(user, entity);
//        return map(repository.findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//    @Override
//    public Page<TsmKShipmentPlanDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size) {
//        TsmKCampaignEntity entity = new TsmKCampaignEntity();
//        new ModelMapper().map(campaign, entity);
//        return map(repository.findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//    @Override
//    public Page<TsmKShipmentPlanDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size) {
//        TsmKMerchantEntity entity = new TsmKMerchantEntity();
//        new ModelMapper().map(merchant, entity);
//        return map(repository.findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//    @Override
//    public Page<TsmKShipmentPlanDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size) {
//        TsmKStoreEntity entity = new TsmKStoreEntity();
//        new ModelMapper().map(store, entity);
//        return map(repository.findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//    @Override
//    public Page<TsmKShipmentPlanDto> findByStoreZoneActivePurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone, Integer active, Integer page, Integer size) {
//        TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
//        new ModelMapper().map(storeZone, entity);
//        return map(repository.findAllByStoreZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//    @Override
//    public Page<TsmKShipmentPlanDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size) {
//        TsmKProductEntity entity = new TsmKProductEntity();
//        new ModelMapper().map(product, entity);
//        return map(repository.findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }

      @Override
    public Page<TsmKShipmentPlanDto> findByExampleOrderByIdDesc(TsmKShipmentPlanDto tsmKShipmentPlanDto, Integer page, Integer size) {
        TsmKShipmentPlanEntity entity = new TsmKShipmentPlanEntity();
        new ModelMapper().map(tsmKShipmentPlanDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKShipmentPlanDto> findByExampleOrderByIdDesc(TsmKShipmentPlanDto tsmKShipmentPlanDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKShipmentPlanEntity entity = new TsmKShipmentPlanEntity();
        new ModelMapper().map(tsmKShipmentPlanDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKShipmentPlanDto> map(List<TsmKShipmentPlanEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentPlanDto> rtn = new ArrayList<>();
        for (TsmKShipmentPlanEntity entity: source) {
            TsmKShipmentPlanDto dto = new TsmKShipmentPlanDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKShipmentPlanDto> map(Page<TsmKShipmentPlanEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentPlanDto> rtn = new ArrayList<>();
        for (TsmKShipmentPlanEntity entity: source) {
            TsmKShipmentPlanDto dto = new TsmKShipmentPlanDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKShipmentPlanEntity> mapReversed(List<TsmKShipmentPlanDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentPlanEntity> rtn = new ArrayList<>();
        for (TsmKShipmentPlanDto dto: source) {
            TsmKShipmentPlanEntity entity = new TsmKShipmentPlanEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKShipmentPlanEntity> mapReversed(Page<TsmKShipmentPlanDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentPlanEntity> rtn = new ArrayList<>();
        for (TsmKShipmentPlanDto dto: source) {
            TsmKShipmentPlanEntity entity = new TsmKShipmentPlanEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}