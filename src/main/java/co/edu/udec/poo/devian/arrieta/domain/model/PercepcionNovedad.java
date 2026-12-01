package co.edu.udec.poo.devian.arrieta.domain.model;

import java.time.LocalDate;

public class PercepcionNovedad extends PercepcionSalarial {

    private String tipo;
    private LocalDate fecha;
    private String motivo;

    public PercepcionNovedad(String descripcion, String tipo, LocalDate fecha, String motivo) {
        super(descripcion);
        this.tipo = tipo;
        this.fecha = fecha;
        this.motivo = motivo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    @Override
    public double calcular(double base) {
        setImporte(base);
        return getImporte();
    }
}