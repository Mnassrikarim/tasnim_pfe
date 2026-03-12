package com.testproject.pfe_project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.testproject.pfe_project.entity.UserAccount;

@Repository
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

    Optional<UserAccount> findByEmail(String email);
    Optional<UserAccount> findByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

    @Query("SELECT COUNT(u) FROM UserAccount u WHERE u.role = 'ADMIN'")
    Long countAdmins();

    @Query("SELECT COUNT(u) FROM UserAccount u WHERE u.role = 'CLIENT'")
    Long countClients();
}