package com.projetoLoginLuis.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoLoginLuis.entities.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	Login findByUsername(String username);
}