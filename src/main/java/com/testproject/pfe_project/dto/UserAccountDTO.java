package com.testproject.pfe_project.dto;

import com.testproject.pfe_project.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserAccountDTO {
    private String refCode;
    private String nom;
    private String prenom;
    private String email;
    private String username;
    private Role role;
    private Boolean etat;
    private String token;
}