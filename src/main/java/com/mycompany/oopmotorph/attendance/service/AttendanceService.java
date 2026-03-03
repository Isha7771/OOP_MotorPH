/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oopmotorph.attendance.service;

import com.mycompany.oopmotorph.attendance.model.AttendanceRecord;
import com.mycompany.oopmotorph.attendance.model.AttendanceStatus;
import com.mycompany.oopmotorph.attendance.repository.AttendanceRepository;

import java.time.LocalTime;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AttendanceService {

    private final AttendanceRepository attendanceRepo;

    // Late rule: after 9:00 AM
    private static final LocalTime LATE_CUTOFF = LocalTime.of(9, 0);

    public AttendanceService(AttendanceRepository attendanceRepo) {
        this.attendanceRepo = attendanceRepo;
    }

    // ✅ Only reads existing rows from Attendance.csv (no absents, no autofill)
    public List<AttendanceRecord> getAttendance(String search, LocalDate date, AttendanceStatus statusOrNull) {
        List<AttendanceRecord> raw = attendanceRepo.findAll();

        return raw.stream()
                .filter(r -> date == null || date.equals(r.getDate()))
                .map(this::applyRules)
                .filter(r -> matchesSearch(r, search))
                .filter(r -> matchesStatus(r, statusOrNull))
                .sorted(Comparator.comparing(AttendanceRecord::getEmployeeId))
                .collect(Collectors.toList());
    }

    private AttendanceRecord applyRules(AttendanceRecord r) {
        AttendanceStatus status;
        String remarks;

        if (r.getTimeIn() == null || r.getTimeOut() == null) {
            status = AttendanceStatus.ABSENT;
            remarks = "No time in/out";
        } else if (r.getTimeIn().isAfter(LATE_CUTOFF)) {
            status = AttendanceStatus.LATE;
            remarks = "Late time-in";
        } else {
            status = AttendanceStatus.PRESENT;
            remarks = "On time";
        }

        return new AttendanceRecord(
                r.getEmployeeId(),
                r.getEmployeeName(),
                r.getDate(),
                r.getPosition(),
                r.getTimeIn(),
                r.getTimeOut(),
                status,
                remarks
        );
    }

    private boolean matchesSearch(AttendanceRecord r, String search) {
        if (search == null || search.isBlank()) return true;
        String s = search.trim().toLowerCase();

        return (r.getEmployeeId() != null && r.getEmployeeId().toLowerCase().contains(s))
                || (r.getEmployeeName() != null && r.getEmployeeName().toLowerCase().contains(s))
                || (r.getPosition() != null && r.getPosition().toLowerCase().contains(s));
    }

    private boolean matchesStatus(AttendanceRecord r, AttendanceStatus statusOrNull) {
        if (statusOrNull == null) return true;
        return statusOrNull == r.getStatus();
    }
}