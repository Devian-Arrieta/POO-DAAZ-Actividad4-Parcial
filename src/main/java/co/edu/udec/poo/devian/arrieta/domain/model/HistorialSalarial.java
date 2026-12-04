package co.edu.udec.poo.devian.arrieta.domain.model;

import java.time.LocalDate;

public class HistorialSalarial {

    private LocalDate fechaCambioSalarial;
    private double salarioAnterior;
    private double salarioNuevo;
    private String motivoCambioSalarial;

    public HistorialSalarial(LocalDate fechaCambioSalarial, double salarioAnterior, double salarioNuevo, String motivoCambioSalarial) {
        this.fechaCambioSalarial = fechaCambioSalarial;
        this.salarioAnterior = salarioAnterior;
        this.salarioNuevo = salarioNuevo;
        this.motivoCambioSalarial = motivoCambioSalarial;
    }

    public LocalDate getFechaCambioSalarial() {
        return fechaCambioSalarial;
    }

    public double getSalarioAnterior() {
        return salarioAnterior;
    }

    public double getSalarioNuevo() {
        return salarioNuevo;
    }

    public String getMotivoCambioSalarial() {
        return motivoCambioSalarial;
    }

    public boolean esAumento() {
        if (salarioNuevo > salarioAnterior) {
            return true;
        } else {
            return false;
        }
    }

}
