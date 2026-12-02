package co.edu.udec.poo.devian.arrieta.domain.model;

import java.time.LocalDate;

public class EventoLaboral {

    /*
    tipo: "ADELANTO", "PRESTAMO", "SEGURO", "BENEFICIO", "CAPACITACION",
           "PROYECTO", "INVESTIGACION", "SOLICITUD_JORNADA" "PENALIZACION"
     */
    private String tipo;
    private LocalDate fecha;
    private String descripcion;
    private double importe;     // 0 si no tiene valor en dinero
    private String estado;      // "Pendiente", "Aprobado", "Rechazado", "Cerrado"

    public EventoLaboral(String tipo, LocalDate fecha, String descripcion, double importe) {
        this.tipo = tipo;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.importe = importe;
        this.estado = "Pendiente";
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getImporte() {
        return importe;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}