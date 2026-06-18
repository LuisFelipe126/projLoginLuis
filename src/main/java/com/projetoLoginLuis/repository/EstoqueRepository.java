package com.projetoLoginLuis.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoLoginLuis.entities.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

}