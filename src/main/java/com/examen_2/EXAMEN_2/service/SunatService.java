package com.examen_2.EXAMEN_2.service;

import com.examen_2.EXAMEN_2.client.DecoletaSunatFeignClient;
import com.examen_2.EXAMEN_2.dto.CompanyResponse;
import com.examen_2.EXAMEN_2.dto.ConsultaResponse;
import com.examen_2.EXAMEN_2.dto.SunatRucResponse;
import com.examen_2.EXAMEN_2.entity.Company;
import com.examen_2.EXAMEN_2.entity.Consulta;
import com.examen_2.EXAMEN_2.enums.ResultadoConsulta;
import com.examen_2.EXAMEN_2.exception.RucInvalidException;
import com.examen_2.EXAMEN_2.mapper.SunatMapper;
import com.examen_2.EXAMEN_2.repository.ConsultaRepository;
import com.examen_2.EXAMEN_2.repository.SunatRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.List;

@Service
public class SunatService {
    private final SunatRepository repo;
    private final DecoletaSunatFeignClient feignClient;
    private final ConsultaRepository consultaRepository;
    @Value("${decoleta.token}")
    private String token;

    public SunatService(SunatRepository repo, DecoletaSunatFeignClient feignClient, ConsultaRepository consultaRepository) {
        this.repo = repo;
        this.feignClient = feignClient;
        this.consultaRepository = consultaRepository;
    }
    @Transactional
    public CompanyResponse obtenerYguardar(String ruc){
        if(ruc ==null || !ruc.matches("\\d{11}"))
            throw new RucInvalidException("Ruc debe tener exactamente 11 digitos");
        try{
            String auth="Bearer "+token;
            SunatRucResponse dto= feignClient.consulta(ruc,auth);
            Company company= repo.findByRuc(ruc).orElseGet(
                    ()->{
                        Company newCompany= new Company();
                        newCompany.setCreatedAt(new Timestamp(System.currentTimeMillis()));
                        return newCompany;
                    });
            SunatMapper.updateEntity(company,dto);
            Company savedCompany= repo.save(company);
            registrarConsulta(savedCompany,ruc,ResultadoConsulta.SUCCESS, null,"200");
            return new CompanyResponse(savedCompany.getRuc(), savedCompany.getRazonSocial(),
                    savedCompany.getEstado().name(),savedCompany.getCondicion().name(),savedCompany.getDireccion(),
                    savedCompany.getUbigeo(),savedCompany.getDepartamento(), savedCompany.getProvincia(),
                    savedCompany.getDistrito(), savedCompany.isEsAgenteRetencion(), savedCompany.isEsBuenContribuyente());
        } catch (Exception e) {
            registrarConsulta(null,ruc,ResultadoConsulta.ERROR,e.getMessage(),"400");
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public List<ConsultaResponse> obtenerHistorial(String ruc){
        return consultaRepository.findByNumeroRucOrderByCreatedAtDesc(ruc).stream()
                .map(this::toResponse)
                .toList();
    }

    private ConsultaResponse toResponse(Consulta consulta){
        return new ConsultaResponse(consulta.getId(),consulta.getResultado().name(),
                consulta.getMensajeError(), consulta.getProviderStatusCode(), consulta.getCreatedAt().toLocalDateTime());
    }

    private void registrarConsulta(Company company, String ruc,
                                   ResultadoConsulta res, String msj,
                                   String status){
        Consulta consulta = new Consulta();
        consulta.setRucConsultado(company);
        consulta.setResultado(res);
        consulta.setMensajeError(msj);
        consulta.setProviderStatusCode(status);
        consulta.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        consulta.setNumeroRuc(ruc);
        consultaRepository.save(consulta);
    }
     /*return repo.findByRuc(ruc).orElseGet(
                ()->{
                    String auth= "Bearer "+token;
                    SunatRucResponse dto= feignClient.consulta(ruc,auth);
                    Company entity= SunatMapper.toEntity(dto);
                    Company save= repo.save(entity);
                    return new CompanyResponse(save.getRuc(),save.getRazonSocial(),save.getEstado(),
                            save.getCondicion(),save.getDireccion(),save.getUbigeo(),
                            save.getDepartamento(), save.getProvincia(), save.getDistrito(), save.isEsAgenteRetencion(),
                            save.isEsBuenContribuyente());
                });*/

}
