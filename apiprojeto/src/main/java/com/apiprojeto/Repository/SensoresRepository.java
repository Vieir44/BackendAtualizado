package com.apiprojeto.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.apiprojeto.Entity.Sensores;

public interface SensoresRepository extends JpaRepository<Sensores, Long> {

}
