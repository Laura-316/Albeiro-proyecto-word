package org.example.modelos;

import org.example.dalaby.Usuario;

public class Administrador  extends Usuario {

    private String responsableArea;

    private Boolean cumplimientoNormativo;

    private Boolean planificacionEstrategica;

    private  String redCotactos;

    private Integer codAdministrador;

    private Integer reunionesMensuales;

    private Boolean archivoDigital;

    private String controlGastos;

    private String cantidadContratistas;

    private String reportesMensuales;

    public Administrador() {
    }

    public Administrador(Integer id, String nombre, String apellido, String correoElectronico, Integer telefono, String rol, String clave, String responsableArea, Boolean cumplimientoNormativo, Boolean planificacionEstrategica, String redCotactos, Integer codAdministrador, Integer reunionesMensuales, Boolean archivoDigital, String controlGastos, String cantidadContratistas, String reportesMensuales) {
        super(id, nombre, apellido, correoElectronico, telefono, rol, clave);
        this.responsableArea = responsableArea;
        this.cumplimientoNormativo = cumplimientoNormativo;
        this.planificacionEstrategica = planificacionEstrategica;
        this.redCotactos = redCotactos;
        this.codAdministrador = codAdministrador;
        this.reunionesMensuales = reunionesMensuales;
        this.archivoDigital = archivoDigital;
        this.controlGastos = controlGastos;
        this.cantidadContratistas = cantidadContratistas;
        this.reportesMensuales = reportesMensuales;
    }

    public String getResponsableArea() {
        return responsableArea;
    }

    public void setResponsableArea(String responsableArea) {
        this.responsableArea = responsableArea;
    }

    public Boolean getCumplimientoNormativo() {
        return cumplimientoNormativo;
    }

    public void setCumplimientoNormativo(Boolean cumplimientoNormativo) {
        this.cumplimientoNormativo = cumplimientoNormativo;
    }

    public Boolean getPlanificacionEstrategica() {
        return planificacionEstrategica;
    }

    public void setPlanificacionEstrategica(Boolean planificacionEstrategica) {
        this.planificacionEstrategica = planificacionEstrategica;
    }

    public String getRedCotactos() {
        return redCotactos;
    }

    public void setRedCotactos(String redCotactos) {
        this.redCotactos = redCotactos;
    }

    public Integer getCodAdministrador() {
        return codAdministrador;
    }

    public void setCodAdministrador(Integer codAdministrador) {
        this.codAdministrador = codAdministrador;
    }

    public Integer getReunionesMensuales() {
        return reunionesMensuales;
    }

    public void setReunionesMensuales(Integer reunionesMensuales) {
        this.reunionesMensuales = reunionesMensuales;
    }

    public Boolean getArchivoDigital() {
        return archivoDigital;
    }

    public void setArchivoDigital(Boolean archivoDigital) {
        this.archivoDigital = archivoDigital;
    }

    public String getControlGastos() {
        return controlGastos;
    }

    public void setControlGastos(String controlGastos) {
        this.controlGastos = controlGastos;
    }

    public String getCantidadContratistas() {
        return cantidadContratistas;
    }

    public void setCantidadContratistas(String cantidadContratistas) {
        this.cantidadContratistas = cantidadContratistas;
    }

    public String getReportesMensuales() {
        return reportesMensuales;
    }

    public void setReportesMensuales(String reportesMensuales) {
        this.reportesMensuales = reportesMensuales;
    }

}
