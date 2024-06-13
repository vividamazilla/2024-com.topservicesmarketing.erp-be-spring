package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKClientRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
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

/**
 * Created by Tree.Yip on 11/06/2024 08:45:59.
 */
@Service
public class TsmKClientServiceImpl implements TsmKClientService {

    @Autowired
    private TsmKClientRepository repository;

    @Override
    public TsmKClientDto save(TsmKClientDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKClientEntity entity = new TsmKClientEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKClientDto remove(Integer id) {
        Optional<TsmKClientEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKClientDto dto = new TsmKClientDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKClientDto remove(String reference) {
        TsmKClientEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKClientDto dto = new TsmKClientDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKClientDto remove(TsmKClientDto dto) {
        TsmKClientEntity entity = new TsmKClientEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKClientDto find(String reference) {
        TsmKClientEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKClientDto dto = new TsmKClientDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKClientDto find(Integer id) {
        Optional<TsmKClientEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKClientDto dto = new TsmKClientDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKClientDto> save(List<TsmKClientDto> dto) {
        List<TsmKClientEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKClientDto> remove(List<TsmKClientDto> dto) {
        for (TsmKClientDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKClientEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKClientDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKClientDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKClientDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKClientDto> findBySalesFollowUpActivePurgedIsNullOrderByIdDesc(TsmKUserDto salesFollowUp, Integer active, Integer page, Integer size) {
        TsmKUserEntity entity = new TsmKUserEntity();
        new ModelMapper().map(salesFollowUp, entity);
        return map(repository.findAllBySalesFollowUpEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKClientDto> findByExampleOrderByIdDesc(TsmKClientDto tsmKClientDto, Integer page, Integer size) {
        TsmKClientEntity entity = new TsmKClientEntity();
        new ModelMapper().map(tsmKClientDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKClientDto> findByExampleOrderByIdDesc(TsmKClientDto tsmKClientDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKClientEntity entity = new TsmKClientEntity();
        new ModelMapper().map(tsmKClientDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKClientDto> map(List<TsmKClientEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKClientDto> rtn = new ArrayList<>();
        for (TsmKClientEntity entity: source) {
            TsmKClientDto dto = new TsmKClientDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKClientDto> map(Page<TsmKClientEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKClientDto> rtn = new ArrayList<>();
        for (TsmKClientEntity entity: source) {
            TsmKClientDto dto = new TsmKClientDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKClientEntity> mapReversed(List<TsmKClientDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKClientEntity> rtn = new ArrayList<>();
        for (TsmKClientDto dto: source) {
            TsmKClientEntity entity = new TsmKClientEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKClientEntity> mapReversed(Page<TsmKClientDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKClientEntity> rtn = new ArrayList<>();
        for (TsmKClientDto dto: source) {
            TsmKClientEntity entity = new TsmKClientEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}