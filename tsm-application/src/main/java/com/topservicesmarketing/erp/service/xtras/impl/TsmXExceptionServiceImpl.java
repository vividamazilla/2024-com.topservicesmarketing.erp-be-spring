package com.topservicesmarketing.erp.service.xtras.impl;

import com.topservicesmarketing.erp.dto.xtras.TsmXExceptionDto;
import com.topservicesmarketing.erp.jpa.entity.xtras.TsmXExceptionEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXExceptionRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.xtras.TsmXExceptionService;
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
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
@Service
public class TsmXExceptionServiceImpl implements TsmXExceptionService {

    @Autowired
    private TsmXExceptionRepository repository;

    @Override
    public TsmXExceptionDto save(TsmXExceptionDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmXExceptionEntity entity = new TsmXExceptionEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmXExceptionDto remove(Integer id) {
        Optional<TsmXExceptionEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
//            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmXExceptionDto dto = new TsmXExceptionDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmXExceptionDto remove(String reference) {
        TsmXExceptionEntity entity = repository.findByReference(reference);
//        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmXExceptionDto dto = new TsmXExceptionDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmXExceptionDto remove(TsmXExceptionDto dto) {
        TsmXExceptionEntity entity = new TsmXExceptionEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
//        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmXExceptionDto find(String reference) {
        TsmXExceptionEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmXExceptionDto dto = new TsmXExceptionDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmXExceptionDto find(Integer id) {
        Optional<TsmXExceptionEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmXExceptionDto dto = new TsmXExceptionDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmXExceptionDto> save(List<TsmXExceptionDto> dto) {
        List<TsmXExceptionEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmXExceptionDto> remove(List<TsmXExceptionDto> dto) {
        for (TsmXExceptionDto i:dto) {
//            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmXExceptionEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmXExceptionDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmXExceptionDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

//    @Override
//    public Page<TsmXExceptionDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
//        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
//    }

    @Override
    public Page<TsmXExceptionDto> findByExampleOrderByIdDesc(TsmXExceptionDto tsmXExceptionDto, Integer page, Integer size) {
        TsmXExceptionEntity entity = new TsmXExceptionEntity();
        new ModelMapper().map(tsmXExceptionDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmXExceptionDto> findByExampleOrderByIdDesc(TsmXExceptionDto tsmXExceptionDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmXExceptionEntity entity = new TsmXExceptionEntity();
        new ModelMapper().map(tsmXExceptionDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmXExceptionDto> map(List<TsmXExceptionEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmXExceptionDto> rtn = new ArrayList<>();
        for (TsmXExceptionEntity entity: source) {
            TsmXExceptionDto dto = new TsmXExceptionDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmXExceptionDto> map(Page<TsmXExceptionEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmXExceptionDto> rtn = new ArrayList<>();
        for (TsmXExceptionEntity entity: source) {
            TsmXExceptionDto dto = new TsmXExceptionDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmXExceptionEntity> mapReversed(List<TsmXExceptionDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmXExceptionEntity> rtn = new ArrayList<>();
        for (TsmXExceptionDto dto: source) {
            TsmXExceptionEntity entity = new TsmXExceptionEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmXExceptionEntity> mapReversed(Page<TsmXExceptionDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmXExceptionEntity> rtn = new ArrayList<>();
        for (TsmXExceptionDto dto: source) {
            TsmXExceptionEntity entity = new TsmXExceptionEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}
