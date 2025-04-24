package com.topservicesmarketing.erp.controller;

import com.topservicesmarketing.erp.dto.kernal.*;
import com.topservicesmarketing.erp.exception.TsmErrors;
import com.topservicesmarketing.erp.exception.TsmException;
import com.topservicesmarketing.erp.jpa.entity.kernal.TsmKStaffAttendanceEntity;
import com.topservicesmarketing.erp.service.kernal.*;
import com.topservicesmarketing.erp.service.kernal.user.TsmKUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.StandardPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.text.ParseException;
import java.util.List;

/**
 * Created by Tree.Yip on 11/06/2024 08:44:49.
 */
@RestController
@RequestMapping("/staff")
@Api(value = "TsmKStaff API Endpoint", description = "TsmKStaff API Endpoint")
public class TsmKStaffEndpoint {

    @Autowired
    TsmKUserService tsmKUserService;

    @Autowired
    TsmKStaffRosterService tsmKStaffRosterService;

    @Autowired
    TsmKStaffAttendanceService tsmKStaffAttendanceService;

    @Autowired
    TsmKStaffAttendancePhotoService tsmKStaffAttendancePhotoService;

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER', 'TSM_ROLE_FM')")
    @RequestMapping(value = "", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKStaff")
    public TsmKUserDto find() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto kUserDto = tsmKUserService.findByIdentifier(auth.getName());
        return kUserDto;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER', 'TSM_ROLE_FM')")
    @RequestMapping(value = "", method = RequestMethod.PUT)
    @ApiOperation("Find the TsmKStaff")
    public TsmKUserDto save(@RequestBody TsmKUserDto userDto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto thatUserDto = tsmKUserService.findByIdentifier(auth.getName());

        if (!thatUserDto.getPassword().equals(userDto.getPassword())) {
            thatUserDto.setPassword(new StandardPasswordEncoder().encode(userDto.getPassword()));
        }

        thatUserDto.setName(userDto.getName());
        thatUserDto.setEmail(userDto.getEmail());
        thatUserDto.setContact(userDto.getContact());
        thatUserDto.setAvatar(userDto.getAvatar());
        thatUserDto.setAltText(userDto.getAltText());
        thatUserDto = tsmKUserService.save(thatUserDto);
        thatUserDto = tsmKUserService.find(thatUserDto.getId());

        return thatUserDto;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER', 'TSM_ROLE_FM')")
    @RequestMapping(value = "/roster", method = RequestMethod.GET)
    @ApiOperation("Find the Current TsmKStaffRoster")
    public TsmKStaffRosterDto findStaffRoster() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto thatUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKStaffRosterDto staffRosterDto = tsmKStaffRosterService.findFirstByDutyDateGreaterThanEqualOOrderByDutyDateAsc(thatUserDto, new Date(System.currentTimeMillis()));
        if (staffRosterDto != null) {
            staffRosterDto.setUser(null);
            staffRosterDto.getCampaignZone().setProduct(null);
            staffRosterDto.getCampaignZone().setClient(null);
            staffRosterDto.getCampaignZone().setClientAgent(null);
            return staffRosterDto;
        }
        return null;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER', 'TSM_ROLE_FM')")
    @RequestMapping(value = "/roster/from/{from_timestamp}/to/{to_timestamp}", method = RequestMethod.GET)
    @ApiOperation("Find the TsmKStaffRoster")
    public List<TsmKStaffRosterDto> findStaffRoster(@PathVariable Long from_timestamp, @PathVariable Long to_timestamp) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto thatUserDto = tsmKUserService.findByIdentifier(auth.getName());

        List<TsmKStaffRosterDto> staffRosterDtoList = tsmKStaffRosterService.findByDutyDateBetweenOrderByDutyDateDesc(thatUserDto, new Date(from_timestamp), new Date(to_timestamp));
        for (TsmKStaffRosterDto staffRosterDto: staffRosterDtoList) {
            staffRosterDto.setUser(null);
            staffRosterDto.getCampaignZone().setProduct(null);
            staffRosterDto.getCampaignZone().setClient(null);
            staffRosterDto.getCampaignZone().setClientAgent(null);
        }
        return staffRosterDtoList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER', 'TSM_ROLE_FM')")
    @RequestMapping(value = "/attendance", method = RequestMethod.POST)
    @ApiOperation("Save the TsmKStaffAttendance")
    public TsmKStaffAttendanceDto saveStaffAttendance(@RequestBody TsmKStaffAttendanceDto attendanceDto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto thatUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKStaffRosterDto rosterDto = tsmKStaffRosterService.find(attendanceDto.getStaffRoster().getReference());
        if (rosterDto == null) {
            throw new TsmException(TsmErrors.TSM_K_STAFF_ROSTER_NOT_EXISTS);
        }
        if (rosterDto.getUser().getId().intValue() != thatUserDto.getId().intValue()) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        attendanceDto.setUser(thatUserDto);
        attendanceDto.setStaffRoster(rosterDto);
        attendanceDto.setCampaign(rosterDto.getCampaign());
        attendanceDto.setCampaignZone(rosterDto.getCampaignZone());
        attendanceDto.setClock(System.currentTimeMillis());
        attendanceDto.setGeoSystem(TsmKStaffAttendanceEntity.GeoSystem.GOOGLE);
        attendanceDto.setMade(System.currentTimeMillis());
        attendanceDto.setActive(1);
        attendanceDto = tsmKStaffAttendanceService.save(attendanceDto);
        attendanceDto = tsmKStaffAttendanceService.find(attendanceDto.getId());

        return attendanceDto;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER', 'TSM_ROLE_FM')")
    @RequestMapping(value = "/attendance/from/{from_timestamp}/to/{to_timestamp}", method = RequestMethod.GET)
    @ApiOperation("Find the StaffAttendance")
    public List<TsmKStaffAttendanceDto> saveStaffAttendance(@PathVariable Long from_timestamp, @PathVariable Long to_timestamp) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto thatUserDto = tsmKUserService.findByIdentifier(auth.getName());
        List<TsmKStaffAttendanceDto> attendanceDtoList = tsmKStaffAttendanceService.findAllByUserClockBetweenOrderByIdDesc(thatUserDto, from_timestamp, to_timestamp);
        for (TsmKStaffAttendanceDto attendanceDto: attendanceDtoList) {
            attendanceDto.setUser(null);
            attendanceDto.setStaffRoster(null);
            attendanceDto.setCampaign(null);
            attendanceDto.getCampaignZone().setProduct(null);
        }
        return attendanceDtoList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER', 'TSM_ROLE_FM')")
    @RequestMapping(value = "/attendance/{reference}/photo", method = RequestMethod.GET)
    @ApiOperation("Find the StaffAttendance Extra Photo")
    public List<TsmKStaffAttendancePhotoDto> saveStaffAttendancePhoto(@PathVariable String reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto thatUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKStaffAttendanceDto attendanceDto = tsmKStaffAttendanceService.find(reference);
        if (attendanceDto == null) {
            throw new TsmException(TsmErrors.TSM_K_STAFF_ATTENDANCE_NOT_EXISTS);
        }
        if (attendanceDto.getUser().getId().intValue() != thatUserDto.getId().intValue()) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        List<TsmKStaffAttendancePhotoDto> photoDtoList = tsmKStaffAttendancePhotoService.findByStaffAttendanceOrderByIdDesc(attendanceDto);
        return photoDtoList;
    }

    @PreAuthorize("hasAnyRole('TSM_ROLE_ADMIN', 'TSM_ROLE_PROMOTER', 'TSM_ROLE_FM')")
    @RequestMapping(value = "/attendance/{reference}/photo", method = RequestMethod.PUT)
    @ApiOperation("Replace the StaffAttendance Extra Photo")
    public List<TsmKStaffAttendancePhotoDto> saveStaffAttendancePhoto(@PathVariable String reference, @RequestBody List<TsmKStaffAttendancePhotoDto> staffAttendancePhotoDtoList) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        TsmKUserDto thatUserDto = tsmKUserService.findByIdentifier(auth.getName());

        TsmKStaffAttendanceDto attendanceDto = tsmKStaffAttendanceService.find(reference);
        if (attendanceDto == null) {
            throw new TsmException(TsmErrors.TSM_K_STAFF_ROSTER_NOT_EXISTS);
        }
        if (attendanceDto.getUser().getId().intValue() != thatUserDto.getId().intValue()) {
            throw new TsmException(TsmErrors.TSM_ACCESS_IS_DENIED);
        }

        for (TsmKStaffAttendancePhotoDto dto: staffAttendancePhotoDtoList) {
            dto.setStaffAttendance(attendanceDto.getId());
            dto.setMade(System.currentTimeMillis());
        }

        List<TsmKStaffAttendancePhotoDto> photoDtoList = tsmKStaffAttendancePhotoService.findByStaffAttendanceOrderByIdDesc(attendanceDto);
        tsmKStaffAttendancePhotoService.remove(photoDtoList);
        tsmKStaffAttendancePhotoService.save(staffAttendancePhotoDtoList);
        staffAttendancePhotoDtoList = tsmKStaffAttendancePhotoService.findByStaffAttendanceOrderByIdDesc(attendanceDto);

        return staffAttendancePhotoDtoList;
    }
}