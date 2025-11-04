package com.apiprojeto.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apiprojeto.Entity.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

}
