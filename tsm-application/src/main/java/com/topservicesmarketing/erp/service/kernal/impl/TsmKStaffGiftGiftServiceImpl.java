package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKStaffGiftGiftRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKStaffGiftGiftService;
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
public class TsmKStaffGiftGiftServiceImpl implements TsmKStaffGiftGiftService {

    @Autowired
    private TsmKStaffGiftGiftRepository repository;

    @Override
    public TsmKStaffGiftGiftDto save(TsmKStaffGiftGiftDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmKStaffGiftGiftEntity entity = new TsmKStaffGiftGiftEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStaffGiftGiftDto remove(Integer id) {
      Optional<TsmKStaffGiftGiftEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmKStaffGiftGiftDto dto = new TsmKStaffGiftGiftDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKStaffGiftGiftDto remove(String reference) {
      TsmKStaffGiftGiftEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmKStaffGiftGiftDto dto = new TsmKStaffGiftGiftDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStaffGiftGiftDto remove(TsmKStaffGiftGiftDto dto) {
      TsmKStaffGiftGiftEntity entity = new TsmKStaffGiftGiftEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKStaffGiftGiftDto find(String reference) {
      TsmKStaffGiftGiftEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmKStaffGiftGiftDto dto = new TsmKStaffGiftGiftDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKStaffGiftGiftDto find(TsmKCampaignZoneDto campaignZone, TsmKUserDto user) {
        TsmKCampaignZoneEntity campaignZoneEntity = new TsmKCampaignZoneEntity();
        TsmKUserEntity userEntity = new TsmKUserEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(campaignZone, campaignZoneEntity);
        mapper.map(user, userEntity);

        TsmKStaffGiftGiftEntity entity = repository.findByCampaignZoneAndUser(campaignZoneEntity, userEntity);
        if (entity != null) {
            TsmKStaffGiftGiftDto dto = new TsmKStaffGiftGiftDto();
            mapper.map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKStaffGiftGiftDto find(Integer id) {
        Optional<TsmKStaffGiftGiftEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKStaffGiftGiftDto dto = new TsmKStaffGiftGiftDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKStaffGiftGiftDto> save(List<TsmKStaffGiftGiftDto> dto) {
      List<TsmKStaffGiftGiftEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStaffGiftGiftDto> remove(List<TsmKStaffGiftGiftDto> dto) {
      for (TsmKStaffGiftGiftDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmKStaffGiftGiftEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStaffGiftGiftDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKStaffGiftGiftDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKStaffGiftGiftDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffGiftGiftDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer active, Integer page, Integer size) {
      TsmKUserEntity entity = new TsmKUserEntity();
      new ModelMapper().map(user, entity);
      return map(repository.findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffGiftGiftDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size) {
      TsmKCampaignEntity entity = new TsmKCampaignEntity();
      new ModelMapper().map(campaign, entity);
      return map(repository.findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffGiftGiftDto> findByCampaignZoneActivePurgedIsNullOrderByIdDesc(TsmKCampaignZoneDto campaignZone, Integer active, Integer page, Integer size) {
      TsmKCampaignZoneEntity entity = new TsmKCampaignZoneEntity();
      new ModelMapper().map(campaignZone, entity);
      return map(repository.findAllByCampaignZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffGiftGiftDto> findByCampaignGiftActivePurgedIsNullOrderByIdDesc(TsmKCampaignGiftDto campaignGift, Integer active, Integer page, Integer size) {
      TsmKCampaignGiftEntity entity = new TsmKCampaignGiftEntity();
      new ModelMapper().map(campaignGift, entity);
      return map(repository.findAllByCampaignGiftEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffGiftGiftDto> findByExampleOrderByIdDesc(TsmKStaffGiftGiftDto tsmKStaffGiftGiftDto, Integer page, Integer size) {
      TsmKStaffGiftGiftEntity entity = new TsmKStaffGiftGiftEntity();
      new ModelMapper().map(tsmKStaffGiftGiftDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKStaffGiftGiftDto> findByExampleOrderByIdDesc(TsmKStaffGiftGiftDto tsmKStaffGiftGiftDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmKStaffGiftGiftEntity entity = new TsmKStaffGiftGiftEntity();
      new ModelMapper().map(tsmKStaffGiftGiftDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKStaffGiftGiftDto> map(List<TsmKStaffGiftGiftEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffGiftGiftDto> rtn = new ArrayList<>();
      for (TsmKStaffGiftGiftEntity entity: source) {
          TsmKStaffGiftGiftDto dto = new TsmKStaffGiftGiftDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmKStaffGiftGiftDto> map(Page<TsmKStaffGiftGiftEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffGiftGiftDto> rtn = new ArrayList<>();
      for (TsmKStaffGiftGiftEntity entity: source) {
          TsmKStaffGiftGiftDto dto = new TsmKStaffGiftGiftDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKStaffGiftGiftEntity> mapReversed(List<TsmKStaffGiftGiftDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffGiftGiftEntity> rtn = new ArrayList<>();
      for (TsmKStaffGiftGiftDto dto: source) {
          TsmKStaffGiftGiftEntity entity = new TsmKStaffGiftGiftEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmKStaffGiftGiftEntity> mapReversed(Page<TsmKStaffGiftGiftDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKStaffGiftGiftEntity> rtn = new ArrayList<>();
      for (TsmKStaffGiftGiftDto dto: source) {
          TsmKStaffGiftGiftEntity entity = new TsmKStaffGiftGiftEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}