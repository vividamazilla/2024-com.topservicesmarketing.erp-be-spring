package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKMerchantDealAttachmentDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantDealAttachmentEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKMerchantDealAttachmentRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantDealAttachmentService;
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
public class TsmKMerchantDealAttachmentServiceImpl implements TsmKMerchantDealAttachmentService {

    @Autowired
    private TsmKMerchantDealAttachmentRepository repository;

    @Override
    public TsmKMerchantDealAttachmentDto save(TsmKMerchantDealAttachmentDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantDealAttachmentEntity entity = new TsmKMerchantDealAttachmentEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantDealAttachmentDto remove(Integer id) {
        Optional<TsmKMerchantDealAttachmentEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKMerchantDealAttachmentDto dto = new TsmKMerchantDealAttachmentDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantDealAttachmentDto remove(String reference) {
        TsmKMerchantDealAttachmentEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantDealAttachmentDto dto = new TsmKMerchantDealAttachmentDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantDealAttachmentDto remove(TsmKMerchantDealAttachmentDto dto) {
        TsmKMerchantDealAttachmentEntity entity = new TsmKMerchantDealAttachmentEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantDealAttachmentDto find(String reference) {
        TsmKMerchantDealAttachmentEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKMerchantDealAttachmentDto dto = new TsmKMerchantDealAttachmentDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantDealAttachmentDto find(Integer id) {
        Optional<TsmKMerchantDealAttachmentEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKMerchantDealAttachmentDto dto = new TsmKMerchantDealAttachmentDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKMerchantDealAttachmentDto> save(List<TsmKMerchantDealAttachmentDto> dto) {
        List<TsmKMerchantDealAttachmentEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantDealAttachmentDto> remove(List<TsmKMerchantDealAttachmentDto> dto) {
        for (TsmKMerchantDealAttachmentDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKMerchantDealAttachmentEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantDealAttachmentDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKMerchantDealAttachmentDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKMerchantDealAttachmentDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKMerchantDealAttachmentDto> findByExampleOrderByIdDesc(TsmKMerchantDealAttachmentDto tsmKMerchantDealAttachmentDto, Integer page, Integer size) {
        TsmKMerchantDealAttachmentEntity entity = new TsmKMerchantDealAttachmentEntity();
        new ModelMapper().map(tsmKMerchantDealAttachmentDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKMerchantDealAttachmentDto> findByExampleOrderByIdDesc(TsmKMerchantDealAttachmentDto tsmKMerchantDealAttachmentDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKMerchantDealAttachmentEntity entity = new TsmKMerchantDealAttachmentEntity();
        new ModelMapper().map(tsmKMerchantDealAttachmentDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKMerchantDealAttachmentDto> map(List<TsmKMerchantDealAttachmentEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantDealAttachmentDto> rtn = new ArrayList<>();
        for (TsmKMerchantDealAttachmentEntity entity: source) {
            TsmKMerchantDealAttachmentDto dto = new TsmKMerchantDealAttachmentDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantDealAttachmentDto> map(Page<TsmKMerchantDealAttachmentEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantDealAttachmentDto> rtn = new ArrayList<>();
        for (TsmKMerchantDealAttachmentEntity entity: source) {
            TsmKMerchantDealAttachmentDto dto = new TsmKMerchantDealAttachmentDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKMerchantDealAttachmentEntity> mapReversed(List<TsmKMerchantDealAttachmentDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantDealAttachmentEntity> rtn = new ArrayList<>();
        for (TsmKMerchantDealAttachmentDto dto: source) {
            TsmKMerchantDealAttachmentEntity entity = new TsmKMerchantDealAttachmentEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantDealAttachmentEntity> mapReversed(Page<TsmKMerchantDealAttachmentDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantDealAttachmentEntity> rtn = new ArrayList<>();
        for (TsmKMerchantDealAttachmentDto dto: source) {
            TsmKMerchantDealAttachmentEntity entity = new TsmKMerchantDealAttachmentEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}