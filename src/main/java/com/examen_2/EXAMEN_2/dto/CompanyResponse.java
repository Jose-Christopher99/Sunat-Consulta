package com.examen_2.EXAMEN_2.dto;

import java.util.List;

public record CompanyResponse(
        String ruc,
        String razonSocial,
        String estado,
        String condicion,
        String direccion,
        String ubigeo,
        String departamento,
        String provincia,
        String distrito,
        boolean esAgenteRetencion,
        boolean esBuenContribuyente
        //List<ConsultaResponse> historial
) {
}
