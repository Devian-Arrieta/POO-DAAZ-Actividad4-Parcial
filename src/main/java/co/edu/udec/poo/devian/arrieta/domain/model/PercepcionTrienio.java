package co.edu.udec.poo.devian.arrieta.domain.model;

public class PercepcionTrienio extends PercepcionSalarial {

    private int numTrienios;

    public PercepcionTrienio(String descripcion, int numTrienios) {
        super(descripcion);
        this.numTrienios = numTrienios;
    }

    public int getNumTrienios() {
        return numTrienios;
    }

    public void setNumTrienios(int numTrienios) {
        this.numTrienios = numTrienios;
    }

    @Override
    public double calcular(double base) {
        setImporte(numTrienios * base);
        return getImporte();
    }
}
