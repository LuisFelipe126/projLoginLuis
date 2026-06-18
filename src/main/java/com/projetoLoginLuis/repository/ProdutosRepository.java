package com.projetoLoginLuis.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoLoginLuis.entities.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

}