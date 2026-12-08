package com.Tsheps.VolunteerManagementApp.service.ServiceImpl;

import com.Tsheps.VolunteerManagementApp.dto.VolunteerRequest;
import com.Tsheps.VolunteerManagementApp.enums.Role;
import com.Tsheps.VolunteerManagementApp.exception.VolunteerDoesNotExistException;
import com.Tsheps.VolunteerManagementApp.model.Volunteer;
import com.Tsheps.VolunteerManagementApp.repository.VolunteerRepo;
import com.Tsheps.VolunteerManagementApp.service.AdminService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class AdminServiceImpl implements AdminService {

    private final VolunteerRepo volRepo;

    @Override
    public String assignVolunteerRole(String volunteerEmail, Role role) {
        //Fetch unchanged volunteer data from db
     Volunteer volunteer = volRepo.findByEmail(volunteerEmail)
             .orElseThrow(()-> new VolunteerDoesNotExistException(volunteerEmail));

     //Assign Volunteer with new role
        volunteer.setRole(role);

        //Update Volunteer record with new role
        volRepo.save(volunteer);
        return "Successfully assigned:" + volunteerEmail + " with role: " + role;
    }
}
