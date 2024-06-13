package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantStoreEnquiryDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreEnquiryEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKMerchantStoreEnquiryRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantStoreEnquiryService;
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
public class TsmKMerchantStoreEnquiryServiceImpl implements TsmKMerchantStoreEnquiryService {

    @Autowired
    private TsmKMerchantStoreEnquiryRepository repository;

    @Override
    public TsmKMerchantStoreEnquiryDto save(TsmKMerchantStoreEnquiryDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantStoreEnquiryDto remove(Integer id) {
        Optional<TsmKStoreEnquiryEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKMerchantStoreEnquiryDto dto = new TsmKMerchantStoreEnquiryDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantStoreEnquiryDto remove(String reference) {
        TsmKStoreEnquiryEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantStoreEnquiryDto dto = new TsmKMerchantStoreEnquiryDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantStoreEnquiryDto remove(TsmKMerchantStoreEnquiryDto dto) {
        TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantStoreEnquiryDto find(String reference) {
        TsmKStoreEnquiryEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKMerchantStoreEnquiryDto dto = new TsmKMerchantStoreEnquiryDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantStoreEnquiryDto find(Integer id) {
        Optional<TsmKStoreEnquiryEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKMerchantStoreEnquiryDto dto = new TsmKMerchantStoreEnquiryDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKMerchantStoreEnquiryDto> save(List<TsmKMerchantStoreEnquiryDto> dto) {
        List<TsmKStoreEnquiryEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantStoreEnquiryDto> remove(List<TsmKMerchantStoreEnquiryDto> dto) {
        for (TsmKMerchantStoreEnquiryDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKStoreEnquiryEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantStoreEnquiryDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKMerchantStoreEnquiryDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKMerchantStoreEnquiryDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKMerchantStoreEnquiryDto> findByExampleOrderByIdDesc(TsmKMerchantStoreEnquiryDto tsmKMerchantStoreEnquiryDto, Integer page, Integer size) {
        TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
        new ModelMapper().map(tsmKMerchantStoreEnquiryDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKMerchantStoreEnquiryDto> findByExampleOrderByIdDesc(TsmKMerchantStoreEnquiryDto tsmKMerchantStoreEnquiryDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
        new ModelMapper().map(tsmKMerchantStoreEnquiryDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKMerchantStoreEnquiryDto> map(List<TsmKStoreEnquiryEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantStoreEnquiryDto> rtn = new ArrayList<>();
        for (TsmKStoreEnquiryEntity entity: source) {
            TsmKMerchantStoreEnquiryDto dto = new TsmKMerchantStoreEnquiryDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantStoreEnquiryDto> map(Page<TsmKStoreEnquiryEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantStoreEnquiryDto> rtn = new ArrayList<>();
        for (TsmKStoreEnquiryEntity entity: source) {
            TsmKMerchantStoreEnquiryDto dto = new TsmKMerchantStoreEnquiryDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKStoreEnquiryEntity> mapReversed(List<TsmKMerchantStoreEnquiryDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreEnquiryEntity> rtn = new ArrayList<>();
        for (TsmKMerchantStoreEnquiryDto dto: source) {
            TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKStoreEnquiryEntity> mapReversed(Page<TsmKMerchantStoreEnquiryDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreEnquiryEntity> rtn = new ArrayList<>();
        for (TsmKMerchantStoreEnquiryDto dto: source) {
            TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}