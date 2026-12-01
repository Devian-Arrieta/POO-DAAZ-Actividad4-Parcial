package co.edu.udec.poo.devian.arrieta.domain.model;

public class PercepcionSueldoBase extends PercepcionSalarial {

    public PercepcionSueldoBase(String descripcion) {
        super(descripcion);
    }

    @Override
    public double calcular(double base) {
        setImporte(base);
        return getImporte();
    }
}
