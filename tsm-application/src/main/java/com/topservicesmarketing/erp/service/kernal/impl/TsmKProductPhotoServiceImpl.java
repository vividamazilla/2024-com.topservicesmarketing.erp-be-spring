package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductPhotoDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductPhotoEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKProductPhotoRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKProductPhotoService;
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
public class TsmKProductPhotoServiceImpl implements TsmKProductPhotoService {

    @Autowired
    private TsmKProductPhotoRepository repository;

    @Override
    public TsmKProductPhotoDto save(TsmKProductPhotoDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKProductPhotoEntity entity = new TsmKProductPhotoEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKProductPhotoDto remove(Integer id) {
        Optional<TsmKProductPhotoEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKProductPhotoDto dto = new TsmKProductPhotoDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKProductPhotoDto remove(String reference) {
        TsmKProductPhotoEntity entity = repository.findByReference(reference);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKProductPhotoDto dto = new TsmKProductPhotoDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKProductPhotoDto remove(TsmKProductPhotoDto dto) {
        TsmKProductPhotoEntity entity = new TsmKProductPhotoEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKProductPhotoDto find(String reference) {
        TsmKProductPhotoEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKProductPhotoDto dto = new TsmKProductPhotoDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKProductPhotoDto find(Integer id) {
        Optional<TsmKProductPhotoEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKProductPhotoDto dto = new TsmKProductPhotoDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKProductPhotoDto> save(List<TsmKProductPhotoDto> dto) {
        List<TsmKProductPhotoEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKProductPhotoDto> remove(List<TsmKProductPhotoDto> dto) {
        for (TsmKProductPhotoDto i:dto) {
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKProductPhotoEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKProductPhotoDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKProductPhotoDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKProductPhotoDto> findAllByPurgedIsNullOrderByIdDesc(Integer page, Integer size) {
        return map(repository.findAllByPurgedIsNullOrderByIdDesc( new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKProductPhotoDto> findByExampleOrderByIdDesc(TsmKProductPhotoDto tsmKProductPhotoDto, Integer page, Integer size) {
        TsmKProductPhotoEntity entity = new TsmKProductPhotoEntity();
        new ModelMapper().map(tsmKProductPhotoDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKProductPhotoDto> findByExampleOrderByIdDesc(TsmKProductPhotoDto tsmKProductPhotoDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKProductPhotoEntity entity = new TsmKProductPhotoEntity();
        new ModelMapper().map(tsmKProductPhotoDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKProductPhotoDto> map(List<TsmKProductPhotoEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKProductPhotoDto> rtn = new ArrayList<>();
        for (TsmKProductPhotoEntity entity: source) {
            TsmKProductPhotoDto dto = new TsmKProductPhotoDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKProductPhotoDto> map(Page<TsmKProductPhotoEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKProductPhotoDto> rtn = new ArrayList<>();
        for (TsmKProductPhotoEntity entity: source) {
            TsmKProductPhotoDto dto = new TsmKProductPhotoDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKProductPhotoEntity> mapReversed(List<TsmKProductPhotoDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKProductPhotoEntity> rtn = new ArrayList<>();
        for (TsmKProductPhotoDto dto: source) {
            TsmKProductPhotoEntity entity = new TsmKProductPhotoEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKProductPhotoEntity> mapReversed(Page<TsmKProductPhotoDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKProductPhotoEntity> rtn = new ArrayList<>();
        for (TsmKProductPhotoDto dto: source) {
            TsmKProductPhotoEntity entity = new TsmKProductPhotoEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}