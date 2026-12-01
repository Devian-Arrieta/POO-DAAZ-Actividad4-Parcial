package co.edu.udec.poo.devian.arrieta.domain.model;

public class TramoDeduccion {

    private double desde;
    private double hasta;
    private double porcentaje;

    public TramoDeduccion(double desde, double hasta, double porcentaje) {
        this.desde = desde;
        this.hasta = hasta;
        this.porcentaje = porcentaje;
    }

    public double getDesde() {
        return desde;
    }

    public void setDesde(double desde) {
        this.desde = desde;
    }

    public double getHasta() {
        return hasta;
    }

    public void setHasta(double hasta) {
        this.hasta = hasta;
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }
}
