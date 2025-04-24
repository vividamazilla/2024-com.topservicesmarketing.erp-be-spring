package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKStaffAttendanceDto;
import com.topservicesmarketing.erp.dto.kernal.TsmKStaffAttendancePhotoDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffAttendancePhotoEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 03/11/2024 22:01:18.
 */
public interface TsmKStaffAttendancePhotoService {

    TsmKStaffAttendancePhotoDto save(TsmKStaffAttendancePhotoDto dto);

    TsmKStaffAttendancePhotoDto remove(Integer id);

    TsmKStaffAttendancePhotoDto remove(String reference);

    TsmKStaffAttendancePhotoDto remove(TsmKStaffAttendancePhotoDto dto);

    TsmKStaffAttendancePhotoDto find(Integer id);

    TsmKStaffAttendancePhotoDto find(String reference);

    List<TsmKStaffAttendancePhotoDto> save(List<TsmKStaffAttendancePhotoDto> dto);

    List<TsmKStaffAttendancePhotoDto> remove(List<TsmKStaffAttendancePhotoDto> dto);

    List<TsmKStaffAttendancePhotoDto> findByIdInOrderByIdDesc(Set<Integer> set);

    List<TsmKStaffAttendancePhotoDto> findByReferenceInOrderByIdDesc(Set<String> set);

    List<TsmKStaffAttendancePhotoDto> findByStaffAttendanceOrderByIdDesc(TsmKStaffAttendanceDto dto);

//      Page<TsmKStaffAttendancePhotoDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);
//
//      Page<TsmKStaffAttendancePhotoDto> findByProductActivePurgedIsNullOrderByIdDesc(TsmKProductDto product, Integer active, Integer page, Integer size);

    Page<TsmKStaffAttendancePhotoDto> findByExampleOrderByIdDesc(TsmKStaffAttendancePhotoDto tsmKStaffAttendancePhotoDto, Integer page, Integer size);

    Page<TsmKStaffAttendancePhotoDto> findByExampleOrderByIdDesc(TsmKStaffAttendancePhotoDto tsmKStaffAttendancePhotoDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

    List<TsmKStaffAttendancePhotoDto> map(List<TsmKStaffAttendancePhotoEntity> source);

    Page<TsmKStaffAttendancePhotoDto> map(Page<TsmKStaffAttendancePhotoEntity> source);

    List<TsmKStaffAttendancePhotoEntity> mapReversed(List<TsmKStaffAttendancePhotoDto> source);

    Page<TsmKStaffAttendancePhotoEntity> mapReversed(Page<TsmKStaffAttendancePhotoDto> source);

}