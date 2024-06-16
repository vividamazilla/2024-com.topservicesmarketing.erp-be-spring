package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKDealAttachmentEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantDealEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKDealAttachmentRepository extends TsmXJpaRangeRepository<TsmKDealAttachmentEntity, Integer> {

    TsmKDealAttachmentEntity findByReference(String reference);

    List<TsmKDealAttachmentEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKDealAttachmentEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKDealAttachmentEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmKDealAttachmentEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKDealAttachmentEntity> findAllByDealEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantDealEntity deal, Integer active, Pageable pageable);

    Page<TsmKDealAttachmentEntity> findAllByOrderByIdDesc(Example<TsmKDealAttachmentEntity> example, Pageable pageable);

}