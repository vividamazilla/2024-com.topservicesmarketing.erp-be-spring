package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKCampaignZoneRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKCampaignZoneService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Created by Tree.Yip on 24/04/2024 06:09:18.
 */
@Service
public class TsmKCampaignZoneServiceImpl implements TsmKCampaignZoneService {

    @Autowired
    private TsmKCampaignZoneRepository repository;

    @Override
    public TsmKCampaignZoneDto save(TsmKCampaignZoneDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKCampaignZoneEntity entity = new TsmKCampaignZoneEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignZoneDto remove(Integer id) {
        Optional<TsmKCampaignZoneEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKCampaignZoneDto dto = new TsmKCampaignZoneDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCampaignZoneDto remove(String reference) {
        TsmKCampaignZoneEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKCampaignZoneDto dto = new TsmKCampaignZoneDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignZoneDto remove(TsmKCampaignZoneDto dto) {
        TsmKCampaignZoneEntity entity = new TsmKCampaignZoneEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignZoneDto find(String reference) {
        TsmKCampaignZoneEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKCampaignZoneDto dto = new TsmKCampaignZoneDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCampaignZoneDto find(Integer id) {
        Optional<TsmKCampaignZoneEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKCampaignZoneDto dto = new TsmKCampaignZoneDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKCampaignZoneDto> save(List<TsmKCampaignZoneDto> dto) {
        List<TsmKCampaignZoneEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCampaignZoneDto> remove(List<TsmKCampaignZoneDto> dto) {
        for (TsmKCampaignZoneDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKCampaignZoneEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCampaignZoneDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKCampaignZoneDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKCampaignZoneDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignZoneDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size) {
        TsmKCampaignEntity entity = new TsmKCampaignEntity();
        new ModelMapper().map(campaign, entity);
        return map(repository.findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignZoneDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size) {
        TsmKMerchantEntity entity = new TsmKMerchantEntity();
        new ModelMapper().map(merchant, entity);
        return map(repository.findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignZoneDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size) {
        TsmKStoreEntity entity = new TsmKStoreEntity();
        new ModelMapper().map(store, entity);
        return map(repository.findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignZoneDto> findByStoreZoneActivePurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone, Integer active, Integer page, Integer size) {
        TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
        new ModelMapper().map(storeZone, entity);
        return map(repository.findAllByStoreZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignZoneDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size) {
        TsmKProductEntity entity = new TsmKProductEntity();
        new ModelMapper().map(product, entity);
        return map(repository.findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignZoneDto> findByClientActivePurgedIsNullOrderByIdDesc(TsmKClientDto client, Integer active, Integer page, Integer size) {
        TsmKClientEntity entity = new TsmKClientEntity();
        new ModelMapper().map(client, entity);
        return map(repository.findAllByClientEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignZoneDto> findByClientAgentActivePurgedIsNullOrderByIdDesc(TsmKClientDto clientAgent, Integer active, Integer page, Integer size) {
        TsmKClientEntity entity = new TsmKClientEntity();
        new ModelMapper().map(clientAgent, entity);
        return map(repository.findAllByClientAgentEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignZoneDto> findByExampleOrderByIdDesc(TsmKCampaignZoneDto tsmKCampaignZoneDto, Integer page, Integer size) {
        TsmKCampaignZoneEntity entity = new TsmKCampaignZoneEntity();
        new ModelMapper().map(tsmKCampaignZoneDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKCampaignZoneDto> findByExampleOrderByIdDesc(TsmKCampaignZoneDto tsmKCampaignZoneDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKCampaignZoneEntity entity = new TsmKCampaignZoneEntity();
        new ModelMapper().map(tsmKCampaignZoneDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKCampaignZoneDto> map(List<TsmKCampaignZoneEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignZoneDto> rtn = new ArrayList<>();
        for (TsmKCampaignZoneEntity entity: source) {
            TsmKCampaignZoneDto dto = new TsmKCampaignZoneDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKCampaignZoneDto> map(Page<TsmKCampaignZoneEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignZoneDto> rtn = new ArrayList<>();
        for (TsmKCampaignZoneEntity entity: source) {
            TsmKCampaignZoneDto dto = new TsmKCampaignZoneDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKCampaignZoneEntity> mapReversed(List<TsmKCampaignZoneDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignZoneEntity> rtn = new ArrayList<>();
        for (TsmKCampaignZoneDto dto: source) {
            TsmKCampaignZoneEntity entity = new TsmKCampaignZoneEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKCampaignZoneEntity> mapReversed(Page<TsmKCampaignZoneDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignZoneEntity> rtn = new ArrayList<>();
        for (TsmKCampaignZoneDto dto: source) {
            TsmKCampaignZoneEntity entity = new TsmKCampaignZoneEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}