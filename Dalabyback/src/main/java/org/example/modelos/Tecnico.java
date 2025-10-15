package org.example.modelos;

import org.example.dalaby.Usuario;

public class Tecnico  extends Usuario {

    private String especilidad;

    private String zonaAsignada;

    private String turno;

    private Boolean disponibilidad;

    private Integer numeroIntervercion;

    private String claseMantenimiento;

    private String cantidadInstalacionesTrimestral;

    private Integer puntuacionServicio;

    private String equipoSeguridadAsignado;

    private  Boolean capacidadReportes;

    private String esperienciaSectorHidrico;

    public Tecnico() {
    }

    public Tecnico(Integer id, String nombre, String apellido, String correoElectronico, Integer telefono, String rol, String clave, String especilidad, String zonaAsignada, String turno, Boolean disponibilidad, Integer numeroIntervercion, String claseMantenimiento, String cantidadInstalacionesTrimestral, Integer puntuacionServicio, String equipoSeguridadAsignado, Boolean capacidadReportes, String esperienciaSectorHidrico) {
        super(id, nombre, apellido, correoElectronico, telefono, rol, clave);
        this.especilidad = especilidad;
        this.zonaAsignada = zonaAsignada;
        this.turno = turno;
        this.disponibilidad = disponibilidad;
        this.numeroIntervercion = numeroIntervercion;
        this.claseMantenimiento = claseMantenimiento;
        this.cantidadInstalacionesTrimestral = cantidadInstalacionesTrimestral;
        this.puntuacionServicio = puntuacionServicio;
        this.equipoSeguridadAsignado = equipoSeguridadAsignado;
        this.capacidadReportes = capacidadReportes;
        this.esperienciaSectorHidrico = esperienciaSectorHidrico;
    }

    public String getEspecilidad() {
        return especilidad;
    }

    public void setEspecilidad(String especilidad) {
        this.especilidad = especilidad;
    }

    public String getZonaAsignada() {
        return zonaAsignada;
    }

    public void setZonaAsignada(String zonaAsignada) {
        this.zonaAsignada = zonaAsignada;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public Boolean getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(Boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public Integer getNumeroIntervercion() {
        return numeroIntervercion;
    }

    public void setNumeroIntervercion(Integer numeroIntervercion) {
        this.numeroIntervercion = numeroIntervercion;
    }

    public String getClaseMantenimiento() {
        return claseMantenimiento;
    }

    public void setClaseMantenimiento(String claseMantenimiento) {
        this.claseMantenimiento = claseMantenimiento;
    }

    public String getCantidadInstalacionesTrimestral() {
        return cantidadInstalacionesTrimestral;
    }

    public void setCantidadInstalacionesTrimestral(String cantidadInstalacionesTrimestral) {
        this.cantidadInstalacionesTrimestral = cantidadInstalacionesTrimestral;
    }

    public Integer getPuntuacionServicio() {
        return puntuacionServicio;
    }

    public void setPuntuacionServicio(Integer puntuacionServicio) {
        this.puntuacionServicio = puntuacionServicio;
    }

    public String getEquipoSeguridadAsignado() {
        return equipoSeguridadAsignado;
    }

    public void setEquipoSeguridadAsignado(String equipoSeguridadAsignado) {
        this.equipoSeguridadAsignado = equipoSeguridadAsignado;
    }

    public Boolean getCapacidadReportes() {
        return capacidadReportes;
    }

    public void setCapacidadReportes(Boolean capacidadReportes) {
        this.capacidadReportes = capacidadReportes;
    }

    public String getEsperienciaSectorHidrico() {
        return esperienciaSectorHidrico;
    }

    public void setEsperienciaSectorHidrico(String esperienciaSectorHidrico) {
        this.esperienciaSectorHidrico = esperienciaSectorHidrico;
    }
}
