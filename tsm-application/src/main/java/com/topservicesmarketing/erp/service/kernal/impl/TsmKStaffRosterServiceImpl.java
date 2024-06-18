package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignZoneDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKStaffRosterDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKUserDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignZoneEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffRosterEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKUserEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKStaffRosterRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKStaffRosterService;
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
public class TsmKStaffRosterServiceImpl implements TsmKStaffRosterService {

    @Autowired
    private TsmKStaffRosterRepository repository;

    @Override
    public TsmKStaffRosterDto save(TsmKStaffRosterDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKStaffRosterEntity entity = new TsmKStaffRosterEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStaffRosterDto remove(Integer id) {
        Optional<TsmKStaffRosterEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKStaffRosterDto dto = new TsmKStaffRosterDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKStaffRosterDto remove(String reference) {
        TsmKStaffRosterEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKStaffRosterDto dto = new TsmKStaffRosterDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStaffRosterDto remove(TsmKStaffRosterDto dto) {
        TsmKStaffRosterEntity entity = new TsmKStaffRosterEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStaffRosterDto find(String reference) {
        TsmKStaffRosterEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKStaffRosterDto dto = new TsmKStaffRosterDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKStaffRosterDto find(Integer id) {
        Optional<TsmKStaffRosterEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKStaffRosterDto dto = new TsmKStaffRosterDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKStaffRosterDto findFirstByDutyDateGreaterThanEqualOOrderByDutyDateDesc(TsmKUserDto user, Date date) {
        TsmKUserEntity userEntity = new TsmKUserEntity();
        new ModelMapper().map(user, userEntity);
        TsmKStaffRosterEntity entity = repository.findFirstByUserAndDutyDateGreaterThanEqualOrderByDutyDateDesc(userEntity, date);
        if (entity != null) {
            TsmKStaffRosterDto dto = new TsmKStaffRosterDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKStaffRosterDto> findByDutyDateBetweenOrderByDutyDateDesc(TsmKUserDto user, Date from, Date to) {
        TsmKUserEntity userEntity = new TsmKUserEntity();
        new ModelMapper().map(user, userEntity);
        List<TsmKStaffRosterEntity> entity = repository.findByUserAndDutyDateBetweenOrderByDutyDateDesc(userEntity, from, to);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStaffRosterDto> save(List<TsmKStaffRosterDto> dto) {
        List<TsmKStaffRosterEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStaffRosterDto> remove(List<TsmKStaffRosterDto> dto) {
        for (TsmKStaffRosterDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKStaffRosterEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStaffRosterDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKStaffRosterDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public List<TsmKStaffRosterDto> findByUserAndCampiagnAndActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, TsmKCampaignDto campaign, Integer active) {
        ModelMapper mapper =  new ModelMapper();
        TsmKUserEntity userEntity = new TsmKUserEntity();
        mapper.map(user, userEntity);
        TsmKCampaignEntity campaignEntity = new TsmKCampaignEntity();
        mapper.map(campaign, campaignEntity);
        return map(repository.findAllByUserEqualsAndCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(userEntity, campaignEntity, active));
    }

    @Override
    public List<TsmKStaffRosterDto> findByUserAndCampiagnZoneAndActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, TsmKCampaignZoneDto campaignZoneDto, Integer active) {
        ModelMapper mapper =  new ModelMapper();
        TsmKUserEntity userEntity = new TsmKUserEntity();
        mapper.map(user, userEntity);
        TsmKCampaignZoneEntity campaignZoneEntity = new TsmKCampaignZoneEntity();
        mapper.map(campaignZoneDto, campaignZoneEntity);
        return map(repository.findAllByUserEqualsAndCampaignZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(userEntity, campaignZoneEntity, active));
    }

    @Override
    public Page<TsmKStaffRosterDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffRosterDto> findByUserActivePurgedIsNullOrderByIdDesc(TsmKUserDto user, Integer active, Integer page, Integer size) {
        TsmKUserEntity entity = new TsmKUserEntity();
        new ModelMapper().map(user, entity);
        return map(repository.findAllByUserEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffRosterDto> findByCampaignActivePurgedIsNullOrderByIdDesc(TsmKCampaignDto campaign, Integer active, Integer page, Integer size) {
        TsmKCampaignEntity entity = new TsmKCampaignEntity();
        new ModelMapper().map(campaign, entity);
        return map(repository.findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffRosterDto> findByCampaignZoneActivePurgedIsNullOrderByIdDesc(TsmKCampaignZoneDto campaignZone, Integer active, Integer page, Integer size) {
        TsmKCampaignZoneEntity entity = new TsmKCampaignZoneEntity();
        new ModelMapper().map(campaignZone, entity);
        return map(repository.findAllByCampaignZoneEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKStaffRosterDto> findByExampleOrderByIdDesc(TsmKStaffRosterDto tsmKStaffRosterDto, Integer page, Integer size) {
        TsmKStaffRosterEntity entity = new TsmKStaffRosterEntity();
        new ModelMapper().map(tsmKStaffRosterDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKStaffRosterDto> findByExampleOrderByIdDesc(TsmKStaffRosterDto tsmKStaffRosterDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKStaffRosterEntity entity = new TsmKStaffRosterEntity();
        new ModelMapper().map(tsmKStaffRosterDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKStaffRosterDto> map(List<TsmKStaffRosterEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStaffRosterDto> rtn = new ArrayList<>();
        for (TsmKStaffRosterEntity entity: source) {
            TsmKStaffRosterDto dto = new TsmKStaffRosterDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKStaffRosterDto> map(Page<TsmKStaffRosterEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStaffRosterDto> rtn = new ArrayList<>();
        for (TsmKStaffRosterEntity entity: source) {
            TsmKStaffRosterDto dto = new TsmKStaffRosterDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKStaffRosterEntity> mapReversed(List<TsmKStaffRosterDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStaffRosterEntity> rtn = new ArrayList<>();
        for (TsmKStaffRosterDto dto: source) {
            TsmKStaffRosterEntity entity = new TsmKStaffRosterEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKStaffRosterEntity> mapReversed(Page<TsmKStaffRosterDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStaffRosterEntity> rtn = new ArrayList<>();
        for (TsmKStaffRosterDto dto: source) {
            TsmKStaffRosterEntity entity = new TsmKStaffRosterEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}