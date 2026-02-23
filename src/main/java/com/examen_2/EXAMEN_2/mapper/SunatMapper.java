package com.examen_2.EXAMEN_2.mapper;

import com.examen_2.EXAMEN_2.dto.SunatRucResponse;
import com.examen_2.EXAMEN_2.entity.Company;
import com.examen_2.EXAMEN_2.enums.CondicionDomicilio;
import com.examen_2.EXAMEN_2.enums.EstadoContribuyente;

import java.sql.Timestamp;

public class SunatMapper {
    public static Company toEntity(SunatRucResponse dto){
        Company company= new Company();
        company.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        return updateEntity(company,dto);
    }
    public static Company updateEntity(Company entity, SunatRucResponse dto){
        entity.setCondicion(CondicionDomicilio.fromString(dto.condicion()));
        entity.setDepartamento(dto.departamento());
        entity.setDireccion(dto.direccion());
        entity.setDistrito(dto.distrito());
        entity.setProvincia(dto.provincia());
        entity.setEsAgenteRetencion(dto.es_agente_retencion());
        entity.setEsBuenContribuyente(dto.es_buen_contribuyente());
        entity.setEstado(EstadoContribuyente.fromString(dto.estado()));
        entity.setRuc(dto.numero_documento());
        entity.setUbigeo(dto.ubigeo());
        entity.setRazonSocial(dto.razon_social());
        return entity;
    }
}
