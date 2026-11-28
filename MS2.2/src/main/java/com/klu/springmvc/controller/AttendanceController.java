package com.klu.springmvc.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.springmvc.model.Attendance;
import com.klu.springmvc.service.AttendanceService;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping
    public Attendance recordAttendance(
            @RequestBody Attendance attendance) {

        return attendanceService.recordAttendance(attendance);
    }

    @GetMapping
    public List<Attendance> getAllAttendance() {

        return attendanceService.getAllAttendance();
    }

    @GetMapping("/{id}")
    public Optional<Attendance> getAttendanceById(
            @PathVariable Long id) {

        return attendanceService.getAttendanceById(id);
    }

    @GetMapping("/member/{memberId}")
    public List<Attendance> getAttendanceByMemberId(
            @PathVariable Long memberId) {

        return attendanceService
                .getAttendanceByMemberId(memberId);
    }

    @PutMapping("/{id}/status")
    public Attendance updateAttendanceStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return attendanceService
                .updateAttendanceStatus(id, status);
    }
}