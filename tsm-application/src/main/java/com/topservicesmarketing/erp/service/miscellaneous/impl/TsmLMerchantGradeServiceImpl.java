package com.topservicesmarketing.erp.service.miscellaneous.impl;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLMerchantGradeDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLMerchantGradeEntity;
import com.topservicesmarketing.erp.repository.miscellaneous.TsmLMerchantGradeRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLMerchantGradeService;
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
public class TsmLMerchantGradeServiceImpl implements TsmLMerchantGradeService {

    @Autowired
    private TsmLMerchantGradeRepository repository;

    @Override
    public TsmLMerchantGradeDto save(TsmLMerchantGradeDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmLMerchantGradeEntity entity = new TsmLMerchantGradeEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLMerchantGradeDto remove(Integer id) {
      Optional<TsmLMerchantGradeEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmLMerchantGradeDto dto = new TsmLMerchantGradeDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLMerchantGradeDto remove(String reference) {
      TsmLMerchantGradeEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmLMerchantGradeDto dto = new TsmLMerchantGradeDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLMerchantGradeDto remove(TsmLMerchantGradeDto dto) {
      TsmLMerchantGradeEntity entity = new TsmLMerchantGradeEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLMerchantGradeDto find(String reference) {
      TsmLMerchantGradeEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmLMerchantGradeDto dto = new TsmLMerchantGradeDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLMerchantGradeDto find(Integer id) {
      Optional<TsmLMerchantGradeEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmLMerchantGradeDto dto = new TsmLMerchantGradeDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmLMerchantGradeDto> save(List<TsmLMerchantGradeDto> dto) {
      List<TsmLMerchantGradeEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLMerchantGradeDto> remove(List<TsmLMerchantGradeDto> dto) {
      for (TsmLMerchantGradeDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmLMerchantGradeEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLMerchantGradeDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmLMerchantGradeDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmLMerchantGradeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active));
    }

    @Override
    public Page<TsmLMerchantGradeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmLMerchantGradeDto> findByExampleOrderByIdDesc(TsmLMerchantGradeDto tsmLMerchantGradeDto, Integer page, Integer size) {
      TsmLMerchantGradeEntity entity = new TsmLMerchantGradeEntity();
      new ModelMapper().map(tsmLMerchantGradeDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmLMerchantGradeDto> findByExampleOrderByIdDesc(TsmLMerchantGradeDto tsmLMerchantGradeDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmLMerchantGradeEntity entity = new TsmLMerchantGradeEntity();
      new ModelMapper().map(tsmLMerchantGradeDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmLMerchantGradeDto> map(List<TsmLMerchantGradeEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLMerchantGradeDto> rtn = new ArrayList<>();
      for (TsmLMerchantGradeEntity entity: source) {
          TsmLMerchantGradeDto dto = new TsmLMerchantGradeDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmLMerchantGradeDto> map(Page<TsmLMerchantGradeEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLMerchantGradeDto> rtn = new ArrayList<>();
      for (TsmLMerchantGradeEntity entity: source) {
          TsmLMerchantGradeDto dto = new TsmLMerchantGradeDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmLMerchantGradeEntity> mapReversed(List<TsmLMerchantGradeDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLMerchantGradeEntity> rtn = new ArrayList<>();
      for (TsmLMerchantGradeDto dto: source) {
          TsmLMerchantGradeEntity entity = new TsmLMerchantGradeEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmLMerchantGradeEntity> mapReversed(Page<TsmLMerchantGradeDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLMerchantGradeEntity> rtn = new ArrayList<>();
      for (TsmLMerchantGradeDto dto: source) {
          TsmLMerchantGradeEntity entity = new TsmLMerchantGradeEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}