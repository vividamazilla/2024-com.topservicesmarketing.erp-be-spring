package com.topservicesmarketing.erp.service.miscellaneous.impl;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLDeliverStatusDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLDeliverStatusEntity;
import com.topservicesmarketing.erp.repository.miscellaneous.TsmLDeliverStatusRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLDeliverStatusService;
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
public class TsmLDeliverStatusServiceImpl implements TsmLDeliverStatusService {

    @Autowired
    private TsmLDeliverStatusRepository repository;

    @Override
    public TsmLDeliverStatusDto save(TsmLDeliverStatusDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmLDeliverStatusEntity entity = new TsmLDeliverStatusEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLDeliverStatusDto remove(Integer id) {
      Optional<TsmLDeliverStatusEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmLDeliverStatusDto dto = new TsmLDeliverStatusDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLDeliverStatusDto remove(String reference) {
      TsmLDeliverStatusEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmLDeliverStatusDto dto = new TsmLDeliverStatusDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLDeliverStatusDto remove(TsmLDeliverStatusDto dto) {
      TsmLDeliverStatusEntity entity = new TsmLDeliverStatusEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLDeliverStatusDto find(String reference) {
      TsmLDeliverStatusEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmLDeliverStatusDto dto = new TsmLDeliverStatusDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLDeliverStatusDto find(Integer id) {
      Optional<TsmLDeliverStatusEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmLDeliverStatusDto dto = new TsmLDeliverStatusDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmLDeliverStatusDto> save(List<TsmLDeliverStatusDto> dto) {
      List<TsmLDeliverStatusEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLDeliverStatusDto> remove(List<TsmLDeliverStatusDto> dto) {
      for (TsmLDeliverStatusDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmLDeliverStatusEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLDeliverStatusDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmLDeliverStatusDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmLDeliverStatusDto> findByActivePurgedIsNullOrderByIdDesc(Integer active) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active));
    }

    @Override
    public Page<TsmLDeliverStatusDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmLDeliverStatusDto> findByExampleOrderByIdDesc(TsmLDeliverStatusDto tsmLDeliverStatusDto, Integer page, Integer size) {
      TsmLDeliverStatusEntity entity = new TsmLDeliverStatusEntity();
      new ModelMapper().map(tsmLDeliverStatusDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmLDeliverStatusDto> findByExampleOrderByIdDesc(TsmLDeliverStatusDto tsmLDeliverStatusDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmLDeliverStatusEntity entity = new TsmLDeliverStatusEntity();
      new ModelMapper().map(tsmLDeliverStatusDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmLDeliverStatusDto> map(List<TsmLDeliverStatusEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLDeliverStatusDto> rtn = new ArrayList<>();
      for (TsmLDeliverStatusEntity entity: source) {
          TsmLDeliverStatusDto dto = new TsmLDeliverStatusDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmLDeliverStatusDto> map(Page<TsmLDeliverStatusEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLDeliverStatusDto> rtn = new ArrayList<>();
      for (TsmLDeliverStatusEntity entity: source) {
          TsmLDeliverStatusDto dto = new TsmLDeliverStatusDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmLDeliverStatusEntity> mapReversed(List<TsmLDeliverStatusDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLDeliverStatusEntity> rtn = new ArrayList<>();
      for (TsmLDeliverStatusDto dto: source) {
          TsmLDeliverStatusEntity entity = new TsmLDeliverStatusEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmLDeliverStatusEntity> mapReversed(Page<TsmLDeliverStatusDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLDeliverStatusEntity> rtn = new ArrayList<>();
      for (TsmLDeliverStatusDto dto: source) {
          TsmLDeliverStatusEntity entity = new TsmLDeliverStatusEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}