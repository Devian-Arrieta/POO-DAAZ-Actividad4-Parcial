package co.edu.udec.poo.devian.arrieta.domain.model;

import java.time.LocalDate;

public class Contrato {

    private int idContrato;
    private LocalDate fechaAlta, fechaBaja;
    private String sedeTrabajo;
    private double porcentajeJornadaLaboral;
    private boolean enPeriodoPrueba;
    private CategoriaContractual categoria;
    private PuestoDestino puestoDestino;

    public Contrato(int idContrato, LocalDate fechaAlta, LocalDate fechaBaja, String sedeTrabajo,
                    double porcentajeJornadaLaboral, boolean enPeriodoPrueba,
                    CategoriaContractual categoria, PuestoDestino puestoDestino) {
        this.idContrato = idContrato;
        this.fechaAlta = fechaAlta;
        this.fechaBaja = fechaBaja;
        this.sedeTrabajo = sedeTrabajo;
        this.setPorcentajeJornadaLaboral(porcentajeJornadaLaboral);
        this.enPeriodoPrueba = enPeriodoPrueba;
        this.categoria = categoria;
        this.puestoDestino = puestoDestino;
    }

    public int getIdContrato() {
        return idContrato;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public String getSedeTrabajo() {
        return sedeTrabajo;
    }

    public void setSedeTrabajo(String sedeTrabajo) {
        this.sedeTrabajo = sedeTrabajo;
    }

    public double getPorcentajeJornadaLaboral() {
        return porcentajeJornadaLaboral;
    }

    public void setPorcentajeJornadaLaboral(double porcentajeJornadaLaboral) {
        if (porcentajeJornadaLaboral < 0 || porcentajeJornadaLaboral > 100) {
            System.out.println("La jornada debe estar entre 0 y 100.");
        } else {
            this.porcentajeJornadaLaboral = porcentajeJornadaLaboral;
        }
    }

    public boolean getEnPeriodoPrueba() {
        return enPeriodoPrueba;
    }

    public void setEnPeriodoPrueba(boolean enPeriodoPrueba) {
        this.enPeriodoPrueba = enPeriodoPrueba;
    }

    public CategoriaContractual getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaContractual categoria) {
        this.categoria = categoria;
    }

    public PuestoDestino getPuestoDestino() {
        return puestoDestino;
    }

    public void setPuestoDestino(PuestoDestino puestoDestino) {
        this.puestoDestino = puestoDestino;
    }
    
    public boolean estaVigente(LocalDate fecha) {
        if (fecha.isBefore(fechaAlta)) {
            return false;
        }
        if (fechaBaja != null) {
            if (fecha.isAfter(fechaBaja)) {
                return false;
            }
        }
        return true;
    }
}
