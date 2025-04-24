package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffAttendanceEntity;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffAttendancePhotoEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 03/11/2024 22:00:09.
 */
public interface TsmKStaffAttendancePhotoRepository extends TsmXJpaRangeRepository<TsmKStaffAttendancePhotoEntity, Integer> {

    TsmKStaffAttendancePhotoEntity findByReference(String reference);

    List<TsmKStaffAttendancePhotoEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStaffAttendancePhotoEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKStaffAttendancePhotoEntity> findAllByStaffAttendanceEqualsAndPurgedIsNullOrderByIdDesc(Integer entity);

//    Page<TsmKStaffAttendancePhotoEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);
//
//    Page<TsmKStaffAttendancePhotoEntity> findAllByProductEqualsAndActiveEqualsAndPurgedIsNullOrderByIdDesc(TsmKProductEntity product, Integer active, Pageable pageable);

    Page<TsmKStaffAttendancePhotoEntity> findAllByAndPurgedIsNullOrderByIdDesc(Example<TsmKStaffAttendancePhotoEntity> example, Pageable pageable);

}