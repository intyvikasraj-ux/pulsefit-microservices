package com.klu.springmvc.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.springmvc.model.Attendance;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

}