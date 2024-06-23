package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKClientDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseReceiptDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseReceiptEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseReceiptRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseReceiptService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Created by Tree.Yip on 19/06/2024 19:21:10.
 */
@Service
public class TsmKWarehouseReceiptServiceImpl implements TsmKWarehouseReceiptService {

    @Autowired
    private TsmKWarehouseReceiptRepository repository;

    @Override
    public TsmKWarehouseReceiptDto save(TsmKWarehouseReceiptDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseReceiptEntity entity = new TsmKWarehouseReceiptEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseReceiptDto remove(Integer id) {
        Optional<TsmKWarehouseReceiptEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseReceiptDto dto = new TsmKWarehouseReceiptDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseReceiptDto remove(String reference) {
        TsmKWarehouseReceiptEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseReceiptDto dto = new TsmKWarehouseReceiptDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseReceiptDto remove(TsmKWarehouseReceiptDto dto) {
        TsmKWarehouseReceiptEntity entity = new TsmKWarehouseReceiptEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseReceiptDto find(String reference) {
        TsmKWarehouseReceiptEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseReceiptDto dto = new TsmKWarehouseReceiptDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseReceiptDto find(Integer id) {
        Optional<TsmKWarehouseReceiptEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseReceiptDto dto = new TsmKWarehouseReceiptDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseReceiptDto> save(List<TsmKWarehouseReceiptDto> dto) {
        List<TsmKWarehouseReceiptEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseReceiptDto> remove(List<TsmKWarehouseReceiptDto> dto) {
        for (TsmKWarehouseReceiptDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseReceiptEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseReceiptDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseReceiptDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmKWarehouseReceiptDto> findAllByDocumentNumberClient_NameReceiptDateBetween(TsmKWarehouseReceiptDto tsmKWarehouseReceiptDto, String dateFrom, String dateTo) throws ParseException {
        if (dateFrom == null || dateFrom.length() == 0) dateFrom = "1970-01-01";
        if (dateTo == null || dateTo.length() == 0) dateTo = "2099-12-31";
        String param1 = tsmKWarehouseReceiptDto.getDocumentNumber();
        param1 = param1 != null ? param1 : "";
        String param2 = tsmKWarehouseReceiptDto.getClient_Name();
        param2 = param2 != null ? param2 : "";
        return map(repository.findAllByDocumentNumberContainsIgnoreCaseAndClient_NameContainsIgnoreCaseAndReceiptDateBetweenAndActiveEqualsOrderByIdDesc(
                param1, param2,
                new Date(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00").getTime()),
                new Date(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 00:00:00").getTime()), 1));
    }

    @Override
    public Page<TsmKWarehouseReceiptDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseReceiptDto> findByClientActivePurgedIsNullOrderByIdDesc(TsmKClientDto client, Integer active, Integer page, Integer size) {
        TsmKClientEntity entity = new TsmKClientEntity();
        new ModelMapper().map(client, entity);
        return map(repository.findAllByClientEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseReceiptDto> findByExampleOrderByIdDesc(TsmKWarehouseReceiptDto tsmKWarehouseReceiptDto, Integer page, Integer size) {
        TsmKWarehouseReceiptEntity entity = new TsmKWarehouseReceiptEntity();
        new ModelMapper().map(tsmKWarehouseReceiptDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseReceiptDto> findByExampleOrderByIdDesc(TsmKWarehouseReceiptDto tsmKWarehouseReceiptDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseReceiptEntity entity = new TsmKWarehouseReceiptEntity();
        new ModelMapper().map(tsmKWarehouseReceiptDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseReceiptDto> map(List<TsmKWarehouseReceiptEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseReceiptDto> rtn = new ArrayList<>();
        for (TsmKWarehouseReceiptEntity entity: source) {
            TsmKWarehouseReceiptDto dto = new TsmKWarehouseReceiptDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseReceiptDto> map(Page<TsmKWarehouseReceiptEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseReceiptDto> rtn = new ArrayList<>();
        for (TsmKWarehouseReceiptEntity entity: source) {
            TsmKWarehouseReceiptDto dto = new TsmKWarehouseReceiptDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseReceiptEntity> mapReversed(List<TsmKWarehouseReceiptDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseReceiptEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseReceiptDto dto: source) {
            TsmKWarehouseReceiptEntity entity = new TsmKWarehouseReceiptEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseReceiptEntity> mapReversed(Page<TsmKWarehouseReceiptDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseReceiptEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseReceiptDto dto: source) {
            TsmKWarehouseReceiptEntity entity = new TsmKWarehouseReceiptEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}