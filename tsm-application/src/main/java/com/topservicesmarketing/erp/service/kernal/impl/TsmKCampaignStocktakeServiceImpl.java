package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignStocktakeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignStocktakeEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKCampaignStocktakeRepository;
import com.topservicesmarketing.erp.service.kernal.TsmKCampaignStocktakeService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Created by Tree.Yip on 17/06/2024 02:21:59.
 */
@Service
public class TsmKCampaignStocktakeServiceImpl implements TsmKCampaignStocktakeService {

    @Autowired
    private TsmKCampaignStocktakeRepository repository;

    @Override
    public TsmKCampaignStocktakeDto save(TsmKCampaignStocktakeDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKCampaignStocktakeEntity entity = new TsmKCampaignStocktakeEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignStocktakeDto remove(Integer id) {
        Optional<TsmKCampaignStocktakeEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKCampaignStocktakeDto dto = new TsmKCampaignStocktakeDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCampaignStocktakeDto remove(String reference) {
        TsmKCampaignStocktakeEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKCampaignStocktakeDto dto = new TsmKCampaignStocktakeDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignStocktakeDto remove(TsmKCampaignStocktakeDto dto) {
        TsmKCampaignStocktakeEntity entity = new TsmKCampaignStocktakeEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignStocktakeDto find(String reference) {
        TsmKCampaignStocktakeEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKCampaignStocktakeDto dto = new TsmKCampaignStocktakeDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCampaignStocktakeDto find(Integer id) {
        Optional<TsmKCampaignStocktakeEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKCampaignStocktakeDto dto = new TsmKCampaignStocktakeDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKCampaignStocktakeDto> save(List<TsmKCampaignStocktakeDto> dto) {
        List<TsmKCampaignStocktakeEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCampaignStocktakeDto> remove(List<TsmKCampaignStocktakeDto> dto) {
        for (TsmKCampaignStocktakeDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKCampaignStocktakeEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCampaignStocktakeDto> map(List<TsmKCampaignStocktakeEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignStocktakeDto> rtn = new ArrayList<>();
        for (TsmKCampaignStocktakeEntity entity: source) {
            TsmKCampaignStocktakeDto dto = new TsmKCampaignStocktakeDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKCampaignStocktakeDto> map(Page<TsmKCampaignStocktakeEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignStocktakeDto> rtn = new ArrayList<>();
        for (TsmKCampaignStocktakeEntity entity: source) {
            TsmKCampaignStocktakeDto dto = new TsmKCampaignStocktakeDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKCampaignStocktakeEntity> mapReversed(List<TsmKCampaignStocktakeDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignStocktakeEntity> rtn = new ArrayList<>();
        for (TsmKCampaignStocktakeDto dto: source) {
            TsmKCampaignStocktakeEntity entity = new TsmKCampaignStocktakeEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKCampaignStocktakeEntity> mapReversed(Page<TsmKCampaignStocktakeDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignStocktakeEntity> rtn = new ArrayList<>();
        for (TsmKCampaignStocktakeDto dto: source) {
            TsmKCampaignStocktakeEntity entity = new TsmKCampaignStocktakeEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}