package com.topservicesmarketing.erp.service.kernal.impl.user;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.kernal.TsmKUserRepository;
import com.topservicesmarketing.erp.repository.xtras.specifications.TsmXFieldRange;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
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
public class TsmKUserServiceImpl implements TsmKUserService {

    @Autowired
    private TsmKUserRepository repository;

    @Override
    public TsmKUserDto save(TsmKUserDto dto) {
        ModelMapper mapper = new ModelMapper();
        TsmKUserEntity entity = new TsmKUserEntity();
        mapper.map(dto, entity);
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKUserDto remove(Integer id) {
        Optional<TsmKUserEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            entity.get().setActive(0);
            entity.get().setPurged(new Timestamp(System.currentTimeMillis()));
            TsmKUserDto dto = new TsmKUserDto();
            new ModelMapper().map(repository.save(entity.get()), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKUserDto remove(String reference) {
        TsmKUserEntity entity = repository.findByReference(reference);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        ModelMapper mapper = new ModelMapper();
        TsmKUserDto dto = new TsmKUserDto();
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKUserDto remove(TsmKUserDto dto) {
        TsmKUserEntity entity = new TsmKUserEntity();
        ModelMapper mapper = new ModelMapper();
        mapper.map(dto, entity);
        entity.setActive(0);
        entity.setPurged(new Timestamp(System.currentTimeMillis()));
        mapper.map(repository.save(entity), dto);
        return dto;
    }

    @Override
    public TsmKUserDto find(String reference) {
        TsmKUserEntity entity = repository.findByReference(reference);
        if (entity != null) {
            TsmKUserDto dto = new TsmKUserDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKUserDto find(Integer id) {
        Optional<TsmKUserEntity> entity = repository.findById(id);
        if (entity.orElse(null) != null) {
            TsmKUserDto dto = new TsmKUserDto();
            new ModelMapper().map(entity.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public TsmKUserDto findByIdentifier(String identifier) {
        TsmKUserEntity entity = repository.findByIdentifier(identifier);
        if (entity != null) {
            TsmKUserDto dto = new TsmKUserDto();
            new ModelMapper().map(entity, dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<TsmKUserDto> save(List<TsmKUserDto> dto) {
        List<TsmKUserEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKUserDto> remove(List<TsmKUserDto> dto) {
        for (TsmKUserDto i:dto) {
            i.setActive(0);
            i.setPurged(System.currentTimeMillis());
        }
        List<TsmKUserEntity> entity = mapReversed(dto);
        return map(repository.saveAll(entity));
    }

    @Override
    public List<TsmKUserDto> findByIdInOrderByIdDesc(Set<Integer> set) {
        return map(repository.findAllById(set));
    }

    @Override
    public List<TsmKUserDto> findByReferenceInOrderByIdDesc(Set<String> set) {
        return map(repository.findAllByReferenceInOrderByIdDesc(set));
    }

    @Override
    public Page<TsmKUserDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size) {
        return map(repository.findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKUserDto> findByClientActivePurgedIsNullOrderByIdDesc(TsmKClientDto client, Integer active, Integer page, Integer size) {
        TsmKClientEntity entity = new TsmKClientEntity();
        new ModelMapper().map(client, entity);
        return map(repository.findAllByClientEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(entity, active, new PageRequest(page, size)));
    }

    @Override
    public Page<TsmKUserDto> findByExampleOrderByIdDesc(TsmKUserDto tsmKUserDto, Integer page, Integer size) {
        TsmKUserEntity entity = new TsmKUserEntity();
        new ModelMapper().map(tsmKUserDto, entity);
        return map(repository.findAllByOrderByIdDesc(Example.of(entity), new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public Page<TsmKUserDto> findByExampleOrderByIdDesc(TsmKUserDto tsmKUserDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException {
        TsmKUserEntity entity = new TsmKUserEntity();
        new ModelMapper().map(tsmKUserDto, entity);
        if (dateFrom == null) dateFrom = "1970-01-01";
        if (dateTo == null) dateTo = "2099-12-31";
        List<TsmXFieldRange<? extends Comparable>> fieldRanges = new ArrayList<>();
        fieldRanges.add(new TsmXFieldRange("made", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateFrom + " 00:00:00"), new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTo + " 23:59:59")));
        return map(repository.findByExampleAndRange(Example.of(entity), fieldRanges, new PageRequest(page, size, Sort.by(Sort.Direction.DESC, "id"))));
    }

    @Override
    public List<TsmKUserDto> map(List<TsmKUserEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKUserDto> rtn = new ArrayList<>();
        for (TsmKUserEntity entity: source) {
            TsmKUserDto dto = new TsmKUserDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public Page<TsmKUserDto> map(Page<TsmKUserEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKUserDto> rtn = new ArrayList<>();
        for (TsmKUserEntity entity: source) {
            TsmKUserDto dto = new TsmKUserDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }

    @Override
    public List<TsmKUserEntity> mapReversed(List<TsmKUserDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKUserEntity> rtn = new ArrayList<>();
        for (TsmKUserDto dto: source) {
            TsmKUserEntity entity = new TsmKUserEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }

    @Override
    public Page<TsmKUserEntity> mapReversed(Page<TsmKUserDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKUserEntity> rtn = new ArrayList<>();
        for (TsmKUserDto dto: source) {
            TsmKUserEntity entity = new TsmKUserEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }


    public TsmKUserReducedDto reduce(TsmKUserDto tsmKUserDto) {
        TsmKUserReducedDto dto = new TsmKUserReducedDto();
        new ModelMapper().map(tsmKUserDto, dto);
        return dto;
    }

    public List<TsmKUserReducedDto> reduce(List<TsmKUserDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKUserReducedDto> rtn = new ArrayList<>();
        for (TsmKUserDto dto: source) {
            TsmKUserReducedDto dtoReduced = new TsmKUserReducedDto();
            mapper.map(dto, dtoReduced);
            rtn.add(dtoReduced);
        }
        return rtn;
    }

    public Page<TsmKUserReducedDto> reduce(Page<TsmKUserDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmKUserReducedDto> rtn = new ArrayList<>();
        for (TsmKUserDto dto: source) {
            TsmKUserReducedDto dtoReduced = new TsmKUserReducedDto();
            mapper.map(dto, dtoReduced);
            rtn.add(dtoReduced);
        }
        return new PageImpl<>(rtn, source.getPageable(), source.getTotalElements());
    }
}