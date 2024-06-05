package com.topservicesmarketing.erp.service.miscellaneous.impl;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLMerchantStoreGradeDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLMerchantStoreGradeEntity;
import com.topservicesmarketing.erp.repository.miscellaneous.TsmLMerchantStoreGradeRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLMerchantStoreGradeService;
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
public class TsmLMerchantStoreGradeServiceImpl implements TsmLMerchantStoreGradeService {

    @Autowired
    private TsmLMerchantStoreGradeRepository repository;

    @Override
    public TsmLMerchantStoreGradeDto save(TsmLMerchantStoreGradeDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmLMerchantStoreGradeEntity entity = new TsmLMerchantStoreGradeEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmLMerchantStoreGradeDto remove(Integer id) {
        Optional<TsmLMerchantStoreGradeEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmLMerchantStoreGradeDto dto = new TsmLMerchantStoreGradeDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmLMerchantStoreGradeDto remove(String reference) {
        TsmLMerchantStoreGradeEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmLMerchantStoreGradeDto dto = new TsmLMerchantStoreGradeDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmLMerchantStoreGradeDto remove(TsmLMerchantStoreGradeDto dto) {
        TsmLMerchantStoreGradeEntity entity = new TsmLMerchantStoreGradeEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmLMerchantStoreGradeDto find(String reference) {
        TsmLMerchantStoreGradeEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmLMerchantStoreGradeDto dto = new TsmLMerchantStoreGradeDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmLMerchantStoreGradeDto find(Integer id) {
        Optional<TsmLMerchantStoreGradeEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmLMerchantStoreGradeDto dto = new TsmLMerchantStoreGradeDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmLMerchantStoreGradeDto> save(List<TsmLMerchantStoreGradeDto> dto) {
        List<TsmLMerchantStoreGradeEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLMerchantStoreGradeDto> remove(List<TsmLMerchantStoreGradeDto> dto) {
        for (TsmLMerchantStoreGradeDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmLMerchantStoreGradeEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLMerchantStoreGradeDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmLMerchantStoreGradeDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmLMerchantStoreGradeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmLMerchantStoreGradeDto> findByExampleOrderByIdDesc(TsmLMerchantStoreGradeDto tsmLMerchantStoreGradeDto, Integer page, Integer size) {
        TsmLMerchantStoreGradeEntity entity = new TsmLMerchantStoreGradeEntity();
        new ModelMapper().map(tsmLMerchantStoreGradeDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmLMerchantStoreGradeDto> findByExampleOrderByIdDesc(TsmLMerchantStoreGradeDto tsmLMerchantStoreGradeDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmLMerchantStoreGradeEntity entity = new TsmLMerchantStoreGradeEntity();
        new ModelMapper().map(tsmLMerchantStoreGradeDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmLMerchantStoreGradeDto> map(List<TsmLMerchantStoreGradeEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmLMerchantStoreGradeDto> rtn = new ArrayList<>();
        for (TsmLMerchantStoreGradeEntity entity: source) {
            TsmLMerchantStoreGradeDto dto = new TsmLMerchantStoreGradeDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmLMerchantStoreGradeDto> map(Page<TsmLMerchantStoreGradeEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmLMerchantStoreGradeDto> rtn = new ArrayList<>();
        for (TsmLMerchantStoreGradeEntity entity: source) {
            TsmLMerchantStoreGradeDto dto = new TsmLMerchantStoreGradeDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmLMerchantStoreGradeEntity> mapReversed(List<TsmLMerchantStoreGradeDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmLMerchantStoreGradeEntity> rtn = new ArrayList<>();
        for (TsmLMerchantStoreGradeDto dto: source) {
            TsmLMerchantStoreGradeEntity entity = new TsmLMerchantStoreGradeEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmLMerchantStoreGradeEntity> mapReversed(Page<TsmLMerchantStoreGradeDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmLMerchantStoreGradeEntity> rtn = new ArrayList<>();
        for (TsmLMerchantStoreGradeDto dto: source) {
            TsmLMerchantStoreGradeEntity entity = new TsmLMerchantStoreGradeEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}