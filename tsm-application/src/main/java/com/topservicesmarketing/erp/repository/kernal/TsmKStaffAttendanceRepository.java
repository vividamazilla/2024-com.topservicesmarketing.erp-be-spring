package com.topservicesmarketing.erp.repository.kernal;

import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffAttendanceEntity;
import com.topservicesmarketing.erp.repository.xtras.TsmXJpaRangeRepository;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:09.
 */
public interface TsmKStaffAttendanceRepository extends TsmXJpaRangeRepository<TsmKStaffAttendanceEntity, Integer> {

    TsmKStaffAttendanceEntity findByReference(String reference);

    List<TsmKStaffAttendanceEntity> findAllByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStaffAttendanceEntity> findAllByReferenceInOrderByIdDesc(Set<String> set);

    Page<TsmKStaffAttendanceEntity> findAllByActiveEqualsAndPurgedIsNullOrderByIdDesc(Integer active, Pageable pageable);

    Page<TsmKStaffAttendanceEntity> findAllByOrderByIdDesc(Example<TsmKStaffAttendanceEntity> example, Pageable pageable);

}