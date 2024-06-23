package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKClientDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLProductTypeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductTypeEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKProductRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKProductService;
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
public class TsmKProductServiceImpl implements TsmKProductService {

    @Autowired
    private TsmKProductRepository repository;

    @Override
    public TsmKProductDto save(TsmKProductDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmKProductEntity entity = new TsmKProductEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKProductDto remove(Integer id) {
      Optional<TsmKProductEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmKProductDto dto = new TsmKProductDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKProductDto remove(String reference) {
      TsmKProductEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmKProductDto dto = new TsmKProductDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKProductDto remove(TsmKProductDto dto) {
      TsmKProductEntity entity = new TsmKProductEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKProductDto find(String reference) {
      TsmKProductEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmKProductDto dto = new TsmKProductDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKProductDto find(Integer id) {
      Optional<TsmKProductEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmKProductDto dto = new TsmKProductDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmKProductDto> save(List<TsmKProductDto> dto) {
      List<TsmKProductEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKProductDto> remove(List<TsmKProductDto> dto) {
      for (TsmKProductDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmKProductEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKProductDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKProductDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmKProductDto> findAllOrderByNameAsc() {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(1));
    }

    @Override
    public List<TsmKProductDto> findByReNameOrInformationOrderByNameAsc(String name, String information) {
        return map(repository.findAllByNameContainsIgnoreCaseOrInformationContainsIgnoreCaseAndActiveEqualsAndPurgedIsNullOrderByNameAsc(name, information, 1));
    }

    @Override
    public Page<TsmKProductDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKProductDto> findByProductTypeActivePurgedIsNullOrderByIdDesc(TsmLProductTypeDto productType, Integer active, Integer page, Integer size) {
      TsmLProductTypeEntity entity = new TsmLProductTypeEntity();
      new ModelMapper().map(productType, entity);
      return map(repository.findAllByProductTypeEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKProductDto> findByClientActivePurgedIsNullOrderByIdDesc(TsmKClientDto client, Integer active, Integer page, Integer size) {
      TsmKClientEntity entity = new TsmKClientEntity();
      new ModelMapper().map(client, entity);
      return map(repository.findAllByClientEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKProductDto> findByClientAgentActivePurgedIsNullOrderByIdDesc(TsmKClientDto clientAgent, Integer active, Integer page, Integer size) {
      TsmKClientEntity entity = new TsmKClientEntity();
      new ModelMapper().map(clientAgent, entity);
      return map(repository.findAllByClientAgentEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKProductDto> findByExampleOrderByIdDesc(TsmKProductDto tsmKProductDto, Integer page, Integer size) {
      TsmKProductEntity entity = new TsmKProductEntity();
      new ModelMapper().map(tsmKProductDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKProductDto> findByExampleOrderByIdDesc(TsmKProductDto tsmKProductDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmKProductEntity entity = new TsmKProductEntity();
      new ModelMapper().map(tsmKProductDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKProductDto> map(List<TsmKProductEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKProductDto> rtn = new ArrayList<>();
      for (TsmKProductEntity entity: source) {
          TsmKProductDto dto = new TsmKProductDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmKProductDto> map(Page<TsmKProductEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKProductDto> rtn = new ArrayList<>();
      for (TsmKProductEntity entity: source) {
          TsmKProductDto dto = new TsmKProductDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKProductEntity> mapReversed(List<TsmKProductDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKProductEntity> rtn = new ArrayList<>();
      for (TsmKProductDto dto: source) {
          TsmKProductEntity entity = new TsmKProductEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmKProductEntity> mapReversed(Page<TsmKProductDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKProductEntity> rtn = new ArrayList<>();
      for (TsmKProductDto dto: source) {
          TsmKProductEntity entity = new TsmKProductEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}