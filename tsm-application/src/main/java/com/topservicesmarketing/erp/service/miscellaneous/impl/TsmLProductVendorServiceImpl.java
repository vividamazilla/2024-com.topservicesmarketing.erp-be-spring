package com.topservicesmarketing.erp.service.miscellaneous.impl;

import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductVendorDto;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductVendorEntity;
import com.topservicesmarketing.erp.repository.miscellaneous.TsmLProductVendorRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.miscellaneous.TsmLProductVendorService;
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
public class TsmLProductVendorServiceImpl implements TsmLProductVendorService {

    @Autowired
    private TsmLProductVendorRepository repository;

    @Override
    public TsmLProductVendorDto save(TsmLProductVendorDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmLProductVendorEntity entity = new TsmLProductVendorEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLProductVendorDto remove(Integer id) {
      Optional<TsmLProductVendorEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmLProductVendorDto dto = new TsmLProductVendorDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLProductVendorDto remove(String reference) {
      TsmLProductVendorEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmLProductVendorDto dto = new TsmLProductVendorDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLProductVendorDto remove(TsmLProductVendorDto dto) {
      TsmLProductVendorEntity entity = new TsmLProductVendorEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmLProductVendorDto find(String reference) {
      TsmLProductVendorEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmLProductVendorDto dto = new TsmLProductVendorDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmLProductVendorDto find(Integer id) {
      Optional<TsmLProductVendorEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmLProductVendorDto dto = new TsmLProductVendorDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmLProductVendorDto> save(List<TsmLProductVendorDto> dto) {
      List<TsmLProductVendorEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLProductVendorDto> remove(List<TsmLProductVendorDto> dto) {
      for (TsmLProductVendorDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmLProductVendorEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmLProductVendorDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmLProductVendorDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmLProductVendorDto> findByActivePurgedIsNullOrderByIdDesc(Integer active) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active));
    }

    @Override
    public Page<TsmLProductVendorDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmLProductVendorDto> findByExampleOrderByIdDesc(TsmLProductVendorDto tsmLProductVendorDto, Integer page, Integer size) {
      TsmLProductVendorEntity entity = new TsmLProductVendorEntity();
      new ModelMapper().map(tsmLProductVendorDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmLProductVendorDto> findByExampleOrderByIdDesc(TsmLProductVendorDto tsmLProductVendorDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmLProductVendorEntity entity = new TsmLProductVendorEntity();
      new ModelMapper().map(tsmLProductVendorDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmLProductVendorDto> map(List<TsmLProductVendorEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLProductVendorDto> rtn = new ArrayList<>();
      for (TsmLProductVendorEntity entity: source) {
          TsmLProductVendorDto dto = new TsmLProductVendorDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmLProductVendorDto> map(Page<TsmLProductVendorEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLProductVendorDto> rtn = new ArrayList<>();
      for (TsmLProductVendorEntity entity: source) {
          TsmLProductVendorDto dto = new TsmLProductVendorDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmLProductVendorEntity> mapReversed(List<TsmLProductVendorDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLProductVendorEntity> rtn = new ArrayList<>();
      for (TsmLProductVendorDto dto: source) {
          TsmLProductVendorEntity entity = new TsmLProductVendorEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmLProductVendorEntity> mapReversed(Page<TsmLProductVendorDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmLProductVendorEntity> rtn = new ArrayList<>();
      for (TsmLProductVendorDto dto: source) {
          TsmLProductVendorEntity entity = new TsmLProductVendorEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}