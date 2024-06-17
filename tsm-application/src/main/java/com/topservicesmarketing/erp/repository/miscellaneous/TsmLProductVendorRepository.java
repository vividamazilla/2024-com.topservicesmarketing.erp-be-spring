package com.topservicesmarketing.erp.repository.miscellaneous;

import com.topservicesmarketing.erp.jpa.entity.miscellaneous.TsmLProductVendorEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmLProductVendorRepository extends TsmXJpaRangeRepository<TsmLProductVendorEntity, Integer> {

    TsmLProductVendorEntity findByReference(String reference);

    List<TsmLProductVendorEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmLProductVendorEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmLProductVendorEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active);

    Page<TsmLProductVendorEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmLProductVendorEntity> findAllByOrderByIdDesc(Example<TsmLProductVendorEntity> example, Pageable pageable);

}