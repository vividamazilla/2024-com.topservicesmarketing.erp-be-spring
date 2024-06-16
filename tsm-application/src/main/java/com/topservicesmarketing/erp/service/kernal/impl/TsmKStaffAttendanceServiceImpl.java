package com.topservicesmarketing.erp.service.kernal.impl;


import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKStaffAttendanceRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKStaffAttendanceService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.sql.Date;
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
public class TsmKStaffAttendanceServiceImpl implements TsmKStaffAttendanceService {

    @Autowired
    private TsmKStaffAttendanceRepository repository;

    @Override
    public TsmKStaffAttendanceDto save(TsmKStaffAttendanceDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmKStaffAttendanceEntity entity = new TsmKStaffAttendanceEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStaffAttendanceDto remove(Integer id) {
      Optional<TsmKStaffAttendanceEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmKStaffAttendanceDto dto = new TsmKStaffAttendanceDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKStaffAttendanceDto remove(String reference) {
      TsmKStaffAttendanceEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmKStaffAttendanceDto dto = new TsmKStaffAttendanceDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStaffAttendanceDto remove(TsmKStaffAttendanceDto dto) {
      TsmKStaffAttendanceEntity entity = new TsmKStaffAttendanceEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStaffAttendanceDto find(String reference) {
      TsmKStaffAttendanceEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmKStaffAttendanceDto dto = new TsmKStaffAttendanceDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKStaffAttendanceDto find(Integer id) {
      Optional<TsmKStaffAttendanceEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmKStaffAttendanceDto dto = new TsmKStaffAttendanceDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public List<TsmKStaffAttendanceDto> save(List<TsmKStaffAttendanceDto> dto) {
      List<TsmKStaffAttendanceEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStaffAttendanceDto> remove(List<TsmKStaffAttendanceDto> dto) {
      for (TsmKStaffAttendanceDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmKStaffAttendanceEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStaffAttendanceDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKStaffAttendanceDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmKStaffAttendanceDto> findAllByUserClockBetweenOrderByIdDesc(TsmKUserDto user, Long from, Long to) {
        TsmKUserEntity entity = new TsmKUserEntity();
        new ModelMapper().map(user, entity);
        return map(repository.findAllByUserEqualsAndClockBetweenOrderByIdDesc(entity, new Date(from), new Date(to)));
    }

    @Override
    public Page<TsmKStaffAttendanceDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffAttendanceDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer active, Integer page, Integer size) {
      TsmKUserEntity entity = new TsmKUserEntity();
      new ModelMapper().map(user, entity);
      return map(repository.findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffAttendanceDto> findByStaffRosterActivePurgedIsNullOrderByIdDesc(TsmKStaffRosterDto staffRoster, Integer active, Integer page, Integer size) {
      TsmKStaffRosterEntity entity = new TsmKStaffRosterEntity();
      new ModelMapper().map(staffRoster, entity);
      return map(repository.findAllByStaffRosterEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffAttendanceDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size) {
      TsmKCampaignEntity entity = new TsmKCampaignEntity();
      new ModelMapper().map(campaign, entity);
      return map(repository.findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffAttendanceDto> findByCampaignZoneActivePurgedIsNullOrderByIdDesc(TsmKCampaignZoneDto campaignZone, Integer active, Integer page, Integer size) {
      TsmKCampaignZoneEntity entity = new TsmKCampaignZoneEntity();
      new ModelMapper().map(campaignZone, entity);
      return map(repository.findAllByCampaignZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffAttendanceDto> findByExampleOrderByIdDesc(TsmKStaffAttendanceDto tsmKStaffAttendanceDto, Integer page, Integer size) {
      TsmKStaffAttendanceEntity entity = new TsmKStaffAttendanceEntity();
      new ModelMapper().map(tsmKStaffAttendanceDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKStaffAttendanceDto> findByExampleOrderByIdDesc(TsmKStaffAttendanceDto tsmKStaffAttendanceDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmKStaffAttendanceEntity entity = new TsmKStaffAttendanceEntity();
      new ModelMapper().map(tsmKStaffAttendanceDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKStaffAttendanceDto> map(List<TsmKStaffAttendanceEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffAttendanceDto> rtn = new ArrayList<>();
      for (TsmKStaffAttendanceEntity entity: source) {
          TsmKStaffAttendanceDto dto = new TsmKStaffAttendanceDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmKStaffAttendanceDto> map(Page<TsmKStaffAttendanceEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffAttendanceDto> rtn = new ArrayList<>();
      for (TsmKStaffAttendanceEntity entity: source) {
          TsmKStaffAttendanceDto dto = new TsmKStaffAttendanceDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKStaffAttendanceEntity> mapReversed(List<TsmKStaffAttendanceDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffAttendanceEntity> rtn = new ArrayList<>();
      for (TsmKStaffAttendanceDto dto: source) {
          TsmKStaffAttendanceEntity entity = new TsmKStaffAttendanceEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmKStaffAttendanceEntity> mapReversed(Page<TsmKStaffAttendanceDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffAttendanceEntity> rtn = new ArrayList<>();
      for (TsmKStaffAttendanceDto dto: source) {
          TsmKStaffAttendanceEntity entity = new TsmKStaffAttendanceEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}