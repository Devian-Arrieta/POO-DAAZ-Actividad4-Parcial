package co.edu.udec.poo.devian.arrieta.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Nomina {

    private int mesNomina, anioNomina;
    private LocalDate fechaEmision;
    private String estado;           // Borrador, Pendiente de aprobación, Aprobada, Emitida
    private double liquidoAPagar;
    private List<PercepcionSalarial> percepciones;
    private List<DetalleDeduccion> deducciones;


    private static final String BORRADOR = "Borrador";
    private static final String PENDIENTE = "Pendiente de aprobación";
    private static final String APROBADA = "Aprobada";
    private static final String EMITIDA = "Emitida";


    public Nomina(int mesNomina, int anioNomina) {
        this.mesNomina = mesNomina;
        this.anioNomina = anioNomina;
        this.estado = BORRADOR;
        this.liquidoAPagar = 0;
        this.percepciones = new ArrayList<PercepcionSalarial>();
        this.deducciones = new ArrayList<DetalleDeduccion>();
    }

    public int getMesNomina() {
        return mesNomina;
    }

    public void setMesNomina(int mesNomina) {
        this.mesNomina = mesNomina;
    }

    public int getAnioNomina() {
        return anioNomina;
    }

    public void setAnioNomina(int anioNomina) {
        this.anioNomina = anioNomina;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double getLiquidoAPagar() {
        return liquidoAPagar;
    }

    public List<PercepcionSalarial> getPercepciones() {
        return percepciones;
    }

    public List<DetalleDeduccion> getDeducciones() {
        return deducciones;
    }

    public void agregarPercepcion(PercepcionSalarial percepcion) {
        percepciones.add(percepcion);
    }

    public void agregarDeduccion(DetalleDeduccion detalle) {
        deducciones.add(detalle);
    }

    public double calcularTotalPercepciones() {
        double total;
        total = 0;
        for (PercepcionSalarial percepcion : percepciones) {
            total = total + percepcion.getImporte();
        }
        return total;
    }

    public double calcularTotalDeducciones() {
        double total;
        total = 0;
        for (DetalleDeduccion detalle : deducciones) {
            total = total + detalle.getImporte();
        }
        return total;
    }

    public void generarNomina() {
        double totalPercepciones;
        double totalDeducciones;

        totalPercepciones = calcularTotalPercepciones();

        for (DetalleDeduccion detalle : deducciones) {
            detalle.setBase(totalPercepciones);
            detalle.calcular();
        }

        totalDeducciones = calcularTotalDeducciones();
        liquidoAPagar = totalPercepciones - totalDeducciones;
        estado = PENDIENTE;
    }

    public boolean aprobar() {
        if (estado.equals(PENDIENTE)) {
            estado = APROBADA;
            return true;
        }
        return false;
    }

    public boolean emitir(LocalDate fecha) {
        if (estado.equals(APROBADA)) {
            fechaEmision = fecha;
            estado = EMITIDA;
            return true;
        }
        return false;
    }

}
