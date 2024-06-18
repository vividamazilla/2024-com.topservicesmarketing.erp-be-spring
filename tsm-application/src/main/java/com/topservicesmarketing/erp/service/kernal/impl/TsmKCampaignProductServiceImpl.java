package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKCampaignProductRepository;
import com.topservicesmarketing.erp.service.kernal.TsmKCampaignProductService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Created by Tree.Yip on 17/06/2024 02:21:59.
 */
@Service
public class TsmKCampaignProductServiceImpl implements TsmKCampaignProductService {

    @Autowired
    private TsmKCampaignProductRepository repository;

    @Override
    public TsmKCampaignProductDto save(TsmKCampaignProductDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKCampaignProductEntity entity = new TsmKCampaignProductEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignProductDto remove(Integer id) {
        Optional<TsmKCampaignProductEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKCampaignProductDto dto = new TsmKCampaignProductDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCampaignProductDto remove(String reference) {
        TsmKCampaignProductEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKCampaignProductDto dto = new TsmKCampaignProductDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignProductDto remove(TsmKCampaignProductDto dto) {
        TsmKCampaignProductEntity entity = new TsmKCampaignProductEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKCampaignProductDto find(String reference) {
        TsmKCampaignProductEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKCampaignProductDto dto = new TsmKCampaignProductDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCampaignProductDto find(Integer id) {
        Optional<TsmKCampaignProductEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKCampaignProductDto dto = new TsmKCampaignProductDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKCampaignProductDto find(Integer campaign, TsmKProductDto product) {
        TsmKProductEntity entity = new TsmKProductEntity();
        new ModelMapper().map(product, entity);
        TsmKCampaignProductEntity campaignProductEntity = repository.findByCampaignAndProductAndActiveEquals(campaign, entity, 1);
        if (campaignProductEntity != null) {
            TsmKCampaignProductDto dto = new TsmKCampaignProductDto();
            new ModelMapper().map(campaignProductEntity, dto);
            return dto;
        }
        return null;
    }


    @Override
    public List<TsmKCampaignProductDto> findByCampaign(TsmKCampaignDto campaignDto) {
        TsmKCampaignEntity entity = new TsmKCampaignEntity();
        new ModelMapper().map(campaignDto, entity);
        return map(repository.findByCampaignAndActiveEquals(entity.getId(), 1));
    }

    @Override
    public List<TsmKCampaignProductDto> save(List<TsmKCampaignProductDto> dto) {
        List<TsmKCampaignProductEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCampaignProductDto> remove(List<TsmKCampaignProductDto> dto) {
        for (TsmKCampaignProductDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKCampaignProductEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKCampaignProductDto> map(List<TsmKCampaignProductEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignProductDto> rtn = new ArrayList<>();
        for (TsmKCampaignProductEntity entity: source) {
            TsmKCampaignProductDto dto = new TsmKCampaignProductDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKCampaignProductDto> map(Page<TsmKCampaignProductEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignProductDto> rtn = new ArrayList<>();
        for (TsmKCampaignProductEntity entity: source) {
            TsmKCampaignProductDto dto = new TsmKCampaignProductDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKCampaignProductEntity> mapReversed(List<TsmKCampaignProductDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignProductEntity> rtn = new ArrayList<>();
        for (TsmKCampaignProductDto dto: source) {
            TsmKCampaignProductEntity entity = new TsmKCampaignProductEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKCampaignProductEntity> mapReversed(Page<TsmKCampaignProductDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKCampaignProductEntity> rtn = new ArrayList<>();
        for (TsmKCampaignProductDto dto: source) {
            TsmKCampaignProductEntity entity = new TsmKCampaignProductEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}