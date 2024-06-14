package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLRegionEntity;
import com.topservicesmarketing.erp.repository.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.*;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKCampaignService;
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
public class TsmKCampaignServiceImpl implements TsmKCampaignService {

    @Autowired
    private TsmKCampaignRepository repository;

    @Override
    public TsmKCampaignDto save(TsmKCampaignDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKCampaignEntity entity = new TsmKCampaignEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignDto remove(Integer id) {
        Optional<TsmKCampaignEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKCampaignDto dto = new TsmKCampaignDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCampaignDto remove(String reference) {
        TsmKCampaignEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKCampaignDto dto = new TsmKCampaignDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignDto remove(TsmKCampaignDto dto) {
        TsmKCampaignEntity entity = new TsmKCampaignEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignDto find(String reference) {
        TsmKCampaignEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKCampaignDto dto = new TsmKCampaignDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCampaignDto find(Integer id) {
        Optional<TsmKCampaignEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKCampaignDto dto = new TsmKCampaignDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKCampaignDto> save(List<TsmKCampaignDto> dto) {
        List<TsmKCampaignEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCampaignDto> remove(List<TsmKCampaignDto> dto) {
        for (TsmKCampaignDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKCampaignEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCampaignDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKCampaignDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKCampaignDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size) {
        TsmKProductEntity entity = new TsmKProductEntity();
        new ModelMapper().map(product, entity);
        return map(repository.findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignDto> findByClientActivePurgedIsNullOrderByIdDesc(Integer client, Integer active, Integer page, Integer size) {
//        TsmKClientEntity entity = new TsmKClientEntity();
//        new ModelMapper().map(client, entity);
        return map(repository.findAllByClientEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(client, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignDto> findByClientAgentActivePurgedIsNullOrderByIdDesc(Integer clientAgent, Integer active, Integer page, Integer size) {
//        TsmKClientEntity entity = new TsmKClientEntity();
//        new ModelMapper().map(clientAgent, entity);
        return map(repository.findAllByClientAgentEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(clientAgent, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size) {
        TsmKMerchantEntity entity = new TsmKMerchantEntity();
        new ModelMapper().map(merchant, entity);
        return map(repository.findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignDto> findByTargetRegionActivePurgedIsNullOrderByIdDesc(TsmLRegionDto targetRegion, Integer active, Integer page, Integer size) {
        TsmLRegionEntity entity = new TsmLRegionEntity();
        new ModelMapper().map(targetRegion, entity);
        return map(repository.findAllByTargetRegionEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKCampaignDto> findByExampleOrderByIdDesc(TsmKCampaignDto tsmKCampaignDto, Integer page, Integer size) {
        TsmKCampaignEntity entity = new TsmKCampaignEntity();
        new ModelMapper().map(tsmKCampaignDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKCampaignDto> findByExampleOrderByIdDesc(TsmKCampaignDto tsmKCampaignDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKCampaignEntity entity = new TsmKCampaignEntity();
        new ModelMapper().map(tsmKCampaignDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKCampaignDto> map(List<TsmKCampaignEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignDto> rtn = new ArrayList<>();
        for (TsmKCampaignEntity entity: source) {
            TsmKCampaignDto dto = new TsmKCampaignDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKCampaignDto> map(Page<TsmKCampaignEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignDto> rtn = new ArrayList<>();
        for (TsmKCampaignEntity entity: source) {
            TsmKCampaignDto dto = new TsmKCampaignDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKCampaignEntity> mapReversed(List<TsmKCampaignDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignEntity> rtn = new ArrayList<>();
        for (TsmKCampaignDto dto: source) {
            TsmKCampaignEntity entity = new TsmKCampaignEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKCampaignEntity> mapReversed(Page<TsmKCampaignDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignEntity> rtn = new ArrayList<>();
        for (TsmKCampaignDto dto: source) {
            TsmKCampaignEntity entity = new TsmKCampaignEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}