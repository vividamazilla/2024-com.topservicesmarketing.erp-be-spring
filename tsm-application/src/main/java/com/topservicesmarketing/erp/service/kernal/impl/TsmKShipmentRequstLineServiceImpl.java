package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductTypeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKShipmentRequstLineEntity;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductTypeEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKShipmentRequstLineRepository;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKShipmentRequestEntity;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKShipmentRequstLineService;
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
public class TsmKShipmentRequstLineServiceImpl implements TsmKShipmentRequstLineService {

    @Autowired
    private TsmKShipmentRequstLineRepository repository;

    @Override
    public TsmKShipmentRequstLineDto save(TsmKShipmentRequstLineDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKShipmentRequstLineEntity entity = new TsmKShipmentRequstLineEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKShipmentRequstLineDto remove(Integer id) {
        Optional<TsmKShipmentRequstLineEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
//            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKShipmentRequstLineDto dto = new TsmKShipmentRequstLineDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKShipmentRequstLineDto remove(String reference) {
        TsmKShipmentRequstLineEntity entity = repository.findByReference(reference);
//        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKShipmentRequstLineDto dto = new TsmKShipmentRequstLineDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKShipmentRequstLineDto remove(TsmKShipmentRequstLineDto dto) {
        TsmKShipmentRequstLineEntity entity = new TsmKShipmentRequstLineEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
//        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKShipmentRequstLineDto find(String reference) {
        TsmKShipmentRequstLineEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKShipmentRequstLineDto dto = new TsmKShipmentRequstLineDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKShipmentRequstLineDto find(Integer id) {
        Optional<TsmKShipmentRequstLineEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKShipmentRequstLineDto dto = new TsmKShipmentRequstLineDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKShipmentRequstLineDto> save(List<TsmKShipmentRequstLineDto> dto) {
        List<TsmKShipmentRequstLineEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKShipmentRequstLineDto> remove(List<TsmKShipmentRequstLineDto> dto) {
        for (TsmKShipmentRequstLineDto i:dto) {
//            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKShipmentRequstLineEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKShipmentRequstLineDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKShipmentRequstLineDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

//    @Override
//    public Page<TsmKShipmentRequstLineDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
//        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
//    }
//
//      @Override
//    public Page<TsmKShipmentRequstLineDto> findByShipmentRequestActivePurgedIsNullOrderByIdDesc(TsmKShipmentRequestDto shipmentRequest, Integer active, Integer page, Integer size) {
//        TsmKShipmentRequestEntity entity = new TsmKShipmentRequestEntity();
//        new ModelMapper().map(shipmentRequest, entity);
//        return map(repository.findAllByShipmentRequestEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//      @Override
//    public Page<TsmKShipmentRequstLineDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size) {
//        TsmKProductEntity entity = new TsmKProductEntity();
//        new ModelMapper().map(product, entity);
//        return map(repository.findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }
//
//      @Override
//    public Page<TsmKShipmentRequstLineDto> findByProductTypeActivePurgedIsNullOrderByIdDesc(TsmLProductTypeDto productType, Integer active, Integer page, Integer size) {
//        TsmLProductTypeEntity entity = new TsmLProductTypeEntity();
//        new ModelMapper().map(productType, entity);
//        return map(repository.findAllByProductTypeEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }

      @Override
    public Page<TsmKShipmentRequstLineDto> findByExampleOrderByIdDesc(TsmKShipmentRequstLineDto tsmKShipmentRequstLineDto, Integer page, Integer size) {
        TsmKShipmentRequstLineEntity entity = new TsmKShipmentRequstLineEntity();
        new ModelMapper().map(tsmKShipmentRequstLineDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKShipmentRequstLineDto> findByExampleOrderByIdDesc(TsmKShipmentRequstLineDto tsmKShipmentRequstLineDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKShipmentRequstLineEntity entity = new TsmKShipmentRequstLineEntity();
        new ModelMapper().map(tsmKShipmentRequstLineDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKShipmentRequstLineDto> map(List<TsmKShipmentRequstLineEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentRequstLineDto> rtn = new ArrayList<>();
        for (TsmKShipmentRequstLineEntity entity: source) {
            TsmKShipmentRequstLineDto dto = new TsmKShipmentRequstLineDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKShipmentRequstLineDto> map(Page<TsmKShipmentRequstLineEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentRequstLineDto> rtn = new ArrayList<>();
        for (TsmKShipmentRequstLineEntity entity: source) {
            TsmKShipmentRequstLineDto dto = new TsmKShipmentRequstLineDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKShipmentRequstLineEntity> mapReversed(List<TsmKShipmentRequstLineDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentRequstLineEntity> rtn = new ArrayList<>();
        for (TsmKShipmentRequstLineDto dto: source) {
            TsmKShipmentRequstLineEntity entity = new TsmKShipmentRequstLineEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKShipmentRequstLineEntity> mapReversed(Page<TsmKShipmentRequstLineDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKShipmentRequstLineEntity> rtn = new ArrayList<>();
        for (TsmKShipmentRequstLineDto dto: source) {
            TsmKShipmentRequstLineEntity entity = new TsmKShipmentRequstLineEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}