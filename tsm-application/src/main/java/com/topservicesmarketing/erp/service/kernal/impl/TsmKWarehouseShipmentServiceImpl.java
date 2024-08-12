package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKStoreDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseShipmentDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseShipmentEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseShipmentRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseShipmentService;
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
public class TsmKWarehouseShipmentServiceImpl implements TsmKWarehouseShipmentService {

    @Autowired
    private TsmKWarehouseShipmentRepository repository;

    @Override
    public TsmKWarehouseShipmentDto save(TsmKWarehouseShipmentDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseShipmentEntity entity = new TsmKWarehouseShipmentEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseShipmentDto remove(Integer id) {
        Optional<TsmKWarehouseShipmentEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseShipmentDto dto = new TsmKWarehouseShipmentDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseShipmentDto remove(String reference) {
        TsmKWarehouseShipmentEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseShipmentDto dto = new TsmKWarehouseShipmentDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseShipmentDto remove(TsmKWarehouseShipmentDto dto) {
        TsmKWarehouseShipmentEntity entity = new TsmKWarehouseShipmentEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseShipmentDto find(String reference) {
        TsmKWarehouseShipmentEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseShipmentDto dto = new TsmKWarehouseShipmentDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseShipmentDto find(Integer id) {
        Optional<TsmKWarehouseShipmentEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseShipmentDto dto = new TsmKWarehouseShipmentDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseShipmentDto> save(List<TsmKWarehouseShipmentDto> dto) {
        List<TsmKWarehouseShipmentEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseShipmentDto> remove(List<TsmKWarehouseShipmentDto> dto) {
        for (TsmKWarehouseShipmentDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseShipmentEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseShipmentDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseShipmentDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmKWarehouseShipmentDto> findAllByDocumentNumberStore_NameShipmentDateBetween(TsmKWarehouseShipmentDto tsmKWarehouseShipmentDto, String dateFrom, String dateTo) throws ParseException {
        if (dateFrom == null || dateFrom.length() == 0) dateFrom = "1970-01-01";
        if (dateTo == null || dateTo.length() == 0) dateTo = "2099-12-31";
        String param1 = tsmKWarehouseShipmentDto.getDocumentNumber();
        param1 = param1 != null ? param1 : "";
        String param2 = tsmKWarehouseShipmentDto.getStore_Name();
        param2 = param2 != null ? param2 : "";
        return map(repository.findAllByDocumentNumberContainsIgnoreCaseAndStore_NameContainsIgnoreCaseAndShipmentDateBetweenAndActiveEqualsOrderByIdDesc(
                param1, param2,
                new java.sql.Date(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00").getTime()),
                new Date(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 00:00:00").getTime()), 1));
    }

    @Override
    public Page<TsmKWarehouseShipmentDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseShipmentDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size) {
        TsmKStoreEntity entity = new TsmKStoreEntity();
        new ModelMapper().map(store, entity);
        return map(repository.findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseShipmentDto> findByExampleOrderByIdDesc(TsmKWarehouseShipmentDto tsmKWarehouseShipmentDto, Integer page, Integer size) {
        TsmKWarehouseShipmentEntity entity = new TsmKWarehouseShipmentEntity();
        new ModelMapper().map(tsmKWarehouseShipmentDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseShipmentDto> findByExampleOrderByIdDesc(TsmKWarehouseShipmentDto tsmKWarehouseShipmentDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseShipmentEntity entity = new TsmKWarehouseShipmentEntity();
        new ModelMapper().map(tsmKWarehouseShipmentDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseShipmentDto> map(List<TsmKWarehouseShipmentEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseShipmentDto> rtn = new ArrayList<>();
        for (TsmKWarehouseShipmentEntity entity: source) {
            TsmKWarehouseShipmentDto dto = new TsmKWarehouseShipmentDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseShipmentDto> map(Page<TsmKWarehouseShipmentEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseShipmentDto> rtn = new ArrayList<>();
        for (TsmKWarehouseShipmentEntity entity: source) {
            TsmKWarehouseShipmentDto dto = new TsmKWarehouseShipmentDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseShipmentEntity> mapReversed(List<TsmKWarehouseShipmentDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseShipmentEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseShipmentDto dto: source) {
            TsmKWarehouseShipmentEntity entity = new TsmKWarehouseShipmentEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseShipmentEntity> mapReversed(Page<TsmKWarehouseShipmentDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseShipmentEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseShipmentDto dto: source) {
            TsmKWarehouseShipmentEntity entity = new TsmKWarehouseShipmentEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}