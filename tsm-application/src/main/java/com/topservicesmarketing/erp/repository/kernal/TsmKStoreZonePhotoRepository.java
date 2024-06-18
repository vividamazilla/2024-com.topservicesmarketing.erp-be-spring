package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.*;
import com.topservicesmarketing.erp.jpa.entity.miscellaneous.*;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 11/06/2024 08:46:11.
 */
public interface TsmKStoreZonePhotoRepository extends TsmXJpaRangeRepository<TsmKStoreZonePhotoEntity, Integer> {

    TsmKStoreZonePhotoEntity findByReference(String reference);

    List<TsmKStoreZonePhotoEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStoreZonePhotoEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKStoreZonePhotoEntity> findAllByStoreZoneEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreZoneEntity storeZone);

    Page<TsmKStoreZonePhotoEntity> findAllByPurgedIsNullOrderByIdDesc(Pageable pageable);

    Page<TsmKStoreZonePhotoEntity> findAllByStoreZoneEqualsAndPurgedIsNullOrderByIdDesc(TsmKStoreZoneEntity storeZone, Pageable pageable);

    Page<TsmKStoreZonePhotoEntity> findAllByOrderByIdDesc(Example<TsmKStoreZonePhotoEntity> example, Pageable pageable);

}