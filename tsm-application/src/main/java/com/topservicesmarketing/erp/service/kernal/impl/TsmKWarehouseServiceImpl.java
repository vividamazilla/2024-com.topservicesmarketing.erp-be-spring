package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseService;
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
public class TsmKWarehouseServiceImpl implements TsmKWarehouseService {

    @Autowired
    private TsmKWarehouseRepository repository;

    @Override
    public TsmKWarehouseDto save(TsmKWarehouseDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseEntity entity = new TsmKWarehouseEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseDto remove(Integer id) {
        Optional<TsmKWarehouseEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseDto dto = new TsmKWarehouseDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseDto remove(String reference) {
        TsmKWarehouseEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseDto dto = new TsmKWarehouseDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseDto remove(TsmKWarehouseDto dto) {
        TsmKWarehouseEntity entity = new TsmKWarehouseEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseDto find(String reference) {
        TsmKWarehouseEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseDto dto = new TsmKWarehouseDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseDto find(Integer id) {
        Optional<TsmKWarehouseEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseDto dto = new TsmKWarehouseDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseDto> save(List<TsmKWarehouseDto> dto) {
        List<TsmKWarehouseEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseDto> remove(List<TsmKWarehouseDto> dto) {
        for (TsmKWarehouseDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKWarehouseDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseDto> findByExampleOrderByIdDesc(TsmKWarehouseDto tsmKWarehouseDto, Integer page, Integer size) {
        TsmKWarehouseEntity entity = new TsmKWarehouseEntity();
        new ModelMapper().map(tsmKWarehouseDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseDto> findByExampleOrderByIdDesc(TsmKWarehouseDto tsmKWarehouseDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseEntity entity = new TsmKWarehouseEntity();
        new ModelMapper().map(tsmKWarehouseDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseDto> map(List<TsmKWarehouseEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseDto> rtn = new ArrayList<>();
        for (TsmKWarehouseEntity entity: source) {
            TsmKWarehouseDto dto = new TsmKWarehouseDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseDto> map(Page<TsmKWarehouseEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseDto> rtn = new ArrayList<>();
        for (TsmKWarehouseEntity entity: source) {
            TsmKWarehouseDto dto = new TsmKWarehouseDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseEntity> mapReversed(List<TsmKWarehouseDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseDto dto: source) {
            TsmKWarehouseEntity entity = new TsmKWarehouseEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseEntity> mapReversed(Page<TsmKWarehouseDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseDto dto: source) {
            TsmKWarehouseEntity entity = new TsmKWarehouseEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}