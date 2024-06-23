package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseLocatorRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseLocatorService;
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
public class TsmKWarehouseLocatorServiceImpl implements TsmKWarehouseLocatorService {

    @Autowired
    private TsmKWarehouseLocatorRepository repository;

    @Override
    public TsmKWarehouseLocatorDto save(TsmKWarehouseLocatorDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseLocatorDto remove(Integer id) {
        Optional<TsmKWarehouseLocatorEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseLocatorDto dto = new TsmKWarehouseLocatorDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseLocatorDto remove(String reference) {
        TsmKWarehouseLocatorEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseLocatorDto dto = new TsmKWarehouseLocatorDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseLocatorDto remove(TsmKWarehouseLocatorDto dto) {
        TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseLocatorDto find(String reference) {
        TsmKWarehouseLocatorEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseLocatorDto dto = new TsmKWarehouseLocatorDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseLocatorDto find(Integer id) {
        Optional<TsmKWarehouseLocatorEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseLocatorDto dto = new TsmKWarehouseLocatorDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseLocatorDto> save(List<TsmKWarehouseLocatorDto> dto) {
        List<TsmKWarehouseLocatorEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseLocatorDto> remove(List<TsmKWarehouseLocatorDto> dto) {
        for (TsmKWarehouseLocatorDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseLocatorEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseLocatorDto> findAll() {
        return map(repository.findAllByActiveEqualsOrderByIdDesc(1));
    }

    @Override
    public List<TsmKWarehouseLocatorDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseLocatorDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKWarehouseLocatorDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseLocatorDto> findByWarehouseActivePurgedIsNullOrderByIdDesc(TsmKWarehouseDto warehouse, Integer active, Integer page, Integer size) {
        TsmKWarehouseEntity entity = new TsmKWarehouseEntity();
        new ModelMapper().map(warehouse, entity);
        return map(repository.findAllByWarehouseEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseLocatorDto> findByExampleOrderByIdDesc(TsmKWarehouseLocatorDto tsmKWarehouseLocatorDto, Integer page, Integer size) {
        TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
        new ModelMapper().map(tsmKWarehouseLocatorDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseLocatorDto> findByExampleOrderByIdDesc(TsmKWarehouseLocatorDto tsmKWarehouseLocatorDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
        new ModelMapper().map(tsmKWarehouseLocatorDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseLocatorDto> map(List<TsmKWarehouseLocatorEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseLocatorDto> rtn = new ArrayList<>();
        for (TsmKWarehouseLocatorEntity entity: source) {
            TsmKWarehouseLocatorDto dto = new TsmKWarehouseLocatorDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseLocatorDto> map(Page<TsmKWarehouseLocatorEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseLocatorDto> rtn = new ArrayList<>();
        for (TsmKWarehouseLocatorEntity entity: source) {
            TsmKWarehouseLocatorDto dto = new TsmKWarehouseLocatorDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseLocatorEntity> mapReversed(List<TsmKWarehouseLocatorDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseLocatorEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseLocatorDto dto: source) {
            TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseLocatorEntity> mapReversed(Page<TsmKWarehouseLocatorDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseLocatorEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseLocatorDto dto: source) {
            TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}