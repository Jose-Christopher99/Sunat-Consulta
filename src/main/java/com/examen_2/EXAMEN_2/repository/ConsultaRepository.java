package com.examen_2.EXAMEN_2.repository;

import com.examen_2.EXAMEN_2.entity.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    List<Consulta> findByNumeroRucOrderByCreatedAtDesc(String ruc);
}
