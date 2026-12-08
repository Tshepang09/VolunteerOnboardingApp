package com.Tsheps.VolunteerManagementApp.controller;

import com.Tsheps.VolunteerManagementApp.model.AttendanceRecord;
import com.Tsheps.VolunteerManagementApp.service.AttendanceService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/kc-volunteers/admin/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping("/attendance")
    public ResponseEntity<List<AttendanceRecord>> getVolunteerAttendance() {
        return ResponseEntity.ok().body(attendanceService.viewVolunteerAttendance());
    }

    @GetMapping("/attendance/{class}")
    public ResponseEntity<List<AttendanceRecord>> getVolunteerAttendanceByClass(@PathVariable String className) {
        return ResponseEntity.ok().body(attendanceService.viewVolunteerAttendance());
    }


    @GetMapping("/attendance/training")
    public ResponseEntity<List<AttendanceRecord>> getVolunteerTraineeAttendance() {
        return ResponseEntity.ok().body(attendanceService.viewVolunteerAttendance());
    }
}
