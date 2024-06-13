package com.topservicesmarketing.erp.service.kernal.impl;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKStoreRepository;

import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKStoreService;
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
public class TsmKStoreServiceImpl implements TsmKStoreService {

    @Autowired
    private TsmKStoreRepository repository;

    @Override
    public TsmKStoreDto save(TsmKStoreDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKStoreEntity entity = new TsmKStoreEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStoreDto remove(Integer id) {
        Optional<TsmKStoreEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKStoreDto dto = new TsmKStoreDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKStoreDto remove(String reference) {
        TsmKStoreEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKStoreDto dto = new TsmKStoreDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStoreDto remove(TsmKStoreDto dto) {
        TsmKStoreEntity entity = new TsmKStoreEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKStoreDto find(String reference) {
        TsmKStoreEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKStoreDto dto = new TsmKStoreDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKStoreDto find(Integer id) {
        Optional<TsmKStoreEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKStoreDto dto = new TsmKStoreDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKStoreDto> save(List<TsmKStoreDto> dto) {
        List<TsmKStoreEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStoreDto> remove(List<TsmKStoreDto> dto) {
        for (TsmKStoreDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKStoreEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKStoreDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKStoreDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKStoreDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreDto> findByRegionActivePurgedIsNullOrderByIdDesc(TsmLRegionDto region, Integer active, Integer page, Integer size) {
        TsmLRegionEntity entity = new TsmLRegionEntity();
        new ModelMapper().map(region, entity);
        return map(repository.findAllByRegionEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreDto> findByMerchantActivePurgedIsNullOrderByIdDesc(TsmKMerchantDto merchant, Integer active, Integer page, Integer size) {
        TsmKMerchantEntity entity = new TsmKMerchantEntity();
        new ModelMapper().map(merchant, entity);
        return map(repository.findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreDto> findBySalesFollowUpActivePurgedIsNullOrderByIdDesc(TsmKUserDto salesFollowUp, Integer active, Integer page, Integer size) {
        TsmKUserEntity entity = new TsmKUserEntity();
        new ModelMapper().map(salesFollowUp, entity);
        return map(repository.findAllBySalesFollowUpEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreDto> findByStoreGradeActivePurgedIsNullOrderByIdDesc(TsmLStoreGradeDto storeGrade, Integer active, Integer page, Integer size) {
        TsmLStoreGradeEntity entity = new TsmLStoreGradeEntity();
        new ModelMapper().map(storeGrade, entity);
        return map(repository.findAllByStoreGradeEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKStoreDto> findByExampleOrderByIdDesc(TsmKStoreDto tsmKStoreDto, Integer page, Integer size) {
        TsmKStoreEntity entity = new TsmKStoreEntity();
        new ModelMapper().map(tsmKStoreDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKStoreDto> findByExampleOrderByIdDesc(TsmKStoreDto tsmKStoreDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKStoreEntity entity = new TsmKStoreEntity();
        new ModelMapper().map(tsmKStoreDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKStoreDto> map(List<TsmKStoreEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreDto> rtn = new ArrayList<>();
        for (TsmKStoreEntity entity: source) {
            TsmKStoreDto dto = new TsmKStoreDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKStoreDto> map(Page<TsmKStoreEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreDto> rtn = new ArrayList<>();
        for (TsmKStoreEntity entity: source) {
            TsmKStoreDto dto = new TsmKStoreDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKStoreEntity> mapReversed(List<TsmKStoreDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreEntity> rtn = new ArrayList<>();
        for (TsmKStoreDto dto: source) {
            TsmKStoreEntity entity = new TsmKStoreEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKStoreEntity> mapReversed(Page<TsmKStoreDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKStoreEntity> rtn = new ArrayList<>();
        for (TsmKStoreDto dto: source) {
            TsmKStoreEntity entity = new TsmKStoreEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}