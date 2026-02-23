package com.examen_2.EXAMEN_2.entity;

import com.examen_2.EXAMEN_2.enums.ResultadoConsulta;
import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name="consulta")
public class Consulta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name="ruc_id", nullable = true)
    private Company rucConsultado;
    @Enumerated(EnumType.STRING)
    private ResultadoConsulta resultado;
    private String numeroRuc;
    private String mensajeError;
    private String providerStatusCode;
    private Timestamp createdAt;

    /*protected void onCreate(){
        this.createdAt= new Timestamp(System.currentTimeMillis());
    }*/

    public String getNumeroRuc() {
        return numeroRuc;
    }

    public void setNumeroRuc(String numeroRuc) {
        this.numeroRuc = numeroRuc;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Company getRucConsultado() {
        return rucConsultado;
    }

    public void setRucConsultado(Company rucConsultado) {
        this.rucConsultado = rucConsultado;
    }

    public ResultadoConsulta getResultado() {
        return resultado;
    }

    public void setResultado(ResultadoConsulta resultado) {
        this.resultado = resultado;
    }

    public String getMensajeError() {
        return mensajeError;
    }

    public void setMensajeError(String mensajeError) {
        this.mensajeError = mensajeError;
    }

    public String getProviderStatusCode() {
        return providerStatusCode;
    }

    public void setProviderStatusCode(String providerStatusCode) {
        this.providerStatusCode = providerStatusCode;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
