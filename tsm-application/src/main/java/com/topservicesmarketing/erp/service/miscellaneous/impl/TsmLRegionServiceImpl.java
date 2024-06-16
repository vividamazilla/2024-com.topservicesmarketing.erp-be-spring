package com.topservicesmarketing.erp.service.miscellaneous.impl;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLRegionDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLRegionEntity;
import com.topservicesmarketing.erp.repository.miscellaneous.TsmLRegionRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLRegionService;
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
public class TsmLRegionServiceImpl implements TsmLRegionService {

    @Autowired
    private TsmLRegionRepository repository;

    @Override
    public TsmLRegionDto save(TsmLRegionDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmLRegionEntity entity = new TsmLRegionEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLRegionDto remove(Integer id) {
      Optional<TsmLRegionEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmLRegionDto dto = new TsmLRegionDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLRegionDto remove(String reference) {
      TsmLRegionEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmLRegionDto dto = new TsmLRegionDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLRegionDto remove(TsmLRegionDto dto) {
      TsmLRegionEntity entity = new TsmLRegionEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLRegionDto find(String reference) {
      TsmLRegionEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmLRegionDto dto = new TsmLRegionDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLRegionDto find(Integer id) {
      Optional<TsmLRegionEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmLRegionDto dto = new TsmLRegionDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmLRegionDto> save(List<TsmLRegionDto> dto) {
      List<TsmLRegionEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLRegionDto> remove(List<TsmLRegionDto> dto) {
      for (TsmLRegionDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmLRegionEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLRegionDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmLRegionDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmLRegionDto> findByActivePurgedIsNullOrderByIdDesc(Integer active) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active));
    }

    @Override
    public Page<TsmLRegionDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmLRegionDto> findByExampleOrderByIdDesc(TsmLRegionDto tsmLRegionDto, Integer page, Integer size) {
      TsmLRegionEntity entity = new TsmLRegionEntity();
      new ModelMapper().map(tsmLRegionDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmLRegionDto> findByExampleOrderByIdDesc(TsmLRegionDto tsmLRegionDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmLRegionEntity entity = new TsmLRegionEntity();
      new ModelMapper().map(tsmLRegionDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmLRegionDto> map(List<TsmLRegionEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLRegionDto> rtn = new ArrayList<>();
      for (TsmLRegionEntity entity: source) {
          TsmLRegionDto dto = new TsmLRegionDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmLRegionDto> map(Page<TsmLRegionEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLRegionDto> rtn = new ArrayList<>();
      for (TsmLRegionEntity entity: source) {
          TsmLRegionDto dto = new TsmLRegionDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmLRegionEntity> mapReversed(List<TsmLRegionDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLRegionEntity> rtn = new ArrayList<>();
      for (TsmLRegionDto dto: source) {
          TsmLRegionEntity entity = new TsmLRegionEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmLRegionEntity> mapReversed(Page<TsmLRegionDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLRegionEntity> rtn = new ArrayList<>();
      for (TsmLRegionDto dto: source) {
          TsmLRegionEntity entity = new TsmLRegionEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}