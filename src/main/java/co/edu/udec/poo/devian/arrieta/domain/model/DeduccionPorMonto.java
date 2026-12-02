package co.edu.udec.poo.devian.arrieta.domain.model;

public class DeduccionPorMonto extends Deduccion {

    private double monto;

    public DeduccionPorMonto(String nombreDeduccion, double monto) {
        super(nombreDeduccion);
        this.monto = monto;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    @Override
    public double calcular(double base) {
        return monto;
    }
}
