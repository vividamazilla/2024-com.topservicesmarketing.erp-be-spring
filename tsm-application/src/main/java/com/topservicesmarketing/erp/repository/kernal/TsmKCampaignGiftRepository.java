package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignGiftEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:11.
 */
public interface TsmKCampaignGiftRepository extends TsmXJpaRangeRepository<TsmKCampaignGiftEntity, Integer> {

    TsmKCampaignGiftEntity findByReference(String reference);

    TsmKCampaignGiftEntity findOneByCampaignEqualsAndGiftEqualsAndActiveEqualsAndPurgedIsNull(Integer campaign, Integer gift, Integer active);

    List<TsmKCampaignGiftEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKCampaignGiftEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKCampaignGiftEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    List<TsmKCampaignGiftEntity> findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer campaign, Integer active);

    Page<TsmKCampaignGiftEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKCampaignGiftEntity> findAllByCampaignEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer campaign, Integer active, Pageable pageable);

    Page<TsmKCampaignGiftEntity> findAllByGiftEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity gift, Integer active, Pageable pageable);

    Page<TsmKCampaignGiftEntity> findAllByOrderByIdDesc(Example<TsmKCampaignGiftEntity> example, Pageable pageable);

}