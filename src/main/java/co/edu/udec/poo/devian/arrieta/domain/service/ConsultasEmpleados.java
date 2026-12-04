package co.edu.udec.poo.devian.arrieta.domain.service;

import co.edu.udec.poo.devian.arrieta.domain.model.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class ConsultasEmpleados {

    private List<Empleado> empleados;
    private final int EDAD_JUBILACION = 62;
    private final int ANIOS_ANTES_DE_JUBILACION = 3;

    public ConsultasEmpleados(List<Empleado> empleados) {
        this.empleados = empleados;
    }

    // 1. Empleados con el salario base mas alto
    public List<Empleado> consultarSalarioBaseMasAlto() {
        LocalDate hoy = LocalDate.now();
        double mayor = 0;
        for (Empleado e : empleados) {
            if (e.calcularSueldoBaseActual(hoy) > mayor) {
                mayor = e.calcularSueldoBaseActual(hoy);
            }
        }
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (mayor > 0 && e.calcularSueldoBaseActual(hoy) == mayor) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 2. Empleados con bonificacion por antiguedad (al menos un trienio)
    public List<Empleado> consultarConBonificacionAntiguedad() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (e.calcularNumTrienios(LocalDate.now()) > 0) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 3. Empleados con aumento salarial en el ultimo trimestre
    public List<Empleado> consultarConAumentoUltimoTrimestre() {
        LocalDate desde = LocalDate.now().minusMonths(3);
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            for (HistorialSalarial h : e.getHistorial()) {
                if (h.esAumento() && !h.getFechaCambioSalarial().isBefore(desde)) {
                    resultado.add(e);
                    break;
                }
            }
        }
        return resultado;
    }

    // 4. Empleados que ocupan hoy un cargo de jefatura o gerencia
    public List<Empleado> consultarConCargoDeJefatura() {
        LocalDate hoy = LocalDate.now();
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            for (OcupacionCargo o : e.getOcupaciones()) {
                if (o.estaActiva(hoy) && o.getCargo().isEsJefatura()) {
                    resultado.add(e);
                    break;
                }
            }
        }
        return resultado;
    }

    // 5. Compensacion por condiciones especiales (nocturnidad o festivos)
    public List<Empleado> consultarConCompensacionCondicionesEspeciales() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (tieneNovedad(e, "NOCTURNIDAD") || tieneNovedad(e, "FESTIVO")) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 6. Promovidos en los ultimos seis meses
    public List<Empleado> consultarPromovidosUltimosSeisMeses() {
        LocalDate desde = LocalDate.now().minusMonths(6);
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            for (HistorialSalarial h : e.getHistorial()) {
                if (h.getMotivoCambioSalarial().equals("PROMOCION") && !h.getFechaCambioSalarial().isBefore(desde)) {
                    resultado.add(e);
                    break;
                }
            }
        }
        return resultado;
    }

    // 7. Adelantos de sueldo o prestamos
    public List<Empleado> consultarConAdelantosOPrestamos() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (e.tieneEventoDeTipo("ADELANTO") || e.tieneEventoDeTipo("PRESTAMO")) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 8. Premios o incentivos por desempeno
    public List<Empleado> consultarConPremiosOIncentivos() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (tieneNovedad(e, "PREMIO")) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 9. Descuentos o penalizaciones por errores administrativos
    public List<Empleado> consultarConDescuentosPorErrorAdministrativo() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (e.tieneEventoDeTipo("PENALIZACION") || tienePenalizacionEnNomina(e)) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 10. Reembolsos por viajes de negocios
    public List<Empleado> consultarConReembolsosDeViaje() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (tieneNovedad(e, "REEMBOLSO")) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 11. Seguros de salud o de vida
    public List<Empleado> consultarConSeguros() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (e.tieneEventoDeTipo("SEGURO")) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 12. Capacitacion financiada por la empresa
    public List<Empleado> consultarConCapacitacion() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (e.tieneEventoDeTipo("CAPACITACION")) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 13. Proyectos especiales con compensacion adicional
    public List<Empleado> consultarConProyectosEspeciales() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            for (EventoLaboral ev : e.getEventos()) {
                if (ev.getTipo().equals("PROYECTO") && ev.getImporte() > 0) {
                    resultado.add(e);
                    break;
                }
            }
        }
        return resultado;
    }

    // 14. Proximos a cumplir la edad de jubilacion
    public List<Empleado> consultarProximosAJubilarse() {
        LocalDate hoy = LocalDate.now();
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            int edad = Period.between(e.getFechaNacimiento(), hoy).getYears();
            if (edad >= EDAD_JUBILACION - ANIOS_ANTES_DE_JUBILACION) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 15. Cambios de salario por modificaciones en la legislacion laboral
    public List<Empleado> consultarConCambioPorLegislacion() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            for (HistorialSalarial h : e.getHistorial()) {
                if (h.getMotivoCambioSalarial().equals("LEGISLACION")) {
                    resultado.add(e);
                    break;
                }
            }
        }
        return resultado;
    }

    // 16. Transferidos a otra sede (un contrato termina y el siguiente es en otra sede)
    public List<Empleado> consultarTransferidosDeSede() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (fueTransferido(e)) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 17. Beneficios adicionales (vales de comida, descuentos)
    public List<Empleado> consultarConBeneficiosAdicionales() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (e.tieneEventoDeTipo("BENEFICIO")) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 18. Investigaciones internas por posibles irregularidades en la nomina
    public List<Empleado> consultarConInvestigaciones() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (e.tieneEventoDeTipo("INVESTIGACION")) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 19. Solicitudes de reduccion de jornada o cambio de horario
    public List<Empleado> consultarConSolicitudDeJornada() {
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            if (e.tieneEventoDeTipo("SOLICITUD_JORNADA")) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    // 20. En periodo de prueba (con un contrato vigente en prueba)
    public List<Empleado> consultarEnPeriodoDePrueba() {
        LocalDate hoy = LocalDate.now();
        List<Empleado> resultado = new ArrayList<Empleado>();
        for (Empleado e : empleados) {
            for (Contrato c : e.getContratos()) {
                if (c.estaVigente(hoy) && c.getEnPeriodoPrueba()) {
                    resultado.add(e);
                    break;
                }
            }
        }
        return resultado;
    }

    // ---------- Metodos auxiliares (solo los usa esta clase) ----------

    // Revisa las nominas del empleado buscando una novedad de ese tipo
    private boolean tieneNovedad(Empleado e, String tipo) {
        for (Nomina n : e.getNominas()) {
            for (PercepcionSalarial p : n.getPercepciones()) {
                if (p instanceof PercepcionNovedad) {
                    PercepcionNovedad novedad = (PercepcionNovedad) p;
                    if (novedad.getTipo().equals(tipo)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // Revisa si alguna nomina tiene una deduccion cuyo nombre empieza por PENALIZACION
    private boolean tienePenalizacionEnNomina(Empleado e) {
        for (Nomina n : e.getNominas()) {
            for (DetalleDeduccion d : n.getDeducciones()) {
                if (d.getDeduccion().getNombre().startsWith("PENALIZACION")) {
                    return true;
                }
            }
        }
        return false;
    }

    // Un contrato termino y otro empezo despues en una sede distinta
    private boolean fueTransferido(Empleado e) {
        for (Contrato anterior : e.getContratos()) {
            for (Contrato siguiente : e.getContratos()) {
                if (anterior.getFechaBaja() != null
                        && siguiente.getFechaAlta().isAfter(anterior.getFechaBaja())
                        && !siguiente.getSedeTrabajo().equals(anterior.getSedeTrabajo())) {
                    return true;
                }
            }
        }
        return false;
    }
}