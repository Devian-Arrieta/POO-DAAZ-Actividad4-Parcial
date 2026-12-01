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

    public void setSalarioNuevo(double salarioNuevo) {
        this.salarioNuevo = salarioNuevo;
    }

    public String getMotivoCambioSalarial() {
        return motivoCambioSalarial;
    }

    public void setMotivoCambioSalarial(String motivoCambioSalarial) {
        this.motivoCambioSalarial = motivoCambioSalarial;
    }

    public boolean esAumento() {
        if (salarioNuevo > salarioAnterior) {
            return true;
        } else {
            return false;
        }
    }

}
