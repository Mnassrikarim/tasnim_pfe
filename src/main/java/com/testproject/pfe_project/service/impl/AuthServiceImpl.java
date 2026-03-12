package com.testproject.pfe_project.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.testproject.pfe_project.dto.LoginRequest;
import com.testproject.pfe_project.dto.RegisterRequest;
import com.testproject.pfe_project.dto.UserAccountDTO;
import com.testproject.pfe_project.entity.Role;
import com.testproject.pfe_project.entity.UserAccount;
import com.testproject.pfe_project.repository.UserAccountRepository;
import com.testproject.pfe_project.security.JwtUtil;
import com.testproject.pfe_project.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserAccountRepository userAccountRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    

    @Override
    public UserAccountDTO register(RegisterRequest request) {

        if (userAccountRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (userAccountRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        Long count = userAccountRepository.countClients();
        String refCode = String.format("CL%04d", count + 1);

        UserAccount user = UserAccount.builder()
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .email(request.getEmail())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.CLIENT)
                .refCode(refCode)
                .etat(true)
                .build();

        UserAccount saved = userAccountRepository.save(user);
       return mapToDTO(saved, null);
    }

    @Override
    public UserAccountDTO createAdmin(RegisterRequest request) {

        if (userAccountRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (userAccountRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        Long count = userAccountRepository.countAdmins();
        String refCode = String.format("AD%04d", count + 1);

        UserAccount admin = UserAccount.builder()
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .email(request.getEmail())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ADMIN)
                .refCode(refCode)
                .etat(true)
                .build();

        UserAccount saved = userAccountRepository.saveAndFlush(admin);
        return mapToDTO(saved, null);
    }

    @Override
    public List<UserAccountDTO> getAllUsers() {
        return userAccountRepository.findAll()
                .stream()
                .map(user -> mapToDTO(user, null))
                .collect(Collectors.toList());
    }

    @Override
    public UserAccountDTO getUserById(Long id) {
        UserAccount user = userAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user, null);
    }



    @Override
    public UserAccountDTO login(LoginRequest request) {

        UserAccount user = userAccountRepository
                .findByUsername(request.getUsernameOrEmail())
                .or(() -> userAccountRepository.findByEmail(request.getUsernameOrEmail()))
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        if (!user.getEtat()) {
            throw new RuntimeException("Account is not active");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
        return mapToDTO(user, token);
    }

    private UserAccountDTO mapToDTO(UserAccount user, String token) {
        return UserAccountDTO.builder()
                .refCode(user.getRefCode())
                .nom(user.getNom())
                .prenom(user.getPrenom())
                .email(user.getEmail())
                .username(user.getUsername())
                .role(user.getRole())
                .etat(user.getEtat())
                .token(token)
                .build();
    }
}