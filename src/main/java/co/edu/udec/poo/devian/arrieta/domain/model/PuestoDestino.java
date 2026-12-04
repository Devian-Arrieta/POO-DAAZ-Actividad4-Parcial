package co.edu.udec.poo.devian.arrieta.domain.model;

import java.util.ArrayList;
import java.util.List;

public class PuestoDestino {

    private String nombrePuesto;
    private List<ComplementoSalarial> complementos;

    public PuestoDestino(String nombrePuesto) {
        this.nombrePuesto = nombrePuesto;
        this.complementos = new ArrayList<ComplementoSalarial>();
    }

    public String getNombrePuesto() {
        return nombrePuesto;
    }

    public void setNombrePuesto(String nombrePuesto) {
        this.nombrePuesto = nombrePuesto;
    }

    public List<ComplementoSalarial> getComplementos() {
        return complementos;
    }

    public void agregarComplemento(ComplementoSalarial complemento) {
        complementos.add(complemento);
    }
}
