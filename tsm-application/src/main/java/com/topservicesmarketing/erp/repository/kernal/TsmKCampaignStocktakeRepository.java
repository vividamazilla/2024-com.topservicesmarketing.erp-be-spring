package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;

/**
 * Created by Tree.Yip on 17/06/2024 02:17:11.
 */
public interface TsmKCampaignStocktakeRepository extends TsmXJpaRangeRepository<TsmKCampaignStocktakeEntity, Integer> {

    TsmKCampaignStocktakeEntity findByReference(String reference);

}