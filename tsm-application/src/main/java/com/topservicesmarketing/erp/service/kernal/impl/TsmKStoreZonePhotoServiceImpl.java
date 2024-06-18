package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKStoreZonePhotoRepository;

import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKStoreZonePhotoService;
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
public class TsmKStoreZonePhotoServiceImpl implements TsmKStoreZonePhotoService {

    @Autowired
    private TsmKStoreZonePhotoRepository repository;

    @Override
    public TsmKStoreZonePhotoDto save(TsmKStoreZonePhotoDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmKStoreZonePhotoEntity entity = new TsmKStoreZonePhotoEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStoreZonePhotoDto remove(Integer id) {
      Optional<TsmKStoreZonePhotoEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
//            entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmKStoreZonePhotoDto dto = new TsmKStoreZonePhotoDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKStoreZonePhotoDto remove(String reference) {
      TsmKStoreZonePhotoEntity entity = repository.findByReference(reference);
//        entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmKStoreZonePhotoDto dto = new TsmKStoreZonePhotoDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStoreZonePhotoDto remove(TsmKStoreZonePhotoDto dto) {
      TsmKStoreZonePhotoEntity entity = new TsmKStoreZonePhotoEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
//        entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStoreZonePhotoDto find(String reference) {
      TsmKStoreZonePhotoEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmKStoreZonePhotoDto dto = new TsmKStoreZonePhotoDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKStoreZonePhotoDto find(Integer id) {
      Optional<TsmKStoreZonePhotoEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmKStoreZonePhotoDto dto = new TsmKStoreZonePhotoDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmKStoreZonePhotoDto> save(List<TsmKStoreZonePhotoDto> dto) {
      List<TsmKStoreZonePhotoEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStoreZonePhotoDto> remove(List<TsmKStoreZonePhotoDto> dto) {
      for (TsmKStoreZonePhotoDto i:dto) {
//            i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmKStoreZonePhotoEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStoreZonePhotoDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKStoreZonePhotoDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmKStoreZonePhotoDto> findAllByStoreZoneEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone) {
        TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
        new ModelMapper().map(storeZone, entity);
        return map(repository.findAllByStoreZoneEqualsAndPurgedIsNullOrderByIdDesc(entity));
    }

    @Override
    public Page<TsmKStoreZonePhotoDto> findByPurgedIsNullOrderByIdDesc(Integer page, Integer size) {
      return map(repository.findAllByPurgedIsNullOrderByIdDesc(new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStoreZonePhotoDto> findByStoreZonePurgedIsNullOrderByIdDesc(TsmKStoreZoneDto storeZone, Integer page, Integer size) {
      TsmKStoreZoneEntity entity = new TsmKStoreZoneEntity();
      new ModelMapper().map(storeZone, entity);
      return map(repository.findAllByStoreZoneEqualsAndPurgedIsNullOrderByIdDesc(entity, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStoreZonePhotoDto> findByExampleOrderByIdDesc(TsmKStoreZonePhotoDto tsmKStoreZonePhotoDto, Integer page, Integer size) {
      TsmKStoreZonePhotoEntity entity = new TsmKStoreZonePhotoEntity();
      new ModelMapper().map(tsmKStoreZonePhotoDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKStoreZonePhotoDto> findByExampleOrderByIdDesc(TsmKStoreZonePhotoDto tsmKStoreZonePhotoDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmKStoreZonePhotoEntity entity = new TsmKStoreZonePhotoEntity();
      new ModelMapper().map(tsmKStoreZonePhotoDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKStoreZonePhotoDto> map(List<TsmKStoreZonePhotoEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStoreZonePhotoDto> rtn = new ArrayList<>();
      for (TsmKStoreZonePhotoEntity entity: source) {
          TsmKStoreZonePhotoDto dto = new TsmKStoreZonePhotoDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmKStoreZonePhotoDto> map(Page<TsmKStoreZonePhotoEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStoreZonePhotoDto> rtn = new ArrayList<>();
      for (TsmKStoreZonePhotoEntity entity: source) {
          TsmKStoreZonePhotoDto dto = new TsmKStoreZonePhotoDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKStoreZonePhotoEntity> mapReversed(List<TsmKStoreZonePhotoDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStoreZonePhotoEntity> rtn = new ArrayList<>();
      for (TsmKStoreZonePhotoDto dto: source) {
          TsmKStoreZonePhotoEntity entity = new TsmKStoreZonePhotoEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmKStoreZonePhotoEntity> mapReversed(Page<TsmKStoreZonePhotoDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStoreZonePhotoEntity> rtn = new ArrayList<>();
      for (TsmKStoreZonePhotoDto dto: source) {
          TsmKStoreZonePhotoEntity entity = new TsmKStoreZonePhotoEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}