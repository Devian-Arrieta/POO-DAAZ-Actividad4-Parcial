package co.edu.udec.poo.devian.arrieta.domain.model;

public class CategoriaContractual {

    private String nombreCategoria;
    private double sueldoBase, importeTrienio;
    private int maximoTrienios;

    public CategoriaContractual(String nombreCategoria, double sueldoBase, double importeTrienio, int maximoTrienios) {
        this.nombreCategoria = nombreCategoria;
        this.sueldoBase = sueldoBase;
        this.importeTrienio = importeTrienio;
        this.maximoTrienios = maximoTrienios;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(double sueldoBase) {
        this.sueldoBase = sueldoBase;
    }

    public double getImporteTrienio() {
        return importeTrienio;
    }

    public void setImporteTrienio(double importeTrienio) {
        this.importeTrienio = importeTrienio;
    }

    public int getMaximoTrienios() {
        return maximoTrienios;
    }

    public void setMaximoTrienios(int maximoTrienios) {
        this.maximoTrienios = maximoTrienios;
    }
}
