package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKStoreEnquiryRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKStoreEnquiryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:45:59.
 */
@Service
public class TsmKStoreEnquiryServiceImpl implements TsmKStoreEnquiryService {

    @Autowired
    private TsmKStoreEnquiryRepository repository;

    @Override
    public TsmKStoreEnquiryDto save(TsmKStoreEnquiryDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStoreEnquiryDto remove(Integer id) {
        Optional<TsmKStoreEnquiryEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKStoreEnquiryDto dto = new TsmKStoreEnquiryDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKStoreEnquiryDto remove(String reference) {
        TsmKStoreEnquiryEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKStoreEnquiryDto dto = new TsmKStoreEnquiryDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStoreEnquiryDto remove(TsmKStoreEnquiryDto dto) {
        TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStoreEnquiryDto find(String reference) {
        TsmKStoreEnquiryEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKStoreEnquiryDto dto = new TsmKStoreEnquiryDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKStoreEnquiryDto find(Integer id) {
        Optional<TsmKStoreEnquiryEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKStoreEnquiryDto dto = new TsmKStoreEnquiryDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKStoreEnquiryDto> save(List<TsmKStoreEnquiryDto> dto) {
        List<TsmKStoreEnquiryEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStoreEnquiryDto> remove(List<TsmKStoreEnquiryDto> dto) {
        for (TsmKStoreEnquiryDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKStoreEnquiryEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStoreEnquiryDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKStoreEnquiryDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKStoreEnquiryDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreEnquiryDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer active, Integer page, Integer size) {
        TsmKUserEntity entity = new TsmKUserEntity();
        new ModelMapper().map(user, entity);
        return map(repository.findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreEnquiryDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size) {
        TsmKMerchantEntity entity = new TsmKMerchantEntity();
        new ModelMapper().map(merchant, entity);
        return map(repository.findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreEnquiryDto> findByStoreActivePurgedIsNullOrderByIdDesc(TsmKStoreDto store, Integer active, Integer page, Integer size) {
        TsmKStoreEntity entity = new TsmKStoreEntity();
        new ModelMapper().map(store, entity);
        return map(repository.findAllByStoreEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreEnquiryDto> findByExampleOrderByIdDesc(TsmKStoreEnquiryDto tsmKStoreEnquiryDto, Integer page, Integer size) {
        TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
        new ModelMapper().map(tsmKStoreEnquiryDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKStoreEnquiryDto> findByExampleOrderByIdDesc(TsmKStoreEnquiryDto tsmKStoreEnquiryDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
        new ModelMapper().map(tsmKStoreEnquiryDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKStoreEnquiryDto> map(List<TsmKStoreEnquiryEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreEnquiryDto> rtn = new ArrayList<>();
        for (TsmKStoreEnquiryEntity entity: source) {
            TsmKStoreEnquiryDto dto = new TsmKStoreEnquiryDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKStoreEnquiryDto> map(Page<TsmKStoreEnquiryEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreEnquiryDto> rtn = new ArrayList<>();
        for (TsmKStoreEnquiryEntity entity: source) {
            TsmKStoreEnquiryDto dto = new TsmKStoreEnquiryDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKStoreEnquiryEntity> mapReversed(List<TsmKStoreEnquiryDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreEnquiryEntity> rtn = new ArrayList<>();
        for (TsmKStoreEnquiryDto dto: source) {
            TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKStoreEnquiryEntity> mapReversed(Page<TsmKStoreEnquiryDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreEnquiryEntity> rtn = new ArrayList<>();
        for (TsmKStoreEnquiryDto dto: source) {
            TsmKStoreEnquiryEntity entity = new TsmKStoreEnquiryEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}