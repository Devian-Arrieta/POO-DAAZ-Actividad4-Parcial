package co.edu.udec.poo.devian.arrieta.domain.model;

public class DeduccionFija extends Deduccion {

    private double porcentajeFijo;

    public DeduccionFija(String nombreDeduccion, double porcentajeFijo) {
        super(nombreDeduccion);
        this.porcentajeFijo = porcentajeFijo;
    }

    public double getPorcentajeFijo() {
        return porcentajeFijo;
    }

    public void setPorcentajeFijo(double porcentajeFijo) {
        this.porcentajeFijo = porcentajeFijo;
    }

    @Override
    public double calcular(double base) {
        double resultado;
        resultado = base * porcentajeFijo / 100;
        return resultado;
    }
}
