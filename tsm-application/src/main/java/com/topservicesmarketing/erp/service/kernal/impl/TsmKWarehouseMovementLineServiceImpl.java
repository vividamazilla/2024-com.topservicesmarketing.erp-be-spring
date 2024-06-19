package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseMovementDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseMovementLineDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseMovementEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseMovementLineEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseMovementLineRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseMovementLineService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Created by Tree.Yip on 19/06/2024 19:21:10.
 */
@Service
public class TsmKWarehouseMovementLineServiceImpl implements TsmKWarehouseMovementLineService {

    @Autowired
    private TsmKWarehouseMovementLineRepository repository;

    @Override
    public TsmKWarehouseMovementLineDto save(TsmKWarehouseMovementLineDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseMovementLineEntity entity = new TsmKWarehouseMovementLineEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseMovementLineDto remove(Integer id) {
        Optional<TsmKWarehouseMovementLineEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseMovementLineDto dto = new TsmKWarehouseMovementLineDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseMovementLineDto remove(String reference) {
        TsmKWarehouseMovementLineEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseMovementLineDto dto = new TsmKWarehouseMovementLineDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseMovementLineDto remove(TsmKWarehouseMovementLineDto dto) {
        TsmKWarehouseMovementLineEntity entity = new TsmKWarehouseMovementLineEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseMovementLineDto find(String reference) {
        TsmKWarehouseMovementLineEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseMovementLineDto dto = new TsmKWarehouseMovementLineDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseMovementLineDto find(Integer id) {
        Optional<TsmKWarehouseMovementLineEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseMovementLineDto dto = new TsmKWarehouseMovementLineDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseMovementLineDto> save(List<TsmKWarehouseMovementLineDto> dto) {
        List<TsmKWarehouseMovementLineEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseMovementLineDto> remove(List<TsmKWarehouseMovementLineDto> dto) {
        for (TsmKWarehouseMovementLineDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseMovementLineEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseMovementLineDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseMovementLineDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKWarehouseMovementLineDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseMovementLineDto> findByMovementActivePurgedIsNullOrderByIdDesc(TsmKWarehouseMovementDto movement, Integer active, Integer page, Integer size) {
        TsmKWarehouseMovementEntity entity = new TsmKWarehouseMovementEntity();
        new ModelMapper().map(movement, entity);
        return map(repository.findAllByMovementEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseMovementLineDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size) {
        TsmKProductEntity entity = new TsmKProductEntity();
        new ModelMapper().map(product, entity);
        return map(repository.findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseMovementLineDto> findByLocatorActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locator, Integer active, Integer page, Integer size) {
        TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
        new ModelMapper().map(locator, entity);
        return map(repository.findAllByLocatorEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseMovementLineDto> findByLocatorToActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locatorTo, Integer active, Integer page, Integer size) {
        TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
        new ModelMapper().map(locatorTo, entity);
        return map(repository.findAllByLocatorToEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseMovementLineDto> findByExampleOrderByIdDesc(TsmKWarehouseMovementLineDto tsmKWarehouseMovementLineDto, Integer page, Integer size) {
        TsmKWarehouseMovementLineEntity entity = new TsmKWarehouseMovementLineEntity();
        new ModelMapper().map(tsmKWarehouseMovementLineDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseMovementLineDto> findByExampleOrderByIdDesc(TsmKWarehouseMovementLineDto tsmKWarehouseMovementLineDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseMovementLineEntity entity = new TsmKWarehouseMovementLineEntity();
        new ModelMapper().map(tsmKWarehouseMovementLineDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseMovementLineDto> map(List<TsmKWarehouseMovementLineEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseMovementLineDto> rtn = new ArrayList<>();
        for (TsmKWarehouseMovementLineEntity entity: source) {
            TsmKWarehouseMovementLineDto dto = new TsmKWarehouseMovementLineDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseMovementLineDto> map(Page<TsmKWarehouseMovementLineEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseMovementLineDto> rtn = new ArrayList<>();
        for (TsmKWarehouseMovementLineEntity entity: source) {
            TsmKWarehouseMovementLineDto dto = new TsmKWarehouseMovementLineDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseMovementLineEntity> mapReversed(List<TsmKWarehouseMovementLineDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseMovementLineEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseMovementLineDto dto: source) {
            TsmKWarehouseMovementLineEntity entity = new TsmKWarehouseMovementLineEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseMovementLineEntity> mapReversed(Page<TsmKWarehouseMovementLineDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseMovementLineEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseMovementLineDto dto: source) {
            TsmKWarehouseMovementLineEntity entity = new TsmKWarehouseMovementLineEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}