package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantStorePhotoDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantStorePhotoEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKMerchantStorePhotoRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantStorePhotoService;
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
public class TsmKMerchantStorePhotoServiceImpl implements TsmKMerchantStorePhotoService {

    @Autowired
    private TsmKMerchantStorePhotoRepository repository;

    @Override
    public TsmKMerchantStorePhotoDto save(TsmKMerchantStorePhotoDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantStorePhotoEntity entity = new TsmKMerchantStorePhotoEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantStorePhotoDto remove(Integer id) {
        Optional<TsmKMerchantStorePhotoEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKMerchantStorePhotoDto dto = new TsmKMerchantStorePhotoDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantStorePhotoDto remove(String reference) {
        TsmKMerchantStorePhotoEntity entity = repository.findByReference(reference);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantStorePhotoDto dto = new TsmKMerchantStorePhotoDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantStorePhotoDto remove(TsmKMerchantStorePhotoDto dto) {
        TsmKMerchantStorePhotoEntity entity = new TsmKMerchantStorePhotoEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantStorePhotoDto find(String reference) {
        TsmKMerchantStorePhotoEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKMerchantStorePhotoDto dto = new TsmKMerchantStorePhotoDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantStorePhotoDto find(Integer id) {
        Optional<TsmKMerchantStorePhotoEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKMerchantStorePhotoDto dto = new TsmKMerchantStorePhotoDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKMerchantStorePhotoDto> save(List<TsmKMerchantStorePhotoDto> dto) {
        List<TsmKMerchantStorePhotoEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantStorePhotoDto> remove(List<TsmKMerchantStorePhotoDto> dto) {
        for (TsmKMerchantStorePhotoDto i:dto) {
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKMerchantStorePhotoEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantStorePhotoDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKMerchantStorePhotoDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKMerchantStorePhotoDto> findAllByPurgedIsNullOrderByIdDesc(Integer page, Integer size) {
        return map(repository.findAllByPurgedIsNullOrderByIdDesc(new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKMerchantStorePhotoDto> findByExampleOrderByIdDesc(TsmKMerchantStorePhotoDto tsmKMerchantStorePhotoDto, Integer page, Integer size) {
        TsmKMerchantStorePhotoEntity entity = new TsmKMerchantStorePhotoEntity();
        new ModelMapper().map(tsmKMerchantStorePhotoDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKMerchantStorePhotoDto> findByExampleOrderByIdDesc(TsmKMerchantStorePhotoDto tsmKMerchantStorePhotoDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKMerchantStorePhotoEntity entity = new TsmKMerchantStorePhotoEntity();
        new ModelMapper().map(tsmKMerchantStorePhotoDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKMerchantStorePhotoDto> map(List<TsmKMerchantStorePhotoEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantStorePhotoDto> rtn = new ArrayList<>();
        for (TsmKMerchantStorePhotoEntity entity: source) {
            TsmKMerchantStorePhotoDto dto = new TsmKMerchantStorePhotoDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantStorePhotoDto> map(Page<TsmKMerchantStorePhotoEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantStorePhotoDto> rtn = new ArrayList<>();
        for (TsmKMerchantStorePhotoEntity entity: source) {
            TsmKMerchantStorePhotoDto dto = new TsmKMerchantStorePhotoDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKMerchantStorePhotoEntity> mapReversed(List<TsmKMerchantStorePhotoDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantStorePhotoEntity> rtn = new ArrayList<>();
        for (TsmKMerchantStorePhotoDto dto: source) {
            TsmKMerchantStorePhotoEntity entity = new TsmKMerchantStorePhotoEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantStorePhotoEntity> mapReversed(Page<TsmKMerchantStorePhotoDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantStorePhotoEntity> rtn = new ArrayList<>();
        for (TsmKMerchantStorePhotoDto dto: source) {
            TsmKMerchantStorePhotoEntity entity = new TsmKMerchantStorePhotoEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}