package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseStocktakeDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseStocktakeLineDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStocktakeEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseStocktakeLineEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseStocktakeLineRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseStocktakeLineService;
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
public class TsmKWarehouseStocktakeLineServiceImpl implements TsmKWarehouseStocktakeLineService {

    @Autowired
    private TsmKWarehouseStocktakeLineRepository repository;

    @Override
    public TsmKWarehouseStocktakeLineDto save(TsmKWarehouseStocktakeLineDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseStocktakeLineEntity entity = new TsmKWarehouseStocktakeLineEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseStocktakeLineDto remove(Integer id) {
        Optional<TsmKWarehouseStocktakeLineEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseStocktakeLineDto dto = new TsmKWarehouseStocktakeLineDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseStocktakeLineDto remove(String reference) {
        TsmKWarehouseStocktakeLineEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseStocktakeLineDto dto = new TsmKWarehouseStocktakeLineDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseStocktakeLineDto remove(TsmKWarehouseStocktakeLineDto dto) {
        TsmKWarehouseStocktakeLineEntity entity = new TsmKWarehouseStocktakeLineEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseStocktakeLineDto find(String reference) {
        TsmKWarehouseStocktakeLineEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseStocktakeLineDto dto = new TsmKWarehouseStocktakeLineDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseStocktakeLineDto find(Integer id) {
        Optional<TsmKWarehouseStocktakeLineEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseStocktakeLineDto dto = new TsmKWarehouseStocktakeLineDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseStocktakeLineDto> save(List<TsmKWarehouseStocktakeLineDto> dto) {
        List<TsmKWarehouseStocktakeLineEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseStocktakeLineDto> remove(List<TsmKWarehouseStocktakeLineDto> dto) {
        for (TsmKWarehouseStocktakeLineDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseStocktakeLineEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseStocktakeLineDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseStocktakeLineDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmKWarehouseStocktakeLineDto> findByStocktakeOrderByIdDesc(TsmKWarehouseStocktakeDto stocktakeDto) {
        return map(repository.findAllByStocktakeAndActiveEqualsOrderByIdDesc(stocktakeDto.getId(), 1));
    }

    @Override
    public Page<TsmKWarehouseStocktakeLineDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseStocktakeLineDto> findByStocktakeActivePurgedIsNullOrderByIdDesc(TsmKWarehouseStocktakeDto stocktake, Integer active, Integer page, Integer size) {
        return map(repository.findAllByStocktakeEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(stocktake.getId(), active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseStocktakeLineDto> findByLocatorActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locator, Integer active, Integer page, Integer size) {
        TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
        new ModelMapper().map(locator, entity);
        return map(repository.findAllByLocatorEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseStocktakeLineDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size) {
        TsmKProductEntity entity = new TsmKProductEntity();
        new ModelMapper().map(product, entity);
        return map(repository.findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseStocktakeLineDto> findByExampleOrderByIdDesc(TsmKWarehouseStocktakeLineDto tsmKWarehouseStocktakeLineDto, Integer page, Integer size) {
        TsmKWarehouseStocktakeLineEntity entity = new TsmKWarehouseStocktakeLineEntity();
        new ModelMapper().map(tsmKWarehouseStocktakeLineDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseStocktakeLineDto> findByExampleOrderByIdDesc(TsmKWarehouseStocktakeLineDto tsmKWarehouseStocktakeLineDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseStocktakeLineEntity entity = new TsmKWarehouseStocktakeLineEntity();
        new ModelMapper().map(tsmKWarehouseStocktakeLineDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseStocktakeLineDto> map(List<TsmKWarehouseStocktakeLineEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStocktakeLineDto> rtn = new ArrayList<>();
        for (TsmKWarehouseStocktakeLineEntity entity: source) {
            TsmKWarehouseStocktakeLineDto dto = new TsmKWarehouseStocktakeLineDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseStocktakeLineDto> map(Page<TsmKWarehouseStocktakeLineEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStocktakeLineDto> rtn = new ArrayList<>();
        for (TsmKWarehouseStocktakeLineEntity entity: source) {
            TsmKWarehouseStocktakeLineDto dto = new TsmKWarehouseStocktakeLineDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseStocktakeLineEntity> mapReversed(List<TsmKWarehouseStocktakeLineDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStocktakeLineEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseStocktakeLineDto dto: source) {
            TsmKWarehouseStocktakeLineEntity entity = new TsmKWarehouseStocktakeLineEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseStocktakeLineEntity> mapReversed(Page<TsmKWarehouseStocktakeLineDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseStocktakeLineEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseStocktakeLineDto dto: source) {
            TsmKWarehouseStocktakeLineEntity entity = new TsmKWarehouseStocktakeLineEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}