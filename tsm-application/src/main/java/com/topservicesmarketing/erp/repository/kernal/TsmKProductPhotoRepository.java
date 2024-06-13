package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKProductPhotoEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKProductPhotoRepository extends TsmXJpaRangeRepository<TsmKProductPhotoEntity, Integer> {

    TsmKProductPhotoEntity findByReference(String reference);

    List<TsmKProductPhotoEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKProductPhotoEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

//    Page<TsmKProductPhotoEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);
//
//    Page<TsmKProductPhotoEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);

    Page<TsmKProductPhotoEntity> findAllByOrderByIdDesc(Example<TsmKProductPhotoEntity> example, Pageable pageable);

}