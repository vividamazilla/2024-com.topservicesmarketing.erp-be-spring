package com.topservicesmarketing.erp.service.miscellaneous.impl;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLPaymentStatusDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLPaymentStatusEntity;
import com.topservicesmarketing.erp.repository.miscellaneous.TsmLPaymentStatusRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLPaymentStatusService;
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
public class TsmLPaymentStatusServiceImpl implements TsmLPaymentStatusService {

    @Autowired
    private TsmLPaymentStatusRepository repository;

    @Override
    public TsmLPaymentStatusDto save(TsmLPaymentStatusDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmLPaymentStatusEntity entity = new TsmLPaymentStatusEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLPaymentStatusDto remove(Integer id) {
      Optional<TsmLPaymentStatusEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmLPaymentStatusDto dto = new TsmLPaymentStatusDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLPaymentStatusDto remove(String reference) {
      TsmLPaymentStatusEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmLPaymentStatusDto dto = new TsmLPaymentStatusDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLPaymentStatusDto remove(TsmLPaymentStatusDto dto) {
      TsmLPaymentStatusEntity entity = new TsmLPaymentStatusEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLPaymentStatusDto find(String reference) {
      TsmLPaymentStatusEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmLPaymentStatusDto dto = new TsmLPaymentStatusDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLPaymentStatusDto find(Integer id) {
      Optional<TsmLPaymentStatusEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmLPaymentStatusDto dto = new TsmLPaymentStatusDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmLPaymentStatusDto> save(List<TsmLPaymentStatusDto> dto) {
      List<TsmLPaymentStatusEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLPaymentStatusDto> remove(List<TsmLPaymentStatusDto> dto) {
      for (TsmLPaymentStatusDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmLPaymentStatusEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLPaymentStatusDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmLPaymentStatusDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmLPaymentStatusDto> findByActivePurgedIsNullOrderByIdDesc(Integer active) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active));
    }

    @Override
    public Page<TsmLPaymentStatusDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmLPaymentStatusDto> findByExampleOrderByIdDesc(TsmLPaymentStatusDto tsmLPaymentStatusDto, Integer page, Integer size) {
      TsmLPaymentStatusEntity entity = new TsmLPaymentStatusEntity();
      new ModelMapper().map(tsmLPaymentStatusDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmLPaymentStatusDto> findByExampleOrderByIdDesc(TsmLPaymentStatusDto tsmLPaymentStatusDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmLPaymentStatusEntity entity = new TsmLPaymentStatusEntity();
      new ModelMapper().map(tsmLPaymentStatusDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmLPaymentStatusDto> map(List<TsmLPaymentStatusEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLPaymentStatusDto> rtn = new ArrayList<>();
      for (TsmLPaymentStatusEntity entity: source) {
          TsmLPaymentStatusDto dto = new TsmLPaymentStatusDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmLPaymentStatusDto> map(Page<TsmLPaymentStatusEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLPaymentStatusDto> rtn = new ArrayList<>();
      for (TsmLPaymentStatusEntity entity: source) {
          TsmLPaymentStatusDto dto = new TsmLPaymentStatusDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmLPaymentStatusEntity> mapReversed(List<TsmLPaymentStatusDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLPaymentStatusEntity> rtn = new ArrayList<>();
      for (TsmLPaymentStatusDto dto: source) {
          TsmLPaymentStatusEntity entity = new TsmLPaymentStatusEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmLPaymentStatusEntity> mapReversed(Page<TsmLPaymentStatusDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLPaymentStatusEntity> rtn = new ArrayList<>();
      for (TsmLPaymentStatusDto dto: source) {
          TsmLPaymentStatusEntity entity = new TsmLPaymentStatusEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}