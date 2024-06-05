package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantDealAttachmentEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKMerchantDealAttachmentRepository extends TsmXJpaRangeRepository<TsmKMerchantDealAttachmentEntity, Integer> {

    TsmKMerchantDealAttachmentEntity findByReference(String reference);

    List<TsmKMerchantDealAttachmentEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKMerchantDealAttachmentEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKMerchantDealAttachmentEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKMerchantDealAttachmentEntity> findAllByOrderByIdDesc(Example<TsmKMerchantDealAttachmentEntity> example, Pageable pageable);

}