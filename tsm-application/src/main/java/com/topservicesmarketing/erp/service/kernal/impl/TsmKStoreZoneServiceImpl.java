package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKStoreZoneRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKStoreZoneService;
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
public class TsmKStoreZoneServiceImpl implements TsmKStoreZoneService {

    @Autowired
    private TsmKStoreZoneRepository repository;

    @Override
    public TsmKStoreZoneDto save(TsmKStoreZoneDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStoreZoneDto remove(Integer id) {
        Optional<TsmKStoreZoneEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKStoreZoneDto dto = new TsmKStoreZoneDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKStoreZoneDto remove(String reference) {
        TsmKStoreZoneEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKStoreZoneDto dto = new TsmKStoreZoneDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStoreZoneDto remove(TsmKStoreZoneDto dto) {
        TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStoreZoneDto find(String reference) {
        TsmKStoreZoneEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKStoreZoneDto dto = new TsmKStoreZoneDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKStoreZoneDto find(Integer id) {
        Optional<TsmKStoreZoneEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKStoreZoneDto dto = new TsmKStoreZoneDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKStoreZoneDto> save(List<TsmKStoreZoneDto> dto) {
        List<TsmKStoreZoneEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStoreZoneDto> remove(List<TsmKStoreZoneDto> dto) {
        for (TsmKStoreZoneDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKStoreZoneEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStoreZoneDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKStoreZoneDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKStoreZoneDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreZoneDto> findByMerchantDealActivePurgedIsNullOrderByIdDesc(TsmKMerchantDealDto merchantDeal, Integer active, Integer page, Integer size) {
        TsmKMerchantDealEntity entity = new TsmKMerchantDealEntity();
        new ModelMapper().map(merchantDeal, entity);
        return map(repository.findAllByMerchantDealEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreZoneDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size) {
        TsmKMerchantEntity entity = new TsmKMerchantEntity();
        new ModelMapper().map(merchant, entity);
        return map(repository.findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreZoneDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size) {
        TsmKStoreEntity entity = new TsmKStoreEntity();
        new ModelMapper().map(store, entity);
        return map(repository.findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreZoneDto> findByExampleOrderByIdDesc(TsmKStoreZoneDto tsmKStoreZoneDto, Integer page, Integer size) {
        TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
        new ModelMapper().map(tsmKStoreZoneDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKStoreZoneDto> findByExampleOrderByIdDesc(TsmKStoreZoneDto tsmKStoreZoneDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
        new ModelMapper().map(tsmKStoreZoneDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKStoreZoneDto> map(List<TsmKStoreZoneEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreZoneDto> rtn = new ArrayList<>();
        for (TsmKStoreZoneEntity entity: source) {
            TsmKStoreZoneDto dto = new TsmKStoreZoneDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKStoreZoneDto> map(Page<TsmKStoreZoneEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreZoneDto> rtn = new ArrayList<>();
        for (TsmKStoreZoneEntity entity: source) {
            TsmKStoreZoneDto dto = new TsmKStoreZoneDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKStoreZoneEntity> mapReversed(List<TsmKStoreZoneDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreZoneEntity> rtn = new ArrayList<>();
        for (TsmKStoreZoneDto dto: source) {
            TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKStoreZoneEntity> mapReversed(Page<TsmKStoreZoneDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreZoneEntity> rtn = new ArrayList<>();
        for (TsmKStoreZoneDto dto: source) {
            TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}