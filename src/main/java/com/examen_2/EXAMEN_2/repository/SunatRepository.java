package com.examen_2.EXAMEN_2.repository;

import com.examen_2.EXAMEN_2.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SunatRepository extends JpaRepository<Company, Long> {
    Optional<Company> findByRuc(String ruc);
}
