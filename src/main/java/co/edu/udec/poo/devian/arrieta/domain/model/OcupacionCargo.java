package co.edu.udec.poo.devian.arrieta.domain.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class OcupacionCargo {

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Cargo cargo;

    public OcupacionCargo(Cargo cargo, LocalDate fechaInicio, LocalDate fechaFin) {
        this.cargo = cargo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public boolean estaActiva(LocalDate fecha) {
        if (fecha.isBefore(fechaInicio)) {
            return false;
        }
        if (fechaFin != null) {
            if (fecha.isAfter(fechaFin)) {
                return false;
            }
        }
        return true;
    }

    public int calcularDiasEnMes(int mes, int anio) {
        LocalDate inicioMes = LocalDate.of(anio, mes, 1);
        LocalDate finMes = inicioMes.withDayOfMonth(inicioMes.lengthOfMonth());

        LocalDate desde = fechaInicio;
        if (desde.isBefore(inicioMes)) {
            desde = inicioMes;
        }
        LocalDate hasta = finMes;
        if (fechaFin != null && fechaFin.isBefore(finMes)) {
            hasta = fechaFin;
        }
        if (desde.isAfter(hasta)) {
            return 0;
        }
        return (int) ChronoUnit.DAYS.between(desde, hasta) + 1;
    }

    public double calcularComplementoEnMes(int mes, int anio) {
        int diasDelMes = LocalDate.of(anio, mes, 1).lengthOfMonth();
        int diasOcupados = calcularDiasEnMes(mes, anio);
        return cargo.getImporteComplemento() * diasOcupados / diasDelMes;
    }
}
