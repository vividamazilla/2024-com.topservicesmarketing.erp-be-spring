package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDealDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantDealEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKMerchantDealRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantDealService;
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
public class TsmKMerchantDealServiceImpl implements TsmKMerchantDealService {

    @Autowired
    private TsmKMerchantDealRepository repository;

    @Override
    public TsmKMerchantDealDto save(TsmKMerchantDealDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantDealEntity entity = new TsmKMerchantDealEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantDealDto remove(Integer id) {
        Optional<TsmKMerchantDealEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKMerchantDealDto dto = new TsmKMerchantDealDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantDealDto remove(String reference) {
        TsmKMerchantDealEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantDealDto dto = new TsmKMerchantDealDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantDealDto remove(TsmKMerchantDealDto dto) {
        TsmKMerchantDealEntity entity = new TsmKMerchantDealEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantDealDto find(String reference) {
        TsmKMerchantDealEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKMerchantDealDto dto = new TsmKMerchantDealDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantDealDto find(Integer id) {
        Optional<TsmKMerchantDealEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKMerchantDealDto dto = new TsmKMerchantDealDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKMerchantDealDto> save(List<TsmKMerchantDealDto> dto) {
        List<TsmKMerchantDealEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantDealDto> remove(List<TsmKMerchantDealDto> dto) {
        for (TsmKMerchantDealDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKMerchantDealEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantDealDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKMerchantDealDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKMerchantDealDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKMerchantDealDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size) {
        TsmKMerchantEntity entity = new TsmKMerchantEntity();
        new ModelMapper().map(merchant, entity);
        return map(repository.findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKMerchantDealDto> findByExampleOrderByIdDesc(TsmKMerchantDealDto tsmKMerchantDealDto, Integer page, Integer size) {
        TsmKMerchantDealEntity entity = new TsmKMerchantDealEntity();
        new ModelMapper().map(tsmKMerchantDealDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKMerchantDealDto> findByExampleOrderByIdDesc(TsmKMerchantDealDto tsmKMerchantDealDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKMerchantDealEntity entity = new TsmKMerchantDealEntity();
        new ModelMapper().map(tsmKMerchantDealDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKMerchantDealDto> map(List<TsmKMerchantDealEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantDealDto> rtn = new ArrayList<>();
        for (TsmKMerchantDealEntity entity: source) {
            TsmKMerchantDealDto dto = new TsmKMerchantDealDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantDealDto> map(Page<TsmKMerchantDealEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantDealDto> rtn = new ArrayList<>();
        for (TsmKMerchantDealEntity entity: source) {
            TsmKMerchantDealDto dto = new TsmKMerchantDealDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKMerchantDealEntity> mapReversed(List<TsmKMerchantDealDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantDealEntity> rtn = new ArrayList<>();
        for (TsmKMerchantDealDto dto: source) {
            TsmKMerchantDealEntity entity = new TsmKMerchantDealEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantDealEntity> mapReversed(Page<TsmKMerchantDealDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantDealEntity> rtn = new ArrayList<>();
        for (TsmKMerchantDealDto dto: source) {
            TsmKMerchantDealEntity entity = new TsmKMerchantDealEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}