package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantDealEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKMerchantDealRepository extends TsmXJpaRangeRepository<TsmKMerchantDealEntity, Integer> {

    TsmKMerchantDealEntity findByReference(String reference);

    List<TsmKMerchantDealEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKMerchantDealEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKMerchantDealEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmKMerchantDealEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKMerchantDealEntity> findAllByMerchantEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKMerchantEntity merchant, Integer active, Pageable pageable);

    Page<TsmKMerchantDealEntity> findAllByOrderByIdDesc(Example<TsmKMerchantDealEntity> example, Pageable pageable);

}