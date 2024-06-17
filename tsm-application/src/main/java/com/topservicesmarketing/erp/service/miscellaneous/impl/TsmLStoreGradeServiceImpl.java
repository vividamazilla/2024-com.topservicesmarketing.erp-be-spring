package com.topservicesmarketing.erp.service.miscellaneous.impl;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLStoreGradeDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLStoreGradeEntity;
import com.topservicesmarketing.erp.repository.miscellaneous.TsmLStoreGradeRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLStoreGradeService;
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
public class TsmLStoreGradeServiceImpl implements TsmLStoreGradeService {

    @Autowired
    private TsmLStoreGradeRepository repository;

    @Override
    public TsmLStoreGradeDto save(TsmLStoreGradeDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmLStoreGradeEntity entity = new TsmLStoreGradeEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLStoreGradeDto remove(Integer id) {
      Optional<TsmLStoreGradeEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmLStoreGradeDto dto = new TsmLStoreGradeDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLStoreGradeDto remove(String reference) {
      TsmLStoreGradeEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmLStoreGradeDto dto = new TsmLStoreGradeDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLStoreGradeDto remove(TsmLStoreGradeDto dto) {
      TsmLStoreGradeEntity entity = new TsmLStoreGradeEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLStoreGradeDto find(String reference) {
      TsmLStoreGradeEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmLStoreGradeDto dto = new TsmLStoreGradeDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLStoreGradeDto find(Integer id) {
      Optional<TsmLStoreGradeEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmLStoreGradeDto dto = new TsmLStoreGradeDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmLStoreGradeDto> save(List<TsmLStoreGradeDto> dto) {
      List<TsmLStoreGradeEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLStoreGradeDto> remove(List<TsmLStoreGradeDto> dto) {
      for (TsmLStoreGradeDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmLStoreGradeEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLStoreGradeDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmLStoreGradeDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmLStoreGradeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active));
    }

    @Override
    public Page<TsmLStoreGradeDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmLStoreGradeDto> findByExampleOrderByIdDesc(TsmLStoreGradeDto tsmLStoreGradeDto, Integer page, Integer size) {
      TsmLStoreGradeEntity entity = new TsmLStoreGradeEntity();
      new ModelMapper().map(tsmLStoreGradeDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmLStoreGradeDto> findByExampleOrderByIdDesc(TsmLStoreGradeDto tsmLStoreGradeDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmLStoreGradeEntity entity = new TsmLStoreGradeEntity();
      new ModelMapper().map(tsmLStoreGradeDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmLStoreGradeDto> map(List<TsmLStoreGradeEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLStoreGradeDto> rtn = new ArrayList<>();
      for (TsmLStoreGradeEntity entity: source) {
          TsmLStoreGradeDto dto = new TsmLStoreGradeDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmLStoreGradeDto> map(Page<TsmLStoreGradeEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLStoreGradeDto> rtn = new ArrayList<>();
      for (TsmLStoreGradeEntity entity: source) {
          TsmLStoreGradeDto dto = new TsmLStoreGradeDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmLStoreGradeEntity> mapReversed(List<TsmLStoreGradeDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLStoreGradeEntity> rtn = new ArrayList<>();
      for (TsmLStoreGradeDto dto: source) {
          TsmLStoreGradeEntity entity = new TsmLStoreGradeEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmLStoreGradeEntity> mapReversed(Page<TsmLStoreGradeDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLStoreGradeEntity> rtn = new ArrayList<>();
      for (TsmLStoreGradeDto dto: source) {
          TsmLStoreGradeEntity entity = new TsmLStoreGradeEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}