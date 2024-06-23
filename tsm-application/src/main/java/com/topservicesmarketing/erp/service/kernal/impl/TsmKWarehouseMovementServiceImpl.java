package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseMovementDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseMovementEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseMovementRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseMovementService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Created by Tree.Yip on 19/06/2024 19:21:10.
 */
@Service
public class TsmKWarehouseMovementServiceImpl implements TsmKWarehouseMovementService {

    @Autowired
    private TsmKWarehouseMovementRepository repository;

    @Override
    public TsmKWarehouseMovementDto save(TsmKWarehouseMovementDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseMovementEntity entity = new TsmKWarehouseMovementEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseMovementDto remove(Integer id) {
        Optional<TsmKWarehouseMovementEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseMovementDto dto = new TsmKWarehouseMovementDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseMovementDto remove(String reference) {
        TsmKWarehouseMovementEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseMovementDto dto = new TsmKWarehouseMovementDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseMovementDto remove(TsmKWarehouseMovementDto dto) {
        TsmKWarehouseMovementEntity entity = new TsmKWarehouseMovementEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseMovementDto find(String reference) {
        TsmKWarehouseMovementEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseMovementDto dto = new TsmKWarehouseMovementDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseMovementDto find(Integer id) {
        Optional<TsmKWarehouseMovementEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseMovementDto dto = new TsmKWarehouseMovementDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseMovementDto> save(List<TsmKWarehouseMovementDto> dto) {
        List<TsmKWarehouseMovementEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseMovementDto> remove(List<TsmKWarehouseMovementDto> dto) {
        for (TsmKWarehouseMovementDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseMovementEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseMovementDto> findAllByDocumentNumberMovementDateBetween(TsmKWarehouseMovementDto tsmKWarehouseMovementDto, String dateFrom, String dateTo) throws ParseException {
        if (dateFrom == null || dateFrom.length() == 0) dateFrom = "1970-01-01";
        if (dateTo == null || dateTo.length() == 0) dateTo = "2099-12-31";
        String param1 = tsmKWarehouseMovementDto.getDocumentNumber();
        param1 = param1 != null ? param1 : "";
        return map(repository.findAllByDocumentNumberContainsIgnoreCaseAndMovementDateBetweenAndActiveEqualsOrderByIdDesc(
                param1,
                new java.sql.Date(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00").getTime()),
                new Date(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 00:00:00").getTime()), 1));
    }

    @Override
    public List<TsmKWarehouseMovementDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseMovementDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKWarehouseMovementDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseMovementDto> findByExampleOrderByIdDesc(TsmKWarehouseMovementDto tsmKWarehouseMovementDto, Integer page, Integer size) {
        TsmKWarehouseMovementEntity entity = new TsmKWarehouseMovementEntity();
        new ModelMapper().map(tsmKWarehouseMovementDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseMovementDto> findByExampleOrderByIdDesc(TsmKWarehouseMovementDto tsmKWarehouseMovementDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseMovementEntity entity = new TsmKWarehouseMovementEntity();
        new ModelMapper().map(tsmKWarehouseMovementDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseMovementDto> map(List<TsmKWarehouseMovementEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseMovementDto> rtn = new ArrayList<>();
        for (TsmKWarehouseMovementEntity entity: source) {
            TsmKWarehouseMovementDto dto = new TsmKWarehouseMovementDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseMovementDto> map(Page<TsmKWarehouseMovementEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseMovementDto> rtn = new ArrayList<>();
        for (TsmKWarehouseMovementEntity entity: source) {
            TsmKWarehouseMovementDto dto = new TsmKWarehouseMovementDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseMovementEntity> mapReversed(List<TsmKWarehouseMovementDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseMovementEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseMovementDto dto: source) {
            TsmKWarehouseMovementEntity entity = new TsmKWarehouseMovementEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseMovementEntity> mapReversed(Page<TsmKWarehouseMovementDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseMovementEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseMovementDto dto: source) {
            TsmKWarehouseMovementEntity entity = new TsmKWarehouseMovementEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}