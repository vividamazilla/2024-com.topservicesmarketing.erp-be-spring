package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKCampaignStocktakeDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignStocktakeEntity;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Created by Tree.Yip on 17/06/2024 02:18:18.
 */
public interface TsmKCampaignStocktakeService {

    TsmKCampaignStocktakeDto save(TsmKCampaignStocktakeDto dto);

    TsmKCampaignStocktakeDto remove(Integer id);

    TsmKCampaignStocktakeDto remove(String reference);

    TsmKCampaignStocktakeDto remove(TsmKCampaignStocktakeDto dto);

    TsmKCampaignStocktakeDto find(Integer id);

    TsmKCampaignStocktakeDto find(String reference);

    List<TsmKCampaignStocktakeDto> save(List<TsmKCampaignStocktakeDto> dto);

    List<TsmKCampaignStocktakeDto> remove(List<TsmKCampaignStocktakeDto> dto);

    List<TsmKCampaignStocktakeDto> map(List<TsmKCampaignStocktakeEntity> source);

    Page<TsmKCampaignStocktakeDto> map(Page<TsmKCampaignStocktakeEntity> source);

    List<TsmKCampaignStocktakeEntity> mapReversed(List<TsmKCampaignStocktakeDto> source);

    Page<TsmKCampaignStocktakeEntity> mapReversed(Page<TsmKCampaignStocktakeDto> source);

}