package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignProductDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKProductDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignProductEntity;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Created by Tree.Yip on 17/06/2024 02:18:18.
 */
public interface TsmKCampaignProductService {

    TsmKCampaignProductDto save(TsmKCampaignProductDto dto);

    TsmKCampaignProductDto remove(Integer id);

    TsmKCampaignProductDto remove(String reference);

    TsmKCampaignProductDto remove(TsmKCampaignProductDto dto);

    TsmKCampaignProductDto find(Integer id);

    TsmKCampaignProductDto find(String reference);

    TsmKCampaignProductDto find(Integer campaign, TsmKProductDto product);

    List<TsmKCampaignProductDto> findByCampaign(TsmKCampaignDto campaignDto);

    List<TsmKCampaignProductDto> save(List<TsmKCampaignProductDto> dto);

    List<TsmKCampaignProductDto> remove(List<TsmKCampaignProductDto> dto);

    List<TsmKCampaignProductDto> map(List<TsmKCampaignProductEntity> source);

    Page<TsmKCampaignProductDto> map(Page<TsmKCampaignProductEntity> source);

    List<TsmKCampaignProductEntity> mapReversed(List<TsmKCampaignProductDto> source);

    Page<TsmKCampaignProductEntity> mapReversed(Page<TsmKCampaignProductDto> source);

}