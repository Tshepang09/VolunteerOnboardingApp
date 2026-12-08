package com.Tsheps.VolunteerManagementApp.service;


import com.Tsheps.VolunteerManagementApp.dto.VolunteerRequest;
import com.Tsheps.VolunteerManagementApp.enums.Role;
import org.springframework.stereotype.Service;

@Service
public interface AdminService {
public String assignVolunteerRole(String volunteerEmail, Role role);
}
