package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseStockDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStockEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseStockRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseStockService;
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
public class TsmKWarehouseStockServiceImpl implements TsmKWarehouseStockService {

    @Autowired
    private TsmKWarehouseStockRepository repository;

    @Override
    public TsmKWarehouseStockDto save(TsmKWarehouseStockDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseStockEntity entity = new TsmKWarehouseStockEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseStockDto remove(Integer id) {
        Optional<TsmKWarehouseStockEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseStockDto dto = new TsmKWarehouseStockDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseStockDto remove(String reference) {
        TsmKWarehouseStockEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseStockDto dto = new TsmKWarehouseStockDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseStockDto remove(TsmKWarehouseStockDto dto) {
        TsmKWarehouseStockEntity entity = new TsmKWarehouseStockEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseStockDto find(String reference) {
        TsmKWarehouseStockEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseStockDto dto = new TsmKWarehouseStockDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseStockDto find(Integer id) {
        Optional<TsmKWarehouseStockEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseStockDto dto = new TsmKWarehouseStockDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseStockDto> save(List<TsmKWarehouseStockDto> dto) {
        List<TsmKWarehouseStockEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseStockDto> remove(List<TsmKWarehouseStockDto> dto) {
        for (TsmKWarehouseStockDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseStockEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseStockDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseStockDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Long countByActivePurgedIsNull(Integer active) {
        return repository.countAllByActiveEqualsAndPurgedIsNull(active);
    }

    @Override
    public List<TsmKWarehouseStockDto> findByActivePurgedIsNullOrderByIdAsc(Integer active) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdAsc(active));
    }

    @Override
    public List<TsmKWarehouseStockDto> findByActivePurgedIsNullOrderByIdDesc(Integer active) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active));
    }

    @Override
    public Page<TsmKWarehouseStockDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseStockDto> findByLocatorActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locator, Integer active, Integer page, Integer size) {
        TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
        new ModelMapper().map(locator, entity);
        return map(repository.findAllByLocatorEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseStockDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size) {
        TsmKProductEntity entity = new TsmKProductEntity();
        new ModelMapper().map(product, entity);
        return map(repository.findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseStockDto> findByExampleOrderByIdDesc(TsmKWarehouseStockDto tsmKWarehouseStockDto, Integer page, Integer size) {
        TsmKWarehouseStockEntity entity = new TsmKWarehouseStockEntity();
        new ModelMapper().map(tsmKWarehouseStockDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseStockDto> findByExampleOrderByIdDesc(TsmKWarehouseStockDto tsmKWarehouseStockDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseStockEntity entity = new TsmKWarehouseStockEntity();
        new ModelMapper().map(tsmKWarehouseStockDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseStockDto> map(List<TsmKWarehouseStockEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStockDto> rtn = new ArrayList<>();
        for (TsmKWarehouseStockEntity entity: source) {
            TsmKWarehouseStockDto dto = new TsmKWarehouseStockDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseStockDto> map(Page<TsmKWarehouseStockEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStockDto> rtn = new ArrayList<>();
        for (TsmKWarehouseStockEntity entity: source) {
            TsmKWarehouseStockDto dto = new TsmKWarehouseStockDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseStockEntity> mapReversed(List<TsmKWarehouseStockDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStockEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseStockDto dto: source) {
            TsmKWarehouseStockEntity entity = new TsmKWarehouseStockEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseStockEntity> mapReversed(Page<TsmKWarehouseStockDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStockEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseStockDto dto: source) {
            TsmKWarehouseStockEntity entity = new TsmKWarehouseStockEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}