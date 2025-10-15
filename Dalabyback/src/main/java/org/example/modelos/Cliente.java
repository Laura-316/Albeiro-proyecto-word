package org.example.modelos;

import org.example.dalaby.Usuario;

import java.time.LocalDate;

public class Cliente  extends Usuario {

    private String direccion;

    private Double promedioConsumo;

    private String tarifaAsignada;

    private String estadoServicio;

    private  String tipoServicio;

    private LocalDate fechaInstalacion;

    private String notificacionesActivas;

    private String preferenciaConacto;

    private String estadoMantenimiento;

    private String metodoPago;

    public Cliente() {
    }

    public Cliente(Integer id, String nombre, String apellido, String correoElectronico, Integer telefono, String rol, String clave, String direccion, Double promedioConsumo, String tarifaAsignada, String estadoServicio, String tipoServicio, LocalDate fechaInstalacion, String notificacionesActivas, String preferenciaConacto, String estadoMantenimiento, String metodoPago) {
        super(id, nombre, apellido, correoElectronico, telefono, rol, clave);
        this.direccion = direccion;
        this.promedioConsumo = promedioConsumo;
        this.tarifaAsignada = tarifaAsignada;
        this.estadoServicio = estadoServicio;
        this.tipoServicio = tipoServicio;
        this.fechaInstalacion = fechaInstalacion;
        this.notificacionesActivas = notificacionesActivas;
        this.preferenciaConacto = preferenciaConacto;
        this.estadoMantenimiento = estadoMantenimiento;
        this.metodoPago = metodoPago;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Double getPromedioConsumo() {
        return promedioConsumo;
    }

    public void setPromedioConsumo(Double promedioConsumo) {
        this.promedioConsumo = promedioConsumo;
    }

    public String getTarifaAsignada() {
        return tarifaAsignada;
    }

    public void setTarifaAsignada(String tarifaAsignada) {
        this.tarifaAsignada = tarifaAsignada;
    }

    public String getEstadoServicio() {
        return estadoServicio;
    }

    public void setEstadoServicio(String estadoServicio) {
        this.estadoServicio = estadoServicio;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public LocalDate getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(LocalDate fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public String getNotificacionesActivas() {
        return notificacionesActivas;
    }

    public void setNotificacionesActivas(String notificacionesActivas) {
        this.notificacionesActivas = notificacionesActivas;
    }

    public String getPreferenciaConacto() {
        return preferenciaConacto;
    }

    public void setPreferenciaConacto(String preferenciaConacto) {
        this.preferenciaConacto = preferenciaConacto;
    }

    public String getEstadoMantenimiento() {
        return estadoMantenimiento;
    }

    public void setEstadoMantenimiento(String estadoMantenimiento) {
        this.estadoMantenimiento = estadoMantenimiento;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

}
