package com.topservicesmarketing.erp.service.miscellaneous.impl;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLCountryDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLCountryEntity;
import com.topservicesmarketing.erp.repository.miscellaneous.TsmLCountryRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLCountryService;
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
public class TsmLCountryServiceImpl implements TsmLCountryService {

    @Autowired
    private TsmLCountryRepository repository;

    @Override
    public TsmLCountryDto save(TsmLCountryDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmLCountryEntity entity = new TsmLCountryEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLCountryDto remove(Integer id) {
      Optional<TsmLCountryEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmLCountryDto dto = new TsmLCountryDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLCountryDto remove(String reference) {
      TsmLCountryEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmLCountryDto dto = new TsmLCountryDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLCountryDto remove(TsmLCountryDto dto) {
      TsmLCountryEntity entity = new TsmLCountryEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLCountryDto find(String reference) {
      TsmLCountryEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmLCountryDto dto = new TsmLCountryDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLCountryDto find(Integer id) {
      Optional<TsmLCountryEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmLCountryDto dto = new TsmLCountryDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmLCountryDto> save(List<TsmLCountryDto> dto) {
      List<TsmLCountryEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLCountryDto> remove(List<TsmLCountryDto> dto) {
      for (TsmLCountryDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmLCountryEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLCountryDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmLCountryDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmLCountryDto> findByActivePurgedIsNullOrderByIdDesc(Integer active) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active));
    }

    @Override
    public Page<TsmLCountryDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmLCountryDto> findByExampleOrderByIdDesc(TsmLCountryDto tsmLCountryDto, Integer page, Integer size) {
      TsmLCountryEntity entity = new TsmLCountryEntity();
      new ModelMapper().map(tsmLCountryDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmLCountryDto> findByExampleOrderByIdDesc(TsmLCountryDto tsmLCountryDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmLCountryEntity entity = new TsmLCountryEntity();
      new ModelMapper().map(tsmLCountryDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmLCountryDto> map(List<TsmLCountryEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLCountryDto> rtn = new ArrayList<>();
      for (TsmLCountryEntity entity: source) {
          TsmLCountryDto dto = new TsmLCountryDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmLCountryDto> map(Page<TsmLCountryEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLCountryDto> rtn = new ArrayList<>();
      for (TsmLCountryEntity entity: source) {
          TsmLCountryDto dto = new TsmLCountryDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmLCountryEntity> mapReversed(List<TsmLCountryDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLCountryEntity> rtn = new ArrayList<>();
      for (TsmLCountryDto dto: source) {
          TsmLCountryEntity entity = new TsmLCountryEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmLCountryEntity> mapReversed(Page<TsmLCountryDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLCountryEntity> rtn = new ArrayList<>();
      for (TsmLCountryDto dto: source) {
          TsmLCountryEntity entity = new TsmLCountryEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}