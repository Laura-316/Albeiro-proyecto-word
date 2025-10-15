package org.example.modelos;

import org.example.dalaby.Usuario;

import java.time.LocalDate;

public class Especialista  extends Usuario {

    private Integer codEspecialista;

    private String tituloProfesional;

    private String ultimaCalibracion;

    private String frecueciaMuestreo;

    private String tipoSensorAsignado;

    private String historiaProyectos;

    private LocalDate ultimaVisitaTecnica;

    private String coordinacionMuntidiciplinaria;

    private Boolean informesSeguimientoMensual;

    private Boolean usoDron;

    public Especialista() {
    }

    public Especialista(Integer codEspecialista, String tituloProfesional, String ultimaCalibracion, String frecueciaMuestreo, String tipoSensorAsignado, String historiaProyectos, LocalDate ultimaVisitaTecnica, String coordinacionMuntidiciplinaria, Boolean informesSeguimientoMensual, Boolean usoDron) {
        this.codEspecialista = codEspecialista;
        this.tituloProfesional = tituloProfesional;
        this.ultimaCalibracion = ultimaCalibracion;
        this.frecueciaMuestreo = frecueciaMuestreo;
        this.tipoSensorAsignado = tipoSensorAsignado;
        this.historiaProyectos = historiaProyectos;
        this.ultimaVisitaTecnica = ultimaVisitaTecnica;
        this.coordinacionMuntidiciplinaria = coordinacionMuntidiciplinaria;
        this.informesSeguimientoMensual = informesSeguimientoMensual;
        this.usoDron = usoDron;
    }

    public Integer getCodEspecialista() {
        return codEspecialista;
    }

    public void setCodEspecialista(Integer codEspecialista) {
        this.codEspecialista = codEspecialista;
    }

    public String getTituloProfesional() {
        return tituloProfesional;
    }

    public void setTituloProfesional(String tituloProfesional) {
        this.tituloProfesional = tituloProfesional;
    }

    public String getUltimaCalibracion() {
        return ultimaCalibracion;
    }

    public void setUltimaCalibracion(String ultimaCalibracion) {
        this.ultimaCalibracion = ultimaCalibracion;
    }

    public String getFrecueciaMuestreo() {
        return frecueciaMuestreo;
    }

    public void setFrecueciaMuestreo(String frecueciaMuestreo) {
        this.frecueciaMuestreo = frecueciaMuestreo;
    }

    public String getTipoSensorAsignado() {
        return tipoSensorAsignado;
    }

    public void setTipoSensorAsignado(String tipoSensorAsignado) {
        this.tipoSensorAsignado = tipoSensorAsignado;
    }

    public String getHistoriaProyectos() {
        return historiaProyectos;
    }

    public void setHistoriaProyectos(String historiaProyectos) {
        this.historiaProyectos = historiaProyectos;
    }

    public LocalDate getUltimaVisitaTecnica() {
        return ultimaVisitaTecnica;
    }

    public void setUltimaVisitaTecnica(LocalDate ultimaVisitaTecnica) {
        this.ultimaVisitaTecnica = ultimaVisitaTecnica;
    }

    public String getCoordinacionMuntidiciplinaria() {
        return coordinacionMuntidiciplinaria;
    }

    public void setCoordinacionMuntidiciplinaria(String coordinacionMuntidiciplinaria) {
        this.coordinacionMuntidiciplinaria = coordinacionMuntidiciplinaria;
    }

    public Boolean getInformesSeguimientoMensual() {
        return informesSeguimientoMensual;
    }

    public void setInformesSeguimientoMensual(Boolean informesSeguimientoMensual) {
        this.informesSeguimientoMensual = informesSeguimientoMensual;
    }

    public Boolean getUsoDron() {
        return usoDron;
    }

    public void setUsoDron(Boolean usoDron) {
        this.usoDron = usoDron;
    }
}
