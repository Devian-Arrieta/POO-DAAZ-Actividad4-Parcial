package co.edu.udec.poo.devian.arrieta.domain.model;

public abstract class PercepcionSalarial implements Calculable {

    private String descripcion;
    private double importe;

    public PercepcionSalarial(String descripcion) {
        this.descripcion = descripcion;
        this.importe = 0;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }
    
    @Override
    public abstract double calcular(double base);
}
