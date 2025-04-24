package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKStaffAttendanceDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKStaffAttendancePhotoDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffAttendanceEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffAttendancePhotoEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKStaffAttendancePhotoRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKStaffAttendancePhotoService;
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
 * Created by Tree.Yip on 03/11/2024 22:03:59.
 */
@Service
public class TsmKStaffAttendancePhotoServiceImpl implements TsmKStaffAttendancePhotoService {

    @Autowired
    private TsmKStaffAttendancePhotoRepository repository;

    @Override
    public TsmKStaffAttendancePhotoDto save(TsmKStaffAttendancePhotoDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmKStaffAttendancePhotoEntity entity = new TsmKStaffAttendancePhotoEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStaffAttendancePhotoDto remove(Integer id) {
      Optional<TsmKStaffAttendancePhotoEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
//            entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmKStaffAttendancePhotoDto dto = new TsmKStaffAttendancePhotoDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKStaffAttendancePhotoDto remove(String reference) {
      TsmKStaffAttendancePhotoEntity entity = repository.findByReference(reference);
      // entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmKStaffAttendancePhotoDto dto = new TsmKStaffAttendancePhotoDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStaffAttendancePhotoDto remove(TsmKStaffAttendancePhotoDto dto) {
      TsmKStaffAttendancePhotoEntity entity = new TsmKStaffAttendancePhotoEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
//        entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStaffAttendancePhotoDto find(String reference) {
      TsmKStaffAttendancePhotoEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmKStaffAttendancePhotoDto dto = new TsmKStaffAttendancePhotoDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKStaffAttendancePhotoDto find(Integer id) {
      Optional<TsmKStaffAttendancePhotoEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmKStaffAttendancePhotoDto dto = new TsmKStaffAttendancePhotoDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmKStaffAttendancePhotoDto> save(List<TsmKStaffAttendancePhotoDto> dto) {
      List<TsmKStaffAttendancePhotoEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStaffAttendancePhotoDto> remove(List<TsmKStaffAttendancePhotoDto> dto) {
      for (TsmKStaffAttendancePhotoDto i:dto) {
//            i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmKStaffAttendancePhotoEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStaffAttendancePhotoDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKStaffAttendancePhotoDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmKStaffAttendancePhotoDto> findByStaffAttendanceOrderByIdDesc(TsmKStaffAttendanceDto dto) {
//        TsmKStaffAttendanceEntity entity = new TsmKStaffAttendanceEntity();
//        ModelMapper mapper = new ModelMapper();
//        mapper.map(dto, entity);
        return map(repository.findAllByStaffAttendanceEqualsAndPurgedIsNullOrderByIdDesc(dto.getId()));
    }

//    @Override
//    public Page<TsmKStaffAttendancePhotoDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
//        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
//    }

//    @Override
//    public Page<TsmKStaffAttendancePhotoDto> findByStaffAttendanceActivePurgedIsNullOrderByIdDesc(TsmKStaffAttendanceDto StaffAttendance, Integer active, Integer page, Integer size) {
//        TsmKStaffAttendanceEntity entity = new TsmKStaffAttendanceEntity();
//        new ModelMapper().map(StaffAttendance, entity);
//        return map(repository.findAllByStaffAttendanceEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
//    }

    @Override
    public Page<TsmKStaffAttendancePhotoDto> findByExampleOrderByIdDesc(TsmKStaffAttendancePhotoDto tsmKStaffAttendancePhotoDto, Integer page, Integer size) {
      TsmKStaffAttendancePhotoEntity entity = new TsmKStaffAttendancePhotoEntity();
      new ModelMapper().map(tsmKStaffAttendancePhotoDto, entity);
      return map(repository.findAllByAndPurgedIsNullOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKStaffAttendancePhotoDto> findByExampleOrderByIdDesc(TsmKStaffAttendancePhotoDto tsmKStaffAttendancePhotoDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmKStaffAttendancePhotoEntity entity = new TsmKStaffAttendancePhotoEntity();
      new ModelMapper().map(tsmKStaffAttendancePhotoDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKStaffAttendancePhotoDto> map(List<TsmKStaffAttendancePhotoEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffAttendancePhotoDto> rtn = new ArrayList<>();
      for (TsmKStaffAttendancePhotoEntity entity: source) {
          TsmKStaffAttendancePhotoDto dto = new TsmKStaffAttendancePhotoDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmKStaffAttendancePhotoDto> map(Page<TsmKStaffAttendancePhotoEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffAttendancePhotoDto> rtn = new ArrayList<>();
      for (TsmKStaffAttendancePhotoEntity entity: source) {
          TsmKStaffAttendancePhotoDto dto = new TsmKStaffAttendancePhotoDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKStaffAttendancePhotoEntity> mapReversed(List<TsmKStaffAttendancePhotoDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffAttendancePhotoEntity> rtn = new ArrayList<>();
      for (TsmKStaffAttendancePhotoDto dto: source) {
          TsmKStaffAttendancePhotoEntity entity = new TsmKStaffAttendancePhotoEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmKStaffAttendancePhotoEntity> mapReversed(Page<TsmKStaffAttendancePhotoDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffAttendancePhotoEntity> rtn = new ArrayList<>();
      for (TsmKStaffAttendancePhotoDto dto: source) {
          TsmKStaffAttendancePhotoEntity entity = new TsmKStaffAttendancePhotoEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}