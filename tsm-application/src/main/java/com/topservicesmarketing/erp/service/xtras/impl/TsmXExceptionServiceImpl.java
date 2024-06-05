package com.topservicesmarketing.erp.service.xtras.impl;

import com.topservicesmarketing.erp.dto.xtras.TsmXExceptionDto;
import com.topservicesmarketing.erp.jpa.entity.xtras.TsmXExceptionEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXExceptionRepository;
import com.topservicesmarketing.erp.service.xtras.TsmXExceptionService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
@Service
public class TsmXExceptionServiceImpl implements TsmXExceptionService {

    @Autowired
    private TsmXExceptionRepository tsmXExceptionRepository;

    @Override
    public TsmXExceptionDto findOne(Integer id) {
        ModelMapper mapper = new ModelMapper();
        TsmXExceptionDto opXExceptionDto = new TsmXExceptionDto();
        mapper.map(tsmXExceptionRepository.findById(id).get(), opXExceptionDto);
        return opXExceptionDto;
    }

    @Override
    public TsmXExceptionDto findOneByReference(String reference) {
        ModelMapper mapper = new ModelMapper();
        TsmXExceptionDto opXExceptionDto = new TsmXExceptionDto();
        mapper.map(tsmXExceptionRepository.findByReference(reference), opXExceptionDto);
        return opXExceptionDto;
    }

    @Override
    public TsmXExceptionDto save(TsmXExceptionDto opXExceptionDto) {
        ModelMapper mapper = new ModelMapper();
        TsmXExceptionEntity tsmXExceptionEntity = new TsmXExceptionEntity();
        mapper.map(opXExceptionDto, tsmXExceptionEntity);
        mapper.map(tsmXExceptionRepository.save(tsmXExceptionEntity), opXExceptionDto);
        return opXExceptionDto;
    }

    @Override
    public Integer countAll() {
        return tsmXExceptionRepository.countAll();
    }

    @Override
    public List<TsmXExceptionDto> findAll() {
        return map(tsmXExceptionRepository.findAllByPurgedIsNullOrderByIdDesc());
    }

    @Override
    public List<TsmXExceptionDto> findAllPaged(Integer page, Integer size) {
        return map(tsmXExceptionRepository.findAllByPurgedIsNullOrderByIdDesc(new PageRequest(page, size)));
    }

    @Override
    public List<TsmXExceptionDto> map(List<TsmXExceptionEntity> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmXExceptionDto> rtn = new ArrayList<>();
        for (TsmXExceptionEntity entity: source) {
            TsmXExceptionDto dto = new TsmXExceptionDto();
            mapper.map(entity, dto);
            rtn.add(dto);
        }
        return rtn;
    }

    @Override
    public List<TsmXExceptionEntity> mapReversed(List<TsmXExceptionDto> source) {
        ModelMapper mapper = new ModelMapper();
        ArrayList<TsmXExceptionEntity> rtn = new ArrayList<>();
        for (TsmXExceptionDto dto: source) {
            TsmXExceptionEntity entity = new TsmXExceptionEntity();
            mapper.map(dto, entity);
            rtn.add(entity);
        }
        return rtn;
    }
}
