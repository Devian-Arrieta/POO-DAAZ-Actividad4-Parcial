package co.edu.udec.poo.devian.arrieta.domain.model;

public abstract class Deduccion implements Calculable {

    private String nombreDeduccion;

    public Deduccion(String nombre) {
        this.nombreDeduccion = nombre;
    }

    public String getNombre() {
        return nombreDeduccion;
    }

    public void setNombre(String nombre) {
        this.nombreDeduccion = nombre;
    }

    @Override
    public abstract double calcular(double base);
}
