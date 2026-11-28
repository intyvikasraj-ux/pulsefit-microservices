package com.klu.springmvc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.springmvc.model.Attendance;
import com.klu.springmvc.repo.AttendanceRepository;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    public Attendance recordAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public Optional<Attendance> getAttendanceById(Long id) {
        return attendanceRepository.findById(id);
    }

    public List<Attendance> getAttendanceByMemberId(Long memberId) {
        return attendanceRepository.findAll()
                .stream()
                .filter(a -> a.getMemberId().equals(memberId))
                .toList();
    }

    public Attendance updateAttendanceStatus(Long id, String status) {

        Optional<Attendance> optional =
                attendanceRepository.findById(id);

        if (optional.isPresent()) {
            Attendance attendance = optional.get();
            attendance.setStatus(status);

            return attendanceRepository.save(attendance);
        }

        return null;
    }
}