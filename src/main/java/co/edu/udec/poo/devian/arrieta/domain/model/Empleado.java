package co.edu.udec.poo.devian.arrieta.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Empleado {

    private String numeroId, nombre, apellidos, telefono, direccion, numeroCuenta;
    private LocalDate fechaNacimiento;

    private List<Contrato> contratos;
    private List<OcupacionCargo> ocupaciones;
    private List<HistorialSalarial> historial;
    private List<Nomina> nominas;
    private List<EventoLaboral> eventos;

    public Empleado(String numeroId, String nombre, String apellidos, String telefono,
                    String direccion, String numeroCuenta, LocalDate fechaNacimiento) {
        this.numeroId = numeroId;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.direccion = direccion;
        this.numeroCuenta = numeroCuenta;
        this.fechaNacimiento = fechaNacimiento;
        this.contratos = new ArrayList<Contrato>();
        this.ocupaciones = new ArrayList<OcupacionCargo>();
        this.historial = new ArrayList<HistorialSalarial>();
        this.nominas = new ArrayList<Nomina>();
        this.eventos = new ArrayList<EventoLaboral>();
    }

    public String getNumeroId() {
        return numeroId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public List<Contrato> getContratos() {
        return contratos;
    }

    public List<Nomina> getNominas() {
        return nominas;
    }

    public List<OcupacionCargo> getOcupaciones() {
        return ocupaciones;
    }

    public List<HistorialSalarial> getHistorial() {
        return historial;
    }

    public List<EventoLaboral> getEventos() {
        return eventos;
    }

    public void agregarEvento(EventoLaboral evento) {
        eventos.add(evento);
    }

    public void agregarNomina(Nomina nomina) {
        nominas.add(nomina);
    }

    public void agregarContrato(Contrato contrato) {
        contratos.add(contrato);
    }

    public void agregarOcupacion(OcupacionCargo ocupacion) {
        ocupaciones.add(ocupacion);
    }

    public void agregarHistorial(HistorialSalarial registro) {
        historial.add(registro);
    }

    public int calcularAntiguedadEmpleado() {
        return calcularAntiguedadEn(LocalDate.now());
    }

    public int calcularAntiguedadEn(LocalDate fecha) {
        LocalDate primeraAlta = null;

        for (Contrato contrato : contratos) {
            LocalDate alta = contrato.getFechaAlta();
            if (alta != null && !alta.isAfter(fecha)) {
                if (primeraAlta == null || alta.isBefore(primeraAlta)) {
                    primeraAlta = alta;
                }
            }
        }

        if (primeraAlta == null) {
            return 0;
        }


        int meses = 0;
        int i = 0;
        LocalDate dia = primeraAlta;

        while (!dia.isAfter(fecha)) {
            boolean trabajando = false;

            for (Contrato contrato : contratos) {
                if (contrato.estaVigente(dia)) {
                    trabajando = true;
                }
            }
            if (trabajando) {
                meses++;
            }
            i++;
            dia = primeraAlta.plusMonths(i);
        }
        return meses / 12;
    }

    public Contrato obtenerContratoActual(LocalDate fecha) {
        for (Contrato contrato : contratos) {
            if (contrato.estaVigente(fecha)) {
                return contrato;
            }
        }
        return null;
    }

    public double calcularSueldoBaseActual(LocalDate fecha) {
        double total;
        double parcial;
        total = 0;

        for (Contrato contrato : contratos) {
            if (contrato.estaVigente(fecha)) {
                parcial = contrato.getCategoria().getSueldoBase() * contrato.getPorcentajeJornadaLaboral() / 100;
                total = total + parcial;
            }
        }
        return total;
    }

    public int calcularNumTrienios(LocalDate fecha) {
        Contrato actual;
        int trienios;

        actual = obtenerContratoActual(fecha);
        if (actual == null) {
            return 0;
        }

        trienios = calcularAntiguedadEn(fecha) / 3;
        if (trienios > actual.getCategoria().getMaximoTrienios()) {
            trienios = actual.getCategoria().getMaximoTrienios();
        }
        return trienios;
    }

    public boolean tieneEventoDeTipo(String tipo) {
        for (EventoLaboral e : eventos) {
            if (e.getTipo().equals(tipo)) {
                return true;
            }
        }
        return false;
    }
}
