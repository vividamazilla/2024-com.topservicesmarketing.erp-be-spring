package com.topservicesmarketing.erp.service.kernal.impl;


import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.dto.miscellaneous.TsmLMerchantGradeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLMerchantGradeEntity;
import com.topservicesmarketing.erp.repository.kernal.TsmKMerchantRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.TsmKMerchantService;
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
public class TsmKMerchantServiceImpl implements TsmKMerchantService {

    @Autowired
    private TsmKMerchantRepository repository;

    @Override
    public TsmKMerchantDto save(TsmKMerchantDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantEntity entity = new TsmKMerchantEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantDto remove(Integer id) {
        Optional<TsmKMerchantEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKMerchantDto dto = new TsmKMerchantDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantDto remove(String reference) {
        TsmKMerchantEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKMerchantDto dto = new TsmKMerchantDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantDto remove(TsmKMerchantDto dto) {
        TsmKMerchantEntity entity = new TsmKMerchantEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKMerchantDto find(String reference) {
        TsmKMerchantEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKMerchantDto dto = new TsmKMerchantDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKMerchantDto find(Integer id) {
        Optional<TsmKMerchantEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKMerchantDto dto = new TsmKMerchantDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKMerchantDto> save(List<TsmKMerchantDto> dto) {
        List<TsmKMerchantEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantDto> remove(List<TsmKMerchantDto> dto) {
        for (TsmKMerchantDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKMerchantEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKMerchantDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKMerchantDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKMerchantDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKMerchantDto> findBySalesReferrerActivePurgedIsNullOrderByIdDesc(TsmKUserDto salesReferrer, Integer active, Integer page, Integer size) {
        TsmKUserEntity entity = new TsmKUserEntity();
        new ModelMapper().map(salesReferrer, entity);
        return map(repository.findAllBySalesReferrerEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKMerchantDto> findBySalesFollowUpActivePurgedIsNullOrderByIdDesc(TsmKUserDto salesFollowUp, Integer active, Integer page, Integer size) {
        TsmKUserEntity entity = new TsmKUserEntity();
        new ModelMapper().map(salesFollowUp, entity);
        return map(repository.findAllBySalesFollowUpEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKMerchantDto> findByMerchantGradeActivePurgedIsNullOrderByIdDesc(TsmLMerchantGradeDto merchantGrade, Integer active, Integer page, Integer size) {
        TsmLMerchantGradeEntity entity = new TsmLMerchantGradeEntity();
        new ModelMapper().map(merchantGrade, entity);
        return map(repository.findAllByMerchantGradeEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

      @Override
    public Page<TsmKMerchantDto> findByExampleOrderByIdDesc(TsmKMerchantDto tsmKMerchantDto, Integer page, Integer size) {
        TsmKMerchantEntity entity = new TsmKMerchantEntity();
        new ModelMapper().map(tsmKMerchantDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKMerchantDto> findByExampleOrderByIdDesc(TsmKMerchantDto tsmKMerchantDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKMerchantEntity entity = new TsmKMerchantEntity();
        new ModelMapper().map(tsmKMerchantDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKMerchantDto> map(List<TsmKMerchantEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantDto> rtn = new ArrayList<>();
        for (TsmKMerchantEntity entity: source) {
            TsmKMerchantDto dto = new TsmKMerchantDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantDto> map(Page<TsmKMerchantEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantDto> rtn = new ArrayList<>();
        for (TsmKMerchantEntity entity: source) {
            TsmKMerchantDto dto = new TsmKMerchantDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKMerchantEntity> mapReversed(List<TsmKMerchantDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantEntity> rtn = new ArrayList<>();
        for (TsmKMerchantDto dto: source) {
            TsmKMerchantEntity entity = new TsmKMerchantEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKMerchantEntity> mapReversed(Page<TsmKMerchantDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKMerchantEntity> rtn = new ArrayList<>();
        for (TsmKMerchantDto dto: source) {
            TsmKMerchantEntity entity = new TsmKMerchantEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}