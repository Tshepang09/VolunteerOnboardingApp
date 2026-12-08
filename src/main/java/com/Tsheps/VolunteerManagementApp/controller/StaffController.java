package com.Tsheps.VolunteerManagementApp.controller;

import com.Tsheps.VolunteerManagementApp.enums.Role;
import com.Tsheps.VolunteerManagementApp.model.AttendanceRecord;
import com.Tsheps.VolunteerManagementApp.service.AdminService;
import com.Tsheps.VolunteerManagementApp.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
@RequiredArgsConstructor
@Controller
@RequestMapping("/api/kc-onboarding/staff")
public class StaffController {
    private final AttendanceService attendanceService;
    private final AdminService adminService;


    @PatchMapping("/assign-role")
    public ResponseEntity<String> assignVolunteerRole(String email, Role role){
        return ResponseEntity.ok().body(adminService.assignVolunteerRole(email, role));
    }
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
