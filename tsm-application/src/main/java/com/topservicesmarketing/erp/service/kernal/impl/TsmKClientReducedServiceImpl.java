package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKClientDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKClientReducedDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientReducedEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKUserEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKClientReducedRepository;

import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKClientReducedService;
import com.topservicesmarketing.erp.service.kernal.TsmKClientService;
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

@Service
public class TsmKClientReducedServiceImpl implements TsmKClientReducedService {

    @Autowired
    private TsmKClientReducedRepository repository;

    @Override
    public TsmKClientReducedDto save(TsmKClientReducedDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKClientReducedEntity entity = new TsmKClientReducedEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKClientReducedDto remove(Integer id) {
        Optional<TsmKClientReducedEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKClientReducedDto dto = new TsmKClientReducedDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKClientReducedDto remove(String reference) {
        TsmKClientReducedEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKClientReducedDto dto = new TsmKClientReducedDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKClientReducedDto remove(TsmKClientReducedDto dto) {
        TsmKClientReducedEntity entity = new TsmKClientReducedEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKClientReducedDto find(String reference) {
        TsmKClientReducedEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKClientReducedDto dto = new TsmKClientReducedDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKClientReducedDto find(Integer id) {
        Optional<TsmKClientReducedEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKClientReducedDto dto = new TsmKClientReducedDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKClientReducedDto> save(List<TsmKClientReducedDto> dto) {
        List<TsmKClientReducedEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKClientReducedDto> remove(List<TsmKClientReducedDto> dto) {
        for (TsmKClientReducedDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKClientReducedEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKClientReducedDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKClientReducedDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKClientReducedDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKClientReducedDto> findBySalesFollowUpActivePurgedIsNullOrderByIdDesc(Integer salesFollowUp, Integer active, Integer page, Integer size) {
//        TsmKUserEntity entity = new TsmKUserEntity();
//        new ModelMapper().map(salesFollowUp, entity);
//        return map(repository.findAllBySalesFollowUpEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
        return map(repository.findAllBySalesFollowUpEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(salesFollowUp, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKClientReducedDto> findByExampleOrderByIdDesc(TsmKClientReducedDto TsmKClientReducedDto, Integer page, Integer size) {
        TsmKClientReducedEntity entity = new TsmKClientReducedEntity();
        new ModelMapper().map(TsmKClientReducedDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKClientReducedDto> findByExampleOrderByIdDesc(TsmKClientReducedDto TsmKClientReducedDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKClientReducedEntity entity = new TsmKClientReducedEntity();
        new ModelMapper().map(TsmKClientReducedDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKClientReducedDto> map(List<TsmKClientReducedEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKClientReducedDto> rtn = new ArrayList<>();
        for (TsmKClientReducedEntity entity: source) {
            TsmKClientReducedDto dto = new TsmKClientReducedDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKClientReducedDto> map(Page<TsmKClientReducedEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKClientReducedDto> rtn = new ArrayList<>();
        for (TsmKClientReducedEntity entity: source) {
            TsmKClientReducedDto dto = new TsmKClientReducedDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKClientReducedEntity> mapReversed(List<TsmKClientReducedDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKClientReducedEntity> rtn = new ArrayList<>();
        for (TsmKClientReducedDto dto: source) {
            TsmKClientReducedEntity entity = new TsmKClientReducedEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKClientReducedEntity> mapReversed(Page<TsmKClientReducedDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKClientReducedEntity> rtn = new ArrayList<>();
        for (TsmKClientReducedDto dto: source) {
            TsmKClientReducedEntity entity = new TsmKClientReducedEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

}
