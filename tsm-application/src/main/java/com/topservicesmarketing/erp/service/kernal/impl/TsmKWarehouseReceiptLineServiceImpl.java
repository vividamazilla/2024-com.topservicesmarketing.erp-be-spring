package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseReceiptDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseReceiptLineDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseReceiptLineEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseReceiptLineRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseReceiptLineService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Created by Tree.Yip on 19/06/2024 19:21:10.
 */
@Service
public class TsmKWarehouseReceiptLineServiceImpl implements TsmKWarehouseReceiptLineService {

    @Autowired
    private TsmKWarehouseReceiptLineRepository repository;

    @Override
    public TsmKWarehouseReceiptLineDto save(TsmKWarehouseReceiptLineDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseReceiptLineEntity entity = new TsmKWarehouseReceiptLineEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseReceiptLineDto remove(Integer id) {
        Optional<TsmKWarehouseReceiptLineEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseReceiptLineDto dto = new TsmKWarehouseReceiptLineDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseReceiptLineDto remove(String reference) {
        TsmKWarehouseReceiptLineEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseReceiptLineDto dto = new TsmKWarehouseReceiptLineDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseReceiptLineDto remove(TsmKWarehouseReceiptLineDto dto) {
        TsmKWarehouseReceiptLineEntity entity = new TsmKWarehouseReceiptLineEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseReceiptLineDto find(String reference) {
        TsmKWarehouseReceiptLineEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseReceiptLineDto dto = new TsmKWarehouseReceiptLineDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseReceiptLineDto find(Integer id) {
        Optional<TsmKWarehouseReceiptLineEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseReceiptLineDto dto = new TsmKWarehouseReceiptLineDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseReceiptLineDto> save(List<TsmKWarehouseReceiptLineDto> dto) {
        List<TsmKWarehouseReceiptLineEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseReceiptLineDto> remove(List<TsmKWarehouseReceiptLineDto> dto) {
        for (TsmKWarehouseReceiptLineDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseReceiptLineEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseReceiptLineDto> findAllByReceipt(TsmKWarehouseReceiptDto receipt) {
        return map(repository.findAllByReceiptEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(receipt.getId(), 1));
    }

    @Override
    public List<TsmKWarehouseReceiptLineDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseReceiptLineDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKWarehouseReceiptLineDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseReceiptLineDto> findByReceiptActivePurgedIsNullOrderByIdDesc(TsmKWarehouseReceiptDto receipt, Integer active, Integer page, Integer size) {
        return map(repository.findAllByReceiptEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(receipt.getId(), active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseReceiptLineDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size) {
        TsmKProductEntity entity = new TsmKProductEntity();
        new ModelMapper().map(product, entity);
        return map(repository.findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseReceiptLineDto> findByLocatorActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locator, Integer active, Integer page, Integer size) {
        TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
        new ModelMapper().map(locator, entity);
        return map(repository.findAllByLocatorEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseReceiptLineDto> findByExampleOrderByIdDesc(TsmKWarehouseReceiptLineDto tsmKWarehouseReceiptLineDto, Integer page, Integer size) {
        TsmKWarehouseReceiptLineEntity entity = new TsmKWarehouseReceiptLineEntity();
        new ModelMapper().map(tsmKWarehouseReceiptLineDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseReceiptLineDto> findByExampleOrderByIdDesc(TsmKWarehouseReceiptLineDto tsmKWarehouseReceiptLineDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseReceiptLineEntity entity = new TsmKWarehouseReceiptLineEntity();
        new ModelMapper().map(tsmKWarehouseReceiptLineDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseReceiptLineDto> map(List<TsmKWarehouseReceiptLineEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseReceiptLineDto> rtn = new ArrayList<>();
        for (TsmKWarehouseReceiptLineEntity entity: source) {
            TsmKWarehouseReceiptLineDto dto = new TsmKWarehouseReceiptLineDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseReceiptLineDto> map(Page<TsmKWarehouseReceiptLineEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseReceiptLineDto> rtn = new ArrayList<>();
        for (TsmKWarehouseReceiptLineEntity entity: source) {
            TsmKWarehouseReceiptLineDto dto = new TsmKWarehouseReceiptLineDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseReceiptLineEntity> mapReversed(List<TsmKWarehouseReceiptLineDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseReceiptLineEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseReceiptLineDto dto: source) {
            TsmKWarehouseReceiptLineEntity entity = new TsmKWarehouseReceiptLineEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseReceiptLineEntity> mapReversed(Page<TsmKWarehouseReceiptLineDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseReceiptLineEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseReceiptLineDto dto: source) {
            TsmKWarehouseReceiptLineEntity entity = new TsmKWarehouseReceiptLineEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}