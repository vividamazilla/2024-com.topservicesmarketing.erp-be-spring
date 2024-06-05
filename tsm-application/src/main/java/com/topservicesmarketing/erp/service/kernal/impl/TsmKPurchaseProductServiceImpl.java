package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKPurchaseProductDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKPurchaseProductEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKPurchaseProductRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKPurchaseProductService;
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
public class TsmKPurchaseProductServiceImpl implements TsmKPurchaseProductService {

    @Autowired
    private TsmKPurchaseProductRepository repository;

    @Override
    public TsmKPurchaseProductDto save(TsmKPurchaseProductDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKPurchaseProductEntity entity = new TsmKPurchaseProductEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKPurchaseProductDto remove(Integer id) {
        Optional<TsmKPurchaseProductEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKPurchaseProductDto dto = new TsmKPurchaseProductDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKPurchaseProductDto remove(String reference) {
        TsmKPurchaseProductEntity entity = repository.findByReference(reference);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKPurchaseProductDto dto = new TsmKPurchaseProductDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKPurchaseProductDto remove(TsmKPurchaseProductDto dto) {
        TsmKPurchaseProductEntity entity = new TsmKPurchaseProductEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKPurchaseProductDto find(String reference) {
        TsmKPurchaseProductEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKPurchaseProductDto dto = new TsmKPurchaseProductDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKPurchaseProductDto find(Integer id) {
        Optional<TsmKPurchaseProductEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKPurchaseProductDto dto = new TsmKPurchaseProductDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKPurchaseProductDto> save(List<TsmKPurchaseProductDto> dto) {
        List<TsmKPurchaseProductEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKPurchaseProductDto> remove(List<TsmKPurchaseProductDto> dto) {
        for (TsmKPurchaseProductDto i:dto) {
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKPurchaseProductEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKPurchaseProductDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKPurchaseProductDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKPurchaseProductDto> findAllByPurgedIsNullOrderByIdDesc(Integer page, Integer size) {
        return map(repository.findAllByPurgedIsNullOrderByIdDesc(new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKPurchaseProductDto> findByExampleOrderByIdDesc(TsmKPurchaseProductDto tsmKPurchaseProductDto, Integer page, Integer size) {
        TsmKPurchaseProductEntity entity = new TsmKPurchaseProductEntity();
        new ModelMapper().map(tsmKPurchaseProductDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKPurchaseProductDto> findByExampleOrderByIdDesc(TsmKPurchaseProductDto tsmKPurchaseProductDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKPurchaseProductEntity entity = new TsmKPurchaseProductEntity();
        new ModelMapper().map(tsmKPurchaseProductDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKPurchaseProductDto> map(List<TsmKPurchaseProductEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKPurchaseProductDto> rtn = new ArrayList<>();
        for (TsmKPurchaseProductEntity entity: source) {
            TsmKPurchaseProductDto dto = new TsmKPurchaseProductDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKPurchaseProductDto> map(Page<TsmKPurchaseProductEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKPurchaseProductDto> rtn = new ArrayList<>();
        for (TsmKPurchaseProductEntity entity: source) {
            TsmKPurchaseProductDto dto = new TsmKPurchaseProductDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKPurchaseProductEntity> mapReversed(List<TsmKPurchaseProductDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKPurchaseProductEntity> rtn = new ArrayList<>();
        for (TsmKPurchaseProductDto dto: source) {
            TsmKPurchaseProductEntity entity = new TsmKPurchaseProductEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKPurchaseProductEntity> mapReversed(Page<TsmKPurchaseProductDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKPurchaseProductEntity> rtn = new ArrayList<>();
        for (TsmKPurchaseProductDto dto: source) {
            TsmKPurchaseProductEntity entity = new TsmKPurchaseProductEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}