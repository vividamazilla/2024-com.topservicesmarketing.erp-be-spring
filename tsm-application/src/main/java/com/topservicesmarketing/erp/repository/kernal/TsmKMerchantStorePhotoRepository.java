package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStoreZonePhotoEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKMerchantStorePhotoRepository extends TsmXJpaRangeRepository<TsmKStoreZonePhotoEntity, Integer> {

    TsmKStoreZonePhotoEntity findByReference(String reference);

    List<TsmKStoreZonePhotoEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStoreZonePhotoEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKStoreZonePhotoEntity> findAllByPurgedIsNullOrderByIdDesc(Pageable pageable);

    Page<TsmKStoreZonePhotoEntity> findAllByOrderByIdDesc(Example<TsmKStoreZonePhotoEntity> example, Pageable pageable);

}