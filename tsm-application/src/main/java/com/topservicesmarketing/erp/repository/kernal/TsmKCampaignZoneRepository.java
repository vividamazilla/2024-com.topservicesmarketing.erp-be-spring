package com.topservicesmarketing.erp.repository.kernal;


import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKCampaignZoneEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKCampaignZoneRepository extends TsmXJpaRangeRepository<TsmKCampaignZoneEntity, Integer> {

    TsmKCampaignZoneEntity findByReference(String reference);

    List<TsmKCampaignZoneEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKCampaignZoneEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKCampaignZoneEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKCampaignZoneEntity> findAllByOrderByIdDesc(Example<TsmKCampaignZoneEntity> example, Pageable pageable);

}