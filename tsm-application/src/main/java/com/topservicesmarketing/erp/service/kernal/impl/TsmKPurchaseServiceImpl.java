package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKPurchaseDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKPurchaseEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKPurchaseRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKPurchaseService;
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
public class TsmKPurchaseServiceImpl implements TsmKPurchaseService {

    @Autowired
    private TsmKPurchaseRepository repository;

    @Override
    public TsmKPurchaseDto save(TsmKPurchaseDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKPurchaseEntity entity = new TsmKPurchaseEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKPurchaseDto remove(Integer id) {
        Optional<TsmKPurchaseEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKPurchaseDto dto = new TsmKPurchaseDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKPurchaseDto remove(String reference) {
        TsmKPurchaseEntity entity = repository.findByReference(reference);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKPurchaseDto dto = new TsmKPurchaseDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKPurchaseDto remove(TsmKPurchaseDto dto) {
        TsmKPurchaseEntity entity = new TsmKPurchaseEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKPurchaseDto find(String reference) {
        TsmKPurchaseEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKPurchaseDto dto = new TsmKPurchaseDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKPurchaseDto find(Integer id) {
        Optional<TsmKPurchaseEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKPurchaseDto dto = new TsmKPurchaseDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKPurchaseDto> save(List<TsmKPurchaseDto> dto) {
        List<TsmKPurchaseEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKPurchaseDto> remove(List<TsmKPurchaseDto> dto) {
        for (TsmKPurchaseDto i:dto) {
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKPurchaseEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKPurchaseDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKPurchaseDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKPurchaseDto> findAllByPurgedIsNullOrderByIdDesc(Integer page, Integer size) {
        return map(repository.findAllByPurgedIsNullOrderByIdDesc(new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKPurchaseDto> findByExampleOrderByIdDesc(TsmKPurchaseDto tsmKPurchaseDto, Integer page, Integer size) {
        TsmKPurchaseEntity entity = new TsmKPurchaseEntity();
        new ModelMapper().map(tsmKPurchaseDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKPurchaseDto> findByExampleOrderByIdDesc(TsmKPurchaseDto tsmKPurchaseDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKPurchaseEntity entity = new TsmKPurchaseEntity();
        new ModelMapper().map(tsmKPurchaseDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKPurchaseDto> map(List<TsmKPurchaseEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKPurchaseDto> rtn = new ArrayList<>();
        for (TsmKPurchaseEntity entity: source) {
            TsmKPurchaseDto dto = new TsmKPurchaseDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKPurchaseDto> map(Page<TsmKPurchaseEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKPurchaseDto> rtn = new ArrayList<>();
        for (TsmKPurchaseEntity entity: source) {
            TsmKPurchaseDto dto = new TsmKPurchaseDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKPurchaseEntity> mapReversed(List<TsmKPurchaseDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKPurchaseEntity> rtn = new ArrayList<>();
        for (TsmKPurchaseDto dto: source) {
            TsmKPurchaseEntity entity = new TsmKPurchaseEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKPurchaseEntity> mapReversed(Page<TsmKPurchaseDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKPurchaseEntity> rtn = new ArrayList<>();
        for (TsmKPurchaseDto dto: source) {
            TsmKPurchaseEntity entity = new TsmKPurchaseEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}