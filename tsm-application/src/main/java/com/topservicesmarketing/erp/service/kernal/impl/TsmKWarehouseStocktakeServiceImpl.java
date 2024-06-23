package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseStocktakeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStocktakeEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseStocktakeRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseStocktakeService;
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
public class TsmKWarehouseStocktakeServiceImpl implements TsmKWarehouseStocktakeService {

    @Autowired
    private TsmKWarehouseStocktakeRepository repository;

    @Override
    public TsmKWarehouseStocktakeDto save(TsmKWarehouseStocktakeDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseStocktakeEntity entity = new TsmKWarehouseStocktakeEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseStocktakeDto remove(Integer id) {
        Optional<TsmKWarehouseStocktakeEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseStocktakeDto dto = new TsmKWarehouseStocktakeDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseStocktakeDto remove(String reference) {
        TsmKWarehouseStocktakeEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseStocktakeDto dto = new TsmKWarehouseStocktakeDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseStocktakeDto remove(TsmKWarehouseStocktakeDto dto) {
        TsmKWarehouseStocktakeEntity entity = new TsmKWarehouseStocktakeEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseStocktakeDto find(String reference) {
        TsmKWarehouseStocktakeEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseStocktakeDto dto = new TsmKWarehouseStocktakeDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseStocktakeDto find(Integer id) {
        Optional<TsmKWarehouseStocktakeEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseStocktakeDto dto = new TsmKWarehouseStocktakeDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseStocktakeDto> save(List<TsmKWarehouseStocktakeDto> dto) {
        List<TsmKWarehouseStocktakeEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseStocktakeDto> remove(List<TsmKWarehouseStocktakeDto> dto) {
        for (TsmKWarehouseStocktakeDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseStocktakeEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseStocktakeDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseStocktakeDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmKWarehouseStocktakeDto> findAll() {
        return map(repository.findAllByActiveEqualsOrderByIdDesc(1));
    }

    @Override
    public List<TsmKWarehouseStocktakeDto> findAllByDocumentNumberWarehouse_NameStocktakeDateBetween(TsmKWarehouseStocktakeDto stocktakeDto, String dateFrom, String dateTo) throws ParseException {
        if (dateFrom == null || dateFrom.length() == 0) dateFrom = "1970-01-01";
        if (dateTo == null || dateTo.length() == 0) dateTo = "2099-12-31";
        String param1 = stocktakeDto.getDocumentNumber();
        param1 = param1 != null ? param1 : "";
        String param2 = stocktakeDto.getWarehouse_Name();
        param2 = param2 != null ? param2 : "";
        return map(repository.findAllByDocumentNumberContainsIgnoreCaseAndWarehouse_NameContainsIgnoreCaseAndStocktakeDateBetweenAndActiveEqualsOrderByIdDesc(
                param1, param2,
                new java.sql.Date(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00").getTime()),
                new java.sql.Date(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 00:00:00").getTime()), 1)
        );
    }

    @Override
    public Page<TsmKWarehouseStocktakeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseStocktakeDto> findByWarehouseActivePurgedIsNullOrderByIdDesc(TsmKWarehouseDto warehouse, Integer active, Integer page, Integer size) {
        TsmKWarehouseEntity entity = new TsmKWarehouseEntity();
        new ModelMapper().map(warehouse, entity);
        return map(repository.findAllByWarehouseEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseStocktakeDto> findByExampleOrderByIdDesc(TsmKWarehouseStocktakeDto tsmKWarehouseStocktakeDto, Integer page, Integer size) {
        TsmKWarehouseStocktakeEntity entity = new TsmKWarehouseStocktakeEntity();
        new ModelMapper().map(tsmKWarehouseStocktakeDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseStocktakeDto> findByExampleOrderByIdDesc(TsmKWarehouseStocktakeDto tsmKWarehouseStocktakeDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseStocktakeEntity entity = new TsmKWarehouseStocktakeEntity();
        new ModelMapper().map(tsmKWarehouseStocktakeDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseStocktakeDto> map(List<TsmKWarehouseStocktakeEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStocktakeDto> rtn = new ArrayList<>();
        for (TsmKWarehouseStocktakeEntity entity: source) {
            TsmKWarehouseStocktakeDto dto = new TsmKWarehouseStocktakeDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseStocktakeDto> map(Page<TsmKWarehouseStocktakeEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStocktakeDto> rtn = new ArrayList<>();
        for (TsmKWarehouseStocktakeEntity entity: source) {
            TsmKWarehouseStocktakeDto dto = new TsmKWarehouseStocktakeDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseStocktakeEntity> mapReversed(List<TsmKWarehouseStocktakeDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStocktakeEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseStocktakeDto dto: source) {
            TsmKWarehouseStocktakeEntity entity = new TsmKWarehouseStocktakeEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseStocktakeEntity> mapReversed(Page<TsmKWarehouseStocktakeDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStocktakeEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseStocktakeDto dto: source) {
            TsmKWarehouseStocktakeEntity entity = new TsmKWarehouseStocktakeEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}