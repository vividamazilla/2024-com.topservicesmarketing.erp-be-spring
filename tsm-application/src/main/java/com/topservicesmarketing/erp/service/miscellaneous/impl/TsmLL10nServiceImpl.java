package com.topservicesmarketing.erp.service.miscellaneous.impl;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLL10nDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLL10nEntity;
import com.topservicesmarketing.erp.repository.miscellaneous.TsmLL10nRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLL10nService;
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
public class TsmLL10nServiceImpl implements TsmLL10nService {

    @Autowired
    private TsmLL10nRepository repository;

    @Override
    public TsmLL10nDto save(TsmLL10nDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmLL10nEntity entity = new TsmLL10nEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmLL10nDto remove(Integer id) {
        Optional<TsmLL10nEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
//            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmLL10nDto dto = new TsmLL10nDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmLL10nDto remove(String reference) {
        TsmLL10nEntity entity = repository.findByReference(reference);
//        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmLL10nDto dto = new TsmLL10nDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmLL10nDto remove(TsmLL10nDto dto) {
        TsmLL10nEntity entity = new TsmLL10nEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
//        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmLL10nDto find(String reference) {
        TsmLL10nEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmLL10nDto dto = new TsmLL10nDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmLL10nDto find(Integer id) {
        Optional<TsmLL10nEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmLL10nDto dto = new TsmLL10nDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmLL10nDto> save(List<TsmLL10nDto> dto) {
        List<TsmLL10nEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLL10nDto> remove(List<TsmLL10nDto> dto) {
        for (TsmLL10nDto i:dto) {
//            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmLL10nEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLL10nDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmLL10nDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

//    @Override
//    public Page<TsmLL10nDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
//        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
//    }

    @Override
    public Page<TsmLL10nDto> findByExampleOrderByIdDesc(TsmLL10nDto tsmLL10nDto, Integer page, Integer size) {
        TsmLL10nEntity entity = new TsmLL10nEntity();
        new ModelMapper().map(tsmLL10nDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmLL10nDto> findByExampleOrderByIdDesc(TsmLL10nDto tsmLL10nDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmLL10nEntity entity = new TsmLL10nEntity();
        new ModelMapper().map(tsmLL10nDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmLL10nDto> map(List<TsmLL10nEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmLL10nDto> rtn = new ArrayList<>();
        for (TsmLL10nEntity entity: source) {
            TsmLL10nDto dto = new TsmLL10nDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmLL10nDto> map(Page<TsmLL10nEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmLL10nDto> rtn = new ArrayList<>();
        for (TsmLL10nEntity entity: source) {
            TsmLL10nDto dto = new TsmLL10nDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmLL10nEntity> mapReversed(List<TsmLL10nDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmLL10nEntity> rtn = new ArrayList<>();
        for (TsmLL10nDto dto: source) {
            TsmLL10nEntity entity = new TsmLL10nEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmLL10nEntity> mapReversed(Page<TsmLL10nDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmLL10nEntity> rtn = new ArrayList<>();
        for (TsmLL10nDto dto: source) {
            TsmLL10nEntity entity = new TsmLL10nEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}