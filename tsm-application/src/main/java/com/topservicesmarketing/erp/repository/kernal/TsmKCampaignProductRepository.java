package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;

import java.util.List;

/**
 * Created by Tree.Yip on 17/06/2024 02:17:11.
 */
public interface TsmKCampaignProductRepository extends TsmXJpaRangeRepository<TsmKCampaignProductEntity, Integer> {

    TsmKCampaignProductEntity findByReference(String reference);

    TsmKCampaignProductEntity findByCampaignAndProductAndActiveEquals(Integer campaign, TsmKProductEntity product, Integer active);

    List<TsmKCampaignProductEntity> findByCampaignAndActiveEquals(Integer campaign, Integer active);
}