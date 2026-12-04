package co.edu.udec.poo.devian.arrieta.domain.model;

public class ComplementoSalarial {

    private String nombre, condicion;
    private double importe;

    public ComplementoSalarial(String nombre, double importe, String condicion){
        this.nombre = nombre;
        this.importe = importe;
        this.condicion = condicion;
    }

    public String getNombre() {
        return nombre;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public String getCondicion() {
        return condicion;
    }

    public void setCondicion(String condicion) {
        this.condicion = condicion;
    }
}
