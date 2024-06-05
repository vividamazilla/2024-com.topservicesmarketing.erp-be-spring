package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKMerchantStorePhotoEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKMerchantStorePhotoRepository extends TsmXJpaRangeRepository<TsmKMerchantStorePhotoEntity, Integer> {

    TsmKMerchantStorePhotoEntity findByReference(String reference);

    List<TsmKMerchantStorePhotoEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKMerchantStorePhotoEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKMerchantStorePhotoEntity> findAllByPurgedIsNullOrderByIdDesc(Pageable pageable);

    Page<TsmKMerchantStorePhotoEntity> findAllByOrderByIdDesc(Example<TsmKMerchantStorePhotoEntity> example, Pageable pageable);

}