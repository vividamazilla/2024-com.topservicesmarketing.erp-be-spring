package com.topservicesmarketing.erp.service.kernal;

import com.topservicesmarketing.erp.dto.kernal.TsmKStaffAttendanceDto;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffAttendanceEntity;
import org.springframework.data.domain.Page;

import java.text.ParseException;
import java.util.List;
import java.util.Set;

/**
 * Created by Tree.Yip on 24/04/2024 06:08:40.
 */
public interface TsmKStaffAttendanceService {

      TsmKStaffAttendanceDto save(TsmKStaffAttendanceDto dto);

      TsmKStaffAttendanceDto remove(Integer id);

      TsmKStaffAttendanceDto remove(String reference);

      TsmKStaffAttendanceDto remove(TsmKStaffAttendanceDto dto);

      TsmKStaffAttendanceDto find(Integer id);

      TsmKStaffAttendanceDto find(String reference);

      List<TsmKStaffAttendanceDto> save(List<TsmKStaffAttendanceDto> dto);

      List<TsmKStaffAttendanceDto> remove(List<TsmKStaffAttendanceDto> dto);

      List<TsmKStaffAttendanceDto> findByIdInOrderByIdDesc(Set<Integer> set);

      List<TsmKStaffAttendanceDto> findByReferenceInOrderByIdDesc(Set<String> set);

      Page<TsmKStaffAttendanceDto> findByActivePurgedIsNullOrderByIdDesc(Integer active, Integer page, Integer size);

      Page<TsmKStaffAttendanceDto> findByExampleOrderByIdDesc(TsmKStaffAttendanceDto tsmKStaffAttendanceDto, Integer page, Integer size);

      Page<TsmKStaffAttendanceDto> findByExampleOrderByIdDesc(TsmKStaffAttendanceDto tsmKStaffAttendanceDto, String dateFrom, String dateTo, Integer page, Integer size) throws ParseException;

      List<TsmKStaffAttendanceDto> map(List<TsmKStaffAttendanceEntity> source);

      Page<TsmKStaffAttendanceDto> map(Page<TsmKStaffAttendanceEntity> source);

      List<TsmKStaffAttendanceEntity> mapReversed(List<TsmKStaffAttendanceDto> source);

      Page<TsmKStaffAttendanceEntity> mapReversed(Page<TsmKStaffAttendanceDto> source);

}