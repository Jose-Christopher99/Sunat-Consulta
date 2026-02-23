package com.examen_2.EXAMEN_2.enums;

public enum EstadoContribuyente {
    ACTIVO,
    BAJA,
    SUSPENDIDO,
    DESCONOCIDO;
    public static EstadoContribuyente fromString(String value){
        try{
            return EstadoContribuyente.valueOf(value);
        } catch (IllegalArgumentException e) {
            return DESCONOCIDO;
        }
    }
}
