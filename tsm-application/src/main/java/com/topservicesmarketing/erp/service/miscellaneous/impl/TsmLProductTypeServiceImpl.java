package com.topservicesmarketing.erp.service.miscellaneous.impl;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductTypeDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductTypeEntity;
import com.topservicesmarketing.erp.repository.miscellaneous.TsmLProductTypeRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLProductTypeService;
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
public class TsmLProductTypeServiceImpl implements TsmLProductTypeService {

    @Autowired
    private TsmLProductTypeRepository repository;

    @Override
    public TsmLProductTypeDto save(TsmLProductTypeDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmLProductTypeEntity entity = new TsmLProductTypeEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLProductTypeDto remove(Integer id) {
      Optional<TsmLProductTypeEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmLProductTypeDto dto = new TsmLProductTypeDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLProductTypeDto remove(String reference) {
      TsmLProductTypeEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmLProductTypeDto dto = new TsmLProductTypeDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLProductTypeDto remove(TsmLProductTypeDto dto) {
      TsmLProductTypeEntity entity = new TsmLProductTypeEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLProductTypeDto find(String reference) {
      TsmLProductTypeEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmLProductTypeDto dto = new TsmLProductTypeDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLProductTypeDto find(Integer id) {
      Optional<TsmLProductTypeEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmLProductTypeDto dto = new TsmLProductTypeDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmLProductTypeDto> save(List<TsmLProductTypeDto> dto) {
      List<TsmLProductTypeEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLProductTypeDto> remove(List<TsmLProductTypeDto> dto) {
      for (TsmLProductTypeDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmLProductTypeEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLProductTypeDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmLProductTypeDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmLProductTypeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active));
    }

    @Override
    public Page<TsmLProductTypeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmLProductTypeDto> findByExampleOrderByIdDesc(TsmLProductTypeDto tsmLProductTypeDto, Integer page, Integer size) {
      TsmLProductTypeEntity entity = new TsmLProductTypeEntity();
      new ModelMapper().map(tsmLProductTypeDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmLProductTypeDto> findByExampleOrderByIdDesc(TsmLProductTypeDto tsmLProductTypeDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmLProductTypeEntity entity = new TsmLProductTypeEntity();
      new ModelMapper().map(tsmLProductTypeDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmLProductTypeDto> map(List<TsmLProductTypeEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLProductTypeDto> rtn = new ArrayList<>();
      for (TsmLProductTypeEntity entity: source) {
          TsmLProductTypeDto dto = new TsmLProductTypeDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmLProductTypeDto> map(Page<TsmLProductTypeEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLProductTypeDto> rtn = new ArrayList<>();
      for (TsmLProductTypeEntity entity: source) {
          TsmLProductTypeDto dto = new TsmLProductTypeDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmLProductTypeEntity> mapReversed(List<TsmLProductTypeDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLProductTypeEntity> rtn = new ArrayList<>();
      for (TsmLProductTypeDto dto: source) {
          TsmLProductTypeEntity entity = new TsmLProductTypeEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmLProductTypeEntity> mapReversed(Page<TsmLProductTypeDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLProductTypeEntity> rtn = new ArrayList<>();
      for (TsmLProductTypeDto dto: source) {
          TsmLProductTypeEntity entity = new TsmLProductTypeEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}