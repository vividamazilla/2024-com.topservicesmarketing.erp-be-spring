package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKCartDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCartEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKCartRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKCartService;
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
public class TsmKCartServiceImpl implements TsmKCartService {

    @Autowired
    private TsmKCartRepository repository;

    @Override
    public TsmKCartDto save(TsmKCartDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKCartEntity entity = new TsmKCartEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCartDto remove(Integer id) {
        Optional<TsmKCartEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKCartDto dto = new TsmKCartDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCartDto remove(String reference) {
        TsmKCartEntity entity = repository.findByReference(reference);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKCartDto dto = new TsmKCartDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCartDto remove(TsmKCartDto dto) {
        TsmKCartEntity entity = new TsmKCartEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCartDto find(String reference) {
        TsmKCartEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKCartDto dto = new TsmKCartDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCartDto find(Integer id) {
        Optional<TsmKCartEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKCartDto dto = new TsmKCartDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKCartDto> save(List<TsmKCartDto> dto) {
        List<TsmKCartEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCartDto> remove(List<TsmKCartDto> dto) {
        for (TsmKCartDto i:dto) {
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKCartEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCartDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKCartDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKCartDto> findAllByPurgedIsNullOrderByIdDesc(Integer page, Integer size) {
        return map(repository.findAllByPurgedIsNullOrderByIdDesc(new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKCartDto> findByExampleOrderByIdDesc(TsmKCartDto tsmKCartDto, Integer page, Integer size) {
        TsmKCartEntity entity = new TsmKCartEntity();
        new ModelMapper().map(tsmKCartDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKCartDto> findByExampleOrderByIdDesc(TsmKCartDto tsmKCartDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKCartEntity entity = new TsmKCartEntity();
        new ModelMapper().map(tsmKCartDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKCartDto> map(List<TsmKCartEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCartDto> rtn = new ArrayList<>();
        for (TsmKCartEntity entity: source) {
            TsmKCartDto dto = new TsmKCartDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKCartDto> map(Page<TsmKCartEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCartDto> rtn = new ArrayList<>();
        for (TsmKCartEntity entity: source) {
            TsmKCartDto dto = new TsmKCartDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKCartEntity> mapReversed(List<TsmKCartDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCartEntity> rtn = new ArrayList<>();
        for (TsmKCartDto dto: source) {
            TsmKCartEntity entity = new TsmKCartEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKCartEntity> mapReversed(Page<TsmKCartDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCartEntity> rtn = new ArrayList<>();
        for (TsmKCartDto dto: source) {
            TsmKCartEntity entity = new TsmKCartEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}