package com.examen_2.EXAMEN_2.dto;

import java.time.LocalDateTime;

public record ConsultaResponse(Long id,
                               String resultado,
                               String mensajeError,
                               String providerStatusCode,
                               LocalDateTime createdAt) {
}
