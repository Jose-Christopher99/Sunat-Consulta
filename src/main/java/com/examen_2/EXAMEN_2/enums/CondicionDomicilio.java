package com.examen_2.EXAMEN_2.enums;

public enum CondicionDomicilio {
    HABIDO,
    NO_HABIDO,
    PENDIENTE,
    DESCONOCIDO;

    public static CondicionDomicilio fromString(String value){
        try{
            return CondicionDomicilio.valueOf(value);
        } catch (IllegalArgumentException e) {
            return DESCONOCIDO;
        }
    }
}
