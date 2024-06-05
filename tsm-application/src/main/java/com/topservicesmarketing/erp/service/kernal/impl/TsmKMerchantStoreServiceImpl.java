package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantStoreDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantStoreEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKMerchantStoreRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantStoreService;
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
public class TsmKMerchantStoreServiceImpl implements TsmKMerchantStoreService {

    @Autowired
    private TsmKMerchantStoreRepository repository;

    @Override
    public TsmKMerchantStoreDto save(TsmKMerchantStoreDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantStoreEntity entity = new TsmKMerchantStoreEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantStoreDto remove(Integer id) {
        Optional<TsmKMerchantStoreEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKMerchantStoreDto dto = new TsmKMerchantStoreDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantStoreDto remove(String reference) {
        TsmKMerchantStoreEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantStoreDto dto = new TsmKMerchantStoreDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantStoreDto remove(TsmKMerchantStoreDto dto) {
        TsmKMerchantStoreEntity entity = new TsmKMerchantStoreEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantStoreDto find(String reference) {
        TsmKMerchantStoreEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKMerchantStoreDto dto = new TsmKMerchantStoreDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantStoreDto find(Integer id) {
        Optional<TsmKMerchantStoreEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKMerchantStoreDto dto = new TsmKMerchantStoreDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKMerchantStoreDto> save(List<TsmKMerchantStoreDto> dto) {
        List<TsmKMerchantStoreEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantStoreDto> remove(List<TsmKMerchantStoreDto> dto) {
        for (TsmKMerchantStoreDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKMerchantStoreEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantStoreDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKMerchantStoreDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKMerchantStoreDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKMerchantStoreDto> findByExampleOrderByIdDesc(TsmKMerchantStoreDto tsmKMerchantStoreDto, Integer page, Integer size) {
        TsmKMerchantStoreEntity entity = new TsmKMerchantStoreEntity();
        new ModelMapper().map(tsmKMerchantStoreDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKMerchantStoreDto> findByExampleOrderByIdDesc(TsmKMerchantStoreDto tsmKMerchantStoreDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKMerchantStoreEntity entity = new TsmKMerchantStoreEntity();
        new ModelMapper().map(tsmKMerchantStoreDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKMerchantStoreDto> map(List<TsmKMerchantStoreEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantStoreDto> rtn = new ArrayList<>();
        for (TsmKMerchantStoreEntity entity: source) {
            TsmKMerchantStoreDto dto = new TsmKMerchantStoreDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantStoreDto> map(Page<TsmKMerchantStoreEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantStoreDto> rtn = new ArrayList<>();
        for (TsmKMerchantStoreEntity entity: source) {
            TsmKMerchantStoreDto dto = new TsmKMerchantStoreDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKMerchantStoreEntity> mapReversed(List<TsmKMerchantStoreDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantStoreEntity> rtn = new ArrayList<>();
        for (TsmKMerchantStoreDto dto: source) {
            TsmKMerchantStoreEntity entity = new TsmKMerchantStoreEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantStoreEntity> mapReversed(Page<TsmKMerchantStoreDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantStoreEntity> rtn = new ArrayList<>();
        for (TsmKMerchantStoreDto dto: source) {
            TsmKMerchantStoreEntity entity = new TsmKMerchantStoreEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}