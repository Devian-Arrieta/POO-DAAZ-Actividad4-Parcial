package co.edu.udec.poo.devian.arrieta.domain.model;

import java.time.LocalDate;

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
}
