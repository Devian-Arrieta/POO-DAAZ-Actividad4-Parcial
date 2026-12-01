package co.edu.udec.poo.devian.arrieta.domain.model;

import java.util.ArrayList;
import java.util.List;

public class DeduccionPorTramos extends Deduccion {

    private List<TramoDeduccion> tramos;

    public DeduccionPorTramos(String nombreDeduccion) {
        super(nombreDeduccion);
        this.tramos = new ArrayList<TramoDeduccion>();
    }

    public List<TramoDeduccion> getTramos() {
        return tramos;
    }

    public void agregarTramo(TramoDeduccion tramo) {
        tramos.add(tramo);
    }

    @Override
    public double calcular(double base) {
        double total;
        double limiteSuperior;
        double parteDelTramo;

        total = 0;

        for (TramoDeduccion tramo : tramos) {
            if (base > tramo.getDesde()) {
                // Si la base no llega al final del tramo, solo se usa hasta la base.
                if (base < tramo.getHasta()) {
                    limiteSuperior = base;
                } else {
                    limiteSuperior = tramo.getHasta();
                }

                parteDelTramo = limiteSuperior - tramo.getDesde();
                total = total + (parteDelTramo * tramo.getPorcentaje() / 100);
            }
        }

        return total;
    }

}
