package com.testproject.pfe_project.service;


import java.util.List;

import com.testproject.pfe_project.dto.LoginRequest;
import com.testproject.pfe_project.dto.RegisterRequest;
import com.testproject.pfe_project.dto.UserAccountDTO;

public interface AuthService {
    UserAccountDTO register(RegisterRequest request);
    UserAccountDTO createAdmin(RegisterRequest request);
    UserAccountDTO login(LoginRequest request);
    List<UserAccountDTO> getAllUsers();
    UserAccountDTO getUserById(Long id);
}