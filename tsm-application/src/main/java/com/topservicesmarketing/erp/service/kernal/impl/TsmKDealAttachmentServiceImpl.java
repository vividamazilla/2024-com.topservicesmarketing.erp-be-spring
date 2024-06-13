package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKDealAttachmentDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDealDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKDealAttachmentEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantDealEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKDealAttachmentRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKDealAttachmentService;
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
public class TsmKDealAttachmentServiceImpl implements TsmKDealAttachmentService {

    @Autowired
    private TsmKDealAttachmentRepository repository;

    @Override
    public TsmKDealAttachmentDto save(TsmKDealAttachmentDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKDealAttachmentEntity entity = new TsmKDealAttachmentEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKDealAttachmentDto remove(Integer id) {
        Optional<TsmKDealAttachmentEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKDealAttachmentDto dto = new TsmKDealAttachmentDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKDealAttachmentDto remove(String reference) {
        TsmKDealAttachmentEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKDealAttachmentDto dto = new TsmKDealAttachmentDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKDealAttachmentDto remove(TsmKDealAttachmentDto dto) {
        TsmKDealAttachmentEntity entity = new TsmKDealAttachmentEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKDealAttachmentDto find(String reference) {
        TsmKDealAttachmentEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKDealAttachmentDto dto = new TsmKDealAttachmentDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKDealAttachmentDto find(Integer id) {
        Optional<TsmKDealAttachmentEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKDealAttachmentDto dto = new TsmKDealAttachmentDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKDealAttachmentDto> save(List<TsmKDealAttachmentDto> dto) {
        List<TsmKDealAttachmentEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKDealAttachmentDto> remove(List<TsmKDealAttachmentDto> dto) {
        for (TsmKDealAttachmentDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKDealAttachmentEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKDealAttachmentDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKDealAttachmentDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKDealAttachmentDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKDealAttachmentDto> findByDealActivePurgedIsNullOrderByIdDesc(TsmKMerchantDealDto deal, Integer active, Integer page, Integer size) {
        TsmKMerchantDealEntity entity = new TsmKMerchantDealEntity();
        new ModelMapper().map(deal, entity);
        return map(repository.findAllByDealEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKDealAttachmentDto> findByExampleOrderByIdDesc(TsmKDealAttachmentDto tsmKDealAttachmentDto, Integer page, Integer size) {
        TsmKDealAttachmentEntity entity = new TsmKDealAttachmentEntity();
        new ModelMapper().map(tsmKDealAttachmentDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKDealAttachmentDto> findByExampleOrderByIdDesc(TsmKDealAttachmentDto tsmKDealAttachmentDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKDealAttachmentEntity entity = new TsmKDealAttachmentEntity();
        new ModelMapper().map(tsmKDealAttachmentDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKDealAttachmentDto> map(List<TsmKDealAttachmentEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKDealAttachmentDto> rtn = new ArrayList<>();
        for (TsmKDealAttachmentEntity entity: source) {
            TsmKDealAttachmentDto dto = new TsmKDealAttachmentDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKDealAttachmentDto> map(Page<TsmKDealAttachmentEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKDealAttachmentDto> rtn = new ArrayList<>();
        for (TsmKDealAttachmentEntity entity: source) {
            TsmKDealAttachmentDto dto = new TsmKDealAttachmentDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKDealAttachmentEntity> mapReversed(List<TsmKDealAttachmentDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKDealAttachmentEntity> rtn = new ArrayList<>();
        for (TsmKDealAttachmentDto dto: source) {
            TsmKDealAttachmentEntity entity = new TsmKDealAttachmentEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKDealAttachmentEntity> mapReversed(Page<TsmKDealAttachmentDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKDealAttachmentEntity> rtn = new ArrayList<>();
        for (TsmKDealAttachmentDto dto: source) {
            TsmKDealAttachmentEntity entity = new TsmKDealAttachmentEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}