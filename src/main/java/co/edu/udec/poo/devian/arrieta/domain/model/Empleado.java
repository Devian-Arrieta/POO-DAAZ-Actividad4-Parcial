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

    public List<OcupacionCargo> getOcupaciones() {
        return ocupaciones;
    }

    public List<HistorialSalarial> getHistorial() {
        return historial;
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
}
