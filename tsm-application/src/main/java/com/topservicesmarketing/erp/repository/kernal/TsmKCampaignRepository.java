package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKClientEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLRegionEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKCampaignRepository extends TsmXJpaRangeRepository<TsmKCampaignEntity, Integer> {

    TsmKCampaignEntity findByReference(String reference);

    List<TsmKCampaignEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKCampaignEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKCampaignEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmKCampaignEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKCampaignEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);

    Page<TsmKCampaignEntity> findAllByClientEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer client, Integer active, Pageable pageable);

    Page<TsmKCampaignEntity> findAllByClientAgentEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer clientAgent, Integer active, Pageable pageable);

    Page<TsmKCampaignEntity> findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantEntity merchant, Integer active, Pageable pageable);

    Page<TsmKCampaignEntity> findAllByTargetRegionEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmLRegionEntity targetRegion, Integer active, Pageable pageable);

    Page<TsmKCampaignEntity> findAllByOrderByIdDesc(Example<TsmKCampaignEntity> example, Pageable pageable);

}