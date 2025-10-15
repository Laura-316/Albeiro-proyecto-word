package org.example;

import org.example.modelos.Administrador;
import org.example.modelos.Cliente;
import org.example.modelos.Especialista;
import org.example.modelos.Tecnico;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Tecnico tecnicoUno = new Tecnico();
        tecnicoUno.setId(98765);
        tecnicoUno.setNombre("Javier");
        tecnicoUno.setApellido("Gonzalez");
        tecnicoUno.setTelefono(320888111);
        tecnicoUno.setCorreoElectronico("j@gmail.com");
        tecnicoUno.setRol("tecnico");
        tecnicoUno.setClave("j98765");
        tecnicoUno.setEspecilidad("tecnico infraestructura hidraulica");
        tecnicoUno.setZonaAsignada("norte");
        tecnicoUno.setTurno("diurno");
        tecnicoUno.setDisponibilidad (true);
        tecnicoUno.setNumeroIntervercion(4);
        tecnicoUno.setClaseMantenimiento("preventivo- sensores de nivel");
        tecnicoUno.setCantidadInstalacionesTrimestral("2 - zona norte - trimestre 1 - 2025");
        tecnicoUno.setPuntuacionServicio(9);
        tecnicoUno.setEquipoSeguridadAsignado("casco,botas impermeable,chaleco reflectivo,gafas de seguridad, arnes de seguridad, tapabocas N95,guantes diaelctricos");
        tecnicoUno.setCapacidadReportes(true);
        tecnicoUno.setEsperienciaSectorHidrico("3 años de mantenimiento en redes pluviales");


        Cliente clienteUno = new Cliente();
        clienteUno.setId(1234567);
        clienteUno.setNombre("Maria");
        clienteUno.setApellido("Diaz");
        clienteUno.setTelefono(320999444);
        clienteUno.setCorreoElectronico("m@gmail.com");
        clienteUno.setRol("cliente");
        clienteUno.setClave("M1234567");
        clienteUno.setDireccion("barrio los colores");
        clienteUno.setPromedioConsumo(3.5);
        clienteUno.setTarifaAsignada("300 occidente ");
        clienteUno.setEstadoServicio("activo");
        clienteUno.setTipoServicio("mantenimiento");
        clienteUno.setFechaInstalacion(LocalDate.of(2025,1,28));
        clienteUno.setNotificacionesActivas("aviso  revision tecnica programada");
        clienteUno.setPreferenciaConacto("SMS");
        clienteUno.setEstadoMantenimiento("preventivo");
        clienteUno.setMetodoPago("traferencia bancaria");


        Especialista especialistaUno = new Especialista();
        especialistaUno.setId(45678);
        especialistaUno.setNombre("Patricio");
        especialistaUno.setApellido("castrillon");
        especialistaUno.setTelefono(320777333);
        especialistaUno.setCorreoElectronico("p@gmail.com");
        especialistaUno.setRol("especilista ambiental");
        especialistaUno.setClave("P45678");
        especialistaUno.setCodEspecialista(1);
        especialistaUno.setTituloProfesional("Biologo");
        especialistaUno.setUltimaCalibracion("CALIBRACION GENERAL DE SENSORES  DE PH - 7/01/2025");
        especialistaUno.setFrecueciaMuestreo("cada 15 dias");
        especialistaUno.setTipoSensorAsignado("senssor de obtrucion  niveles de liquidos  del flujo del agua");
        especialistaUno.setHistoriaProyectos("control ambiental en obras  hidraulicas municipales");
        especialistaUno.setUltimaVisitaTecnica(LocalDate.of(2025,3,24));
        especialistaUno.setCoordinacionMuntidiciplinaria("supervicion conjunta con tecnicos de mantenimiento, y calidad del agua");
        especialistaUno.setInformesSeguimientoMensual(true);
        especialistaUno.setUsoDron(true);


        Administrador administradorUno = new Administrador();
        administradorUno.setId(345678);
        administradorUno.setNombre("Alejandra");
        administradorUno.setApellido("Gusman");
        administradorUno.setTelefono(310777222);
        administradorUno.setCorreoElectronico("a@hotmail.com");
        administradorUno.setRol("administrador");
        administradorUno.setClave("A345678");
        administradorUno.setResponsableArea("gestion de personal");
        administradorUno.setCumplimientoNormativo(true);
        administradorUno.setPlanificacionEstrategica(true);
        administradorUno.setRedCotactos("empresa de mantenimiento hidraulico y distribucion de insumo pluviles, Carlos Piedradita, 320555111 - sesorres");
        administradorUno.setCodAdministrador(326);
        administradorUno.setReunionesMensuales(10);
        administradorUno.setArchivoDigital(false);
        administradorUno.setControlGastos("gasto total U3: 12.500.000 - bajo presupuesto en 8%");
        administradorUno.setCantidadContratistas("5  contratistas en mantenimiento y monitoreo");
        administradorUno.setReportesMensuales("automatizacion parcial de  reportes tecnicos");


    }

}