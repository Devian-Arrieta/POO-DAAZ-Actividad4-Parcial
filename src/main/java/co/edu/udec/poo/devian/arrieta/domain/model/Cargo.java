package co.edu.udec.poo.devian.arrieta.domain.model;

public class Cargo {

    private String nombre;
    private boolean esJefatura;
    private double importeComplemento;

    public Cargo(String nombre, boolean esJefatura, double importeComplemento) {
        this.nombre = nombre;
        this.esJefatura = esJefatura;
        this.importeComplemento = importeComplemento;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isEsJefatura() {
        return esJefatura;
    }

    public void setEsJefatura(boolean esJefatura) {
        this.esJefatura = esJefatura;
    }

    public double getImporteComplemento() {
        return importeComplemento;
    }

    public void setImporteComplemento(double importeComplemento) {
        this.importeComplemento = importeComplemento;
    }
}
