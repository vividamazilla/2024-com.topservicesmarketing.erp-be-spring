package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseLocatorDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseShipmentDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKWarehouseShipmentLineDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseLocatorEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseShipmentEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKWarehouseShipmentLineEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKWarehouseShipmentLineRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKWarehouseShipmentLineService;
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
public class TsmKWarehouseShipmentLineServiceImpl implements TsmKWarehouseShipmentLineService {

    @Autowired
    private TsmKWarehouseShipmentLineRepository repository;

    @Override
    public TsmKWarehouseShipmentLineDto save(TsmKWarehouseShipmentLineDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseShipmentLineEntity entity = new TsmKWarehouseShipmentLineEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseShipmentLineDto remove(Integer id) {
        Optional<TsmKWarehouseShipmentLineEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKWarehouseShipmentLineDto dto = new TsmKWarehouseShipmentLineDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseShipmentLineDto remove(String reference) {
        TsmKWarehouseShipmentLineEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKWarehouseShipmentLineDto dto = new TsmKWarehouseShipmentLineDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseShipmentLineDto remove(TsmKWarehouseShipmentLineDto dto) {
        TsmKWarehouseShipmentLineEntity entity = new TsmKWarehouseShipmentLineEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKWarehouseShipmentLineDto find(String reference) {
        TsmKWarehouseShipmentLineEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKWarehouseShipmentLineDto dto = new TsmKWarehouseShipmentLineDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKWarehouseShipmentLineDto find(Integer id) {
        Optional<TsmKWarehouseShipmentLineEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKWarehouseShipmentLineDto dto = new TsmKWarehouseShipmentLineDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKWarehouseShipmentLineDto> save(List<TsmKWarehouseShipmentLineDto> dto) {
        List<TsmKWarehouseShipmentLineEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseShipmentLineDto> remove(List<TsmKWarehouseShipmentLineDto> dto) {
        for (TsmKWarehouseShipmentLineDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKWarehouseShipmentLineEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKWarehouseShipmentLineDto> findAllByShipment(TsmKWarehouseShipmentDto shipmentDto) {
        return map(repository.findAllByShipmentAndActiveOrderByIdDesc(shipmentDto.getId(), 1));
    }

    @Override
    public List<TsmKWarehouseShipmentLineDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKWarehouseShipmentLineDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKWarehouseShipmentLineDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseShipmentLineDto> findByShipmentActivePurgedIsNullOrderByIdDesc(TsmKWarehouseShipmentDto shipment, Integer active, Integer page, Integer size) {
        return map(repository.findAllByShipmentEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(shipment.getId(), active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseShipmentLineDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size) {
        TsmKProductEntity entity = new TsmKProductEntity();
        new ModelMapper().map(product, entity);
        return map(repository.findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseShipmentLineDto> findByLocatorActivePurgedIsNullOrderByIdDesc(TsmKWarehouseLocatorDto locator, Integer active, Integer page, Integer size) {
        TsmKWarehouseLocatorEntity entity = new TsmKWarehouseLocatorEntity();
        new ModelMapper().map(locator, entity);
        return map(repository.findAllByLocatorEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKWarehouseShipmentLineDto> findByExampleOrderByIdDesc(TsmKWarehouseShipmentLineDto tsmKWarehouseShipmentLineDto, Integer page, Integer size) {
        TsmKWarehouseShipmentLineEntity entity = new TsmKWarehouseShipmentLineEntity();
        new ModelMapper().map(tsmKWarehouseShipmentLineDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKWarehouseShipmentLineDto> findByExampleOrderByIdDesc(TsmKWarehouseShipmentLineDto tsmKWarehouseShipmentLineDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKWarehouseShipmentLineEntity entity = new TsmKWarehouseShipmentLineEntity();
        new ModelMapper().map(tsmKWarehouseShipmentLineDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKWarehouseShipmentLineDto> map(List<TsmKWarehouseShipmentLineEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseShipmentLineDto> rtn = new ArrayList<>();
        for (TsmKWarehouseShipmentLineEntity entity: source) {
            TsmKWarehouseShipmentLineDto dto = new TsmKWarehouseShipmentLineDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseShipmentLineDto> map(Page<TsmKWarehouseShipmentLineEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseShipmentLineDto> rtn = new ArrayList<>();
        for (TsmKWarehouseShipmentLineEntity entity: source) {
            TsmKWarehouseShipmentLineDto dto = new TsmKWarehouseShipmentLineDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKWarehouseShipmentLineEntity> mapReversed(List<TsmKWarehouseShipmentLineDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseShipmentLineEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseShipmentLineDto dto: source) {
            TsmKWarehouseShipmentLineEntity entity = new TsmKWarehouseShipmentLineEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKWarehouseShipmentLineEntity> mapReversed(Page<TsmKWarehouseShipmentLineDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKWarehouseShipmentLineEntity> rtn = new ArrayList<>();
        for (TsmKWarehouseShipmentLineDto dto: source) {
            TsmKWarehouseShipmentLineEntity entity = new TsmKWarehouseShipmentLineEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}