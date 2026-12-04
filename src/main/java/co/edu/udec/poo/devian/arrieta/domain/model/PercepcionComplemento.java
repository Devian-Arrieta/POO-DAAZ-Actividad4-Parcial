package co.edu.udec.poo.devian.arrieta.domain.model;

public class PercepcionComplemento extends PercepcionSalarial {

    private String origen;

    public PercepcionComplemento(String descripcion, String origen) {
        super(descripcion);
        this.origen = origen;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    @Override
    public double calcular(double base) {
        setImporte(base);
        return getImporte();
    }
}

