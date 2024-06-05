package com.topservicesmarketing.erp.service.xtras;

import com.topservicesmarketing.erp.dto.xtras.TsmXExceptionDto;
import com.topservicesmarketing.erp.jpa.entity.xtras.TsmXExceptionEntity;

import java.util.List;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
public interface TsmXExceptionService {

    TsmXExceptionDto findOne(Integer id);

    TsmXExceptionDto findOneByReference(String reference);

    TsmXExceptionDto save(TsmXExceptionDto opXExceptionDto);

    Integer countAll();

    List<TsmXExceptionDto> findAll();

    List<TsmXExceptionDto> findAllPaged(Integer page, Integer size);

    List<TsmXExceptionDto> map(List<TsmXExceptionEntity> source);

    List<TsmXExceptionEntity> mapReversed(List<TsmXExceptionDto> source);
}
