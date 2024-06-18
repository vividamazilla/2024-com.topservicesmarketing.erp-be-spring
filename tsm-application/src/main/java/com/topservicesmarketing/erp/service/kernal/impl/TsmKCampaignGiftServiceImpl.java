package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKCampaignGiftRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKCampaignGiftService;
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
public class TsmKCampaignGiftServiceImpl implements TsmKCampaignGiftService {

    @Autowired
    private TsmKCampaignGiftRepository repository;

    @Override
    public TsmKCampaignGiftDto save(TsmKCampaignGiftDto dto) {
      ModelMapper mapper = new ModelMapper();
      TsmKCampaignGiftEntity entity = new TsmKCampaignGiftEntity();
      mapper.map(dto, entity);
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKCampaignGiftDto remove(Integer id) {
      Optional<TsmKCampaignGiftEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          entity.get().setActive(0);
          entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
          TsmKCampaignGiftDto dto = new TsmKCampaignGiftDto();
          new ModelMapper().map(repository.save(entity.get()), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKCampaignGiftDto remove(String reference) {
      TsmKCampaignGiftEntity entity = repository.findByReference(reference);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      ModelMapper mapper = new ModelMapper();
      TsmKCampaignGiftDto dto = new TsmKCampaignGiftDto();
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKCampaignGiftDto remove(TsmKCampaignGiftDto dto) {
      TsmKCampaignGiftEntity entity = new TsmKCampaignGiftEntity();
      ModelMapper mapper = new ModelMapper();
      mapper.map(dto, entity);
      entity.setActive(0);
      entity.setPurged(new Timestamp(System.currentTimeMillis()));
      mapper.map(repository.save(entity), dto);
      return dto;
    }

    @Override
    public TsmKCampaignGiftDto find(String reference) {
      TsmKCampaignGiftEntity entity = repository.findByReference(reference);
      if (entity != null) {
          TsmKCampaignGiftDto dto = new TsmKCampaignGiftDto();
          new ModelMapper().map(entity, dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKCampaignGiftDto find(Integer id) {
      Optional<TsmKCampaignGiftEntity> entity = repository.findById(id);
      if (entity.orElse(null) != null) {
          TsmKCampaignGiftDto dto = new TsmKCampaignGiftDto();
          new ModelMapper().map(entity.get(), dto);
          return dto;
      }
      return null;
    }

    @Override
    public TsmKCampaignGiftDto findByCampaignAndGiftOrderByIdDesc(Integer campaign, Integer gift) {
        TsmKCampaignGiftEntity entity = repository.findOneByCampaignEqualsAndGiftEqualsAndActiveEqualsAndPurgedIsNull(campaign, gift, 1);
        if (entity != null) {
            TsmKCampaignGiftDto dto = new TsmKCampaignGiftDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKCampaignGiftDto> save(List<TsmKCampaignGiftDto> dto) {
      List<TsmKCampaignGiftEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCampaignGiftDto> remove(List<TsmKCampaignGiftDto> dto) {
      for (TsmKCampaignGiftDto i:dto) {
          i.setActive(0);
          i.setPurged(System.currentTimeMillis());
      }
      List<TsmKCampaignGiftEntity> entity = mapReversed(dto);
      return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCampaignGiftDto> findByIdInOrderByIdDesc(Set<Integer> set) {
      return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKCampaignGiftDto> findByReferenceInOrderByIdDesc(Set<String> set) {
      return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmKCampaignGiftDto> findByCampaignOrderByIdDesc(Integer campaign) {
        return map(repository.findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(campaign, 1));
    }

    @Override
    public Page<TsmKCampaignGiftDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
      return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignGiftDto> findByCampaignActivePurgedIsNullOrderByIdDesc(Integer campaign, Integer active, Integer page, Integer size) {
//        TsmKCampaignEntity entity = new TsmKCampaignEntity();
//        new ModelMapper().map(campaign, entity);
      return map(repository.findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(campaign, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignGiftDto> findByGiftActivePurgedIsNullOrderByIdDesc(TsmKProductDto gift, Integer active, Integer page, Integer size) {
      TsmKProductEntity entity = new TsmKProductEntity();
      new ModelMapper().map(gift, entity);
      return map(repository.findAllByGiftEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignGiftDto> findByExampleOrderByIdDesc(TsmKCampaignGiftDto tsmKCampaignGiftDto, Integer page, Integer size) {
      TsmKCampaignGiftEntity entity = new TsmKCampaignGiftEntity();
      new ModelMapper().map(tsmKCampaignGiftDto, entity);
      return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKCampaignGiftDto> findByExampleOrderByIdDesc(TsmKCampaignGiftDto tsmKCampaignGiftDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
      TsmKCampaignGiftEntity entity = new TsmKCampaignGiftEntity();
      new ModelMapper().map(tsmKCampaignGiftDto, entity);
      if (dateFrom == null) dateFrom = "1970-01-01";
      if (dateTo == null) dateTo = "2099-12-31";
      List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
      fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
      return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKCampaignGiftDto> map(List<TsmKCampaignGiftEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKCampaignGiftDto> rtn = new ArrayList<>();
      for (TsmKCampaignGiftEntity entity: source) {
          TsmKCampaignGiftDto dto = new TsmKCampaignGiftDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return rtn;
    }

    @Override
    public Page<TsmKCampaignGiftDto> map(Page<TsmKCampaignGiftEntity> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKCampaignGiftDto> rtn = new ArrayList<>();
      for (TsmKCampaignGiftEntity entity: source) {
          TsmKCampaignGiftDto dto = new TsmKCampaignGiftDto();
          mapper.map(entity, dto);
          rtn.add(dto);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKCampaignGiftEntity> mapReversed(List<TsmKCampaignGiftDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKCampaignGiftEntity> rtn = new ArrayList<>();
      for (TsmKCampaignGiftDto dto: source) {
          TsmKCampaignGiftEntity entity = new TsmKCampaignGiftEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return rtn;
    }

    @Override
    public Page<TsmKCampaignGiftEntity> mapReversed(Page<TsmKCampaignGiftDto> source) {
      ModelMapper mapper = new ModelMapper();
      ArrayList<TsmKCampaignGiftEntity> rtn = new ArrayList<>();
      for (TsmKCampaignGiftDto dto: source) {
          TsmKCampaignGiftEntity entity = new TsmKCampaignGiftEntity();
          mapper.map(dto, entity);
          rtn.add(entity);
      }
      return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}