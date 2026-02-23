package com.examen_2.EXAMEN_2.entity;

import com.examen_2.EXAMEN_2.enums.CondicionDomicilio;
import com.examen_2.EXAMEN_2.enums.EstadoContribuyente;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.sql.Timestamp;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="company")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 11, unique = true)
    private String ruc;
    private String razonSocial;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoContribuyente estado;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CondicionDomicilio condicion;
    @Column(nullable = false)
    private String direccion;
    @Column(nullable = false)
    private String ubigeo;
    @Column(nullable = false)
    private String departamento;
    @Column(nullable = false)
    private String provincia;
    @Column(nullable = false)
    private String distrito;
    @Column(nullable = false)
    private boolean esAgenteRetencion;
    @Column(nullable = false)
    private boolean esBuenContribuyente;
    @Column(nullable = false)
    private Timestamp createdAt;
    @JsonIgnore
    @OneToMany(mappedBy = "rucConsultado", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Consulta> consultas= new HashSet<>();

    /*protected void onCreate(){
        this.createdAt= new Timestamp(System.currentTimeMillis());
    }*/
    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public Set<Consulta> getConsultas() {
        return consultas;
    }

    public void setConsultas(Set<Consulta> consultas) {
        this.consultas = consultas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public EstadoContribuyente getEstado() {
        return estado;
    }

    public void setEstado(EstadoContribuyente estado) {
        this.estado = estado;
    }

    public CondicionDomicilio getCondicion() {
        return condicion;
    }

    public void setCondicion(CondicionDomicilio condicion) {
        this.condicion = condicion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getUbigeo() {
        return ubigeo;
    }

    public void setUbigeo(String ubigeo) {
        this.ubigeo = ubigeo;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public boolean isEsAgenteRetencion() {
        return esAgenteRetencion;
    }

    public void setEsAgenteRetencion(boolean esAgenteRetencion) {
        this.esAgenteRetencion = esAgenteRetencion;
    }

    public boolean isEsBuenContribuyente() {
        return esBuenContribuyente;
    }

    public void setEsBuenContribuyente(boolean esBuenContribuyente) {
        this.esBuenContribuyente = esBuenContribuyente;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
