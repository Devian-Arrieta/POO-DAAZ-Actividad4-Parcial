package co.edu.udec.poo.devian.arrieta.domain.model;

public class DetalleDeduccion {

    private double base, importe;
    private Deduccion deduccion;

    public DetalleDeduccion(Deduccion deduccion) {
        this.deduccion = deduccion;
        this.base = 0;
        this.importe = 0;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public Deduccion getDeduccion() {
        return deduccion;
    }

    public void setDeduccion(Deduccion deduccion) {
        this.deduccion = deduccion;
    }

    public void calcular() {
        importe = deduccion.calcular(base);
    }

}
