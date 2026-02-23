package com.examen_2.EXAMEN_2.controller;

import com.examen_2.EXAMEN_2.dto.CompanyResponse;
import com.examen_2.EXAMEN_2.dto.ConsultaResponse;
import com.examen_2.EXAMEN_2.service.SunatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sunat/ruc")
public class SunatController {
    private final SunatService sunatService;

    public SunatController(SunatService sunatService) {
        this.sunatService = sunatService;
    }
    @GetMapping("/{ruc}")
    public ResponseEntity<CompanyResponse> consultarYguardar(@PathVariable String ruc){
        return ResponseEntity.ok(sunatService.obtenerYguardar(ruc));
    }

    @GetMapping("/{ruc}/consultas")
    public ResponseEntity<List<ConsultaResponse>> historial(@PathVariable String ruc){
        return ResponseEntity.ok(sunatService.obtenerHistorial(ruc));
    }
}
